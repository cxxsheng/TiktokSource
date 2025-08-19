package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERenderImageResizeInfo;
import com.bytedance.ies.nle.editor_jni.NLERenderSetting;
import com.bytedance.ies.nle.editor_jni.NLEResFillMode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResizeAlgorithm;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Tvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766910Tvy {
    public static final int LIZJ(NLEResType nLEResType) {
        Intrinsics.checkNotNullParameter(nLEResType, "<this>");
        int i = C713360Rrn.LIZ[nLEResType.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        return 3;
    }

    public static final int LIZLLL(String str) {
        if (str != null && str.length() != 0 && !StringsKt__StringsKt.isBlank(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.sce5.MainTrackExtKt", "tint3saf1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return 0;
    }

    public static final Integer LJ(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !StringsKt__StringsKt.isBlank(str)) {
            try {
                return Integer.valueOf(Integer.parseInt(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ba.sce5.MainTrackExtKt", "toIntSafelyNull", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static final Pair<Integer, Integer> LIZ(TrackModel trackModel, PreviewFrameConfig config) {
        Intrinsics.checkNotNullParameter(trackModel, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        return TuplesKt.to(Integer.valueOf((int) (trackModel.getPreviewRenderInfo().getRenderCanvasWidth() * config.LIZ)), Integer.valueOf((int) (trackModel.getPreviewRenderInfo().getRenderCanvasHeight() * config.LIZ)));
    }

    public static final void LIZIZ(PreviewRenderInfo previewRenderInfo, NLEModel model, boolean z) {
        NLEResFillMode nLEResFillMode;
        NLEResizeAlgorithm nLEResizeAlgorithm;
        AbstractC735560SmV abstractC735560SmV;
        Intrinsics.checkNotNullParameter(previewRenderInfo, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        NLERenderSetting nLERenderSetting = new NLERenderSetting();
        nLERenderSetting.setEnable(true);
        nLERenderSetting.setExtra("saveFrom", previewRenderInfo.getFrom());
        nLERenderSetting.setExtra("saveBuzFrom", GsonProtectorUtils.toJson(C434050GtM.LIZ(), previewRenderInfo.getBuzFrom()));
        nLERenderSetting.setExtra("saveStyle", previewRenderInfo.getStyle());
        nLERenderSetting.setExtra("saveWidth", String.valueOf(previewRenderInfo.getOriginWidthOnSurface()));
        nLERenderSetting.setExtra("saveHeight", String.valueOf(previewRenderInfo.getOriginalHeightOnSurface()));
        nLERenderSetting.LJIJ(previewRenderInfo.getCanvasWidthOnSurface());
        nLERenderSetting.LJIIZILJ(previewRenderInfo.getCanvasHeightOnSurface());
        nLERenderSetting.LJIIL(previewRenderInfo.getRenderCanvasWidth());
        nLERenderSetting.LJIIJJI(previewRenderInfo.getRenderCanvasHeight());
        model.LJJLIIJ(previewRenderInfo.getRatio());
        NLERenderImageResizeInfo nLERenderImageResizeInfo = new NLERenderImageResizeInfo();
        nLERenderImageResizeInfo.setEnable(true);
        nLERenderImageResizeInfo.LJI(previewRenderInfo.getResizeWidth());
        nLERenderImageResizeInfo.LIZLLL(previewRenderInfo.getResizeHeight());
        ImageFillMode imageFillMode = previewRenderInfo.getImageFillMode();
        Intrinsics.checkNotNullParameter(imageFillMode, "<this>");
        if (imageFillMode instanceof ImageFillMode.NONE) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_NONE;
        } else if (imageFillMode instanceof ImageFillMode.ASPECT_FILL) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_ASPECT_FILL;
        } else if (imageFillMode instanceof ImageFillMode.ASPECT_WIDTH) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_ASPECT_WIDTH;
        } else if (imageFillMode instanceof ImageFillMode.ASPECT_FIT) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_ASPECT_FIT;
        } else if (imageFillMode instanceof ImageFillMode.FREE_MODE) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_FREE_MODE;
        } else if (imageFillMode instanceof ImageFillMode.FREE_MODE_ROT) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_FREE_MODE_ROT;
        } else if (imageFillMode instanceof ImageFillMode.CENTER_ZOOM) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_CENTER_ZOOM;
        } else if (imageFillMode instanceof ImageFillMode.CENTER_ZOOM_AND_ASPECT_WIDTH) {
            nLEResFillMode = NLEResFillMode.RES_FILL_MODE_CENTER_ZOOM_AND_ASPECT_WIDTH;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        nLERenderImageResizeInfo.LJFF(nLEResFillMode);
        ImageResizeAlgorithm imageResizeAlgorithm = previewRenderInfo.getImageResizeAlgorithm();
        Intrinsics.checkNotNullParameter(imageResizeAlgorithm, "<this>");
        if (imageResizeAlgorithm instanceof ImageResizeAlgorithm.LANCZOS) {
            nLEResizeAlgorithm = NLEResizeAlgorithm.RESIZE_ALGORITHM_LANCZOS;
        } else if (imageResizeAlgorithm instanceof ImageResizeAlgorithm.BILINEAR) {
            nLEResizeAlgorithm = NLEResizeAlgorithm.RESIZE_ALGORITHM_BILINEAR;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        nLERenderImageResizeInfo.LJ(nLEResizeAlgorithm);
        nLERenderSetting.LJIILLIIL(nLERenderImageResizeInfo);
        nLERenderSetting.LJIJJ(C766950Tw2.LIZ(previewRenderInfo.getPreviewMode()));
        nLERenderSetting.LJIILJJIL(previewRenderInfo.getDisableSeekAfterPrepare());
        model.LJJLJ(nLERenderSetting);
        C762070ToA c762070ToA = C761400Tn5.LIZ;
        String uuid = model.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        if (z) {
            abstractC735560SmV = C735550SmU.LIZ;
        } else {
            abstractC735560SmV = C735570SmW.LIZ;
        }
        c762070ToA.LIZ(new Pair(new C735530SmS(uuid, abstractC735560SmV), previewRenderInfo));
        model.setExtra("Canvas_Width", String.valueOf(previewRenderInfo.getRenderCanvasWidth()));
        C761400Tn5.LIZIZ.LIZ(new Pair(model.getUUID(), previewRenderInfo));
    }
}
