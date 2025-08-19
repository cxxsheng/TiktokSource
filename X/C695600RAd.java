package X;

import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.photo.jump.events.TakePhotoHDMonitor;
import com.ss.android.ugc.aweme.property.FixPhotoHdFov;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoCloseForEffectFollowShoot;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoKeva;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSizeOpti;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSizeOptiResolution;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdDefaultOpen;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VESize;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695600RAd {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(ShortVideoContext shortVideoContext) {
        String id;
        RecordPresetResource recordPresetResource;
        Creation creation;
        CameraComposer camera;
        Effect effect;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (camera = creation.getCamera()) != null && (effect = camera.getEffect()) != null) {
            id = effect.getId();
        } else {
            id = null;
        }
        if (id != null && !StringsKt__StringsKt.isBlank(id)) {
            return true;
        }
        if (shortVideoContext == null || (recordPresetResource = shortVideoContext.L1) == null || !recordPresetResource.containsEffect()) {
            return false;
        }
        return true;
    }

    public static VESize.Ratio LIZ(ObjectContainer diContainer, boolean z) {
        VESize previewSize;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Object objLJII = diContainer.LJII(null, InterfaceC690560Qw7.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        InterfaceC690560Qw7 interfaceC690560Qw7 = (InterfaceC690560Qw7) objLJII;
        VECameraSettings vECameraSettingsLLLIILIL = interfaceC690560Qw7.l0().getCameraController().LLLIILIL();
        if (vECameraSettingsLLLIILIL != null && (previewSize = vECameraSettingsLLLIILIL.getPreviewSize()) != null) {
            float f = previewSize.width / previewSize.height;
            if (f == 1.0f) {
                return VESize.Ratio.RATIO_1_1;
            }
            if (f == 0.75f) {
                return VESize.Ratio.RATIO_4_3;
            }
            if (((Boolean) FixPhotoHdFov.LIZ.getValue()).booleanValue() && !z) {
                return VESize.Ratio.RATIO_16_9;
            }
            PreviewRatio previewRatio = interfaceC690560Qw7.l0().getSession().getSessionContext().LJ;
            if (previewRatio == PreviewRatio.RATIO_1_TO_1) {
                return VESize.Ratio.RATIO_1_1;
            }
            if (previewRatio == PreviewRatio.RATIO_3_TO_4) {
                return VESize.Ratio.RATIO_4_3;
            }
            return VESize.Ratio.RATIO_16_9;
        }
        return VESize.Ratio.RATIO_16_9;
    }

    public static TakePhotoMode LIZLLL(int i, boolean z) {
        if (!((Boolean) ToolsRecordTakePhotoHdDefaultOpen.LIZ.getValue()).booleanValue()) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoHD", "takePhotoHDDefaultMode not default open");
            return TakePhotoMode.TAKE_PHOTO_FAST;
        }
        if (ToolsRecordHDPhotoSizeOpti.LIZ() && ((Boolean) ToolsRecordHDPhotoCloseForEffectFollowShoot.LIZ.getValue()).booleanValue() && z) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoHD", "takePhotoHDDefaultMode hasPreset effect");
            return TakePhotoMode.TAKE_PHOTO_FAST;
        }
        if (!ToolsRecordHDPhotoSizeOpti.LIZ()) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TakePhotoHD", "takePhotoHDDefaultMode not size opti");
            return TakePhotoMode.TAKE_PHOTO_HD;
        }
        Keva keva = (Keva) ToolsRecordHDPhotoKeva.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hd_photo_default_open_");
        sb.append(i);
        if (keva.getBoolean(StringBuilderCache.release(sb), true)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("takePhotoHDDefaultMode default open facing:");
            sb2.append(i);
            ToolsLogUtil.i(c1339120kqJ, "TakePhotoHD", StringBuilderCache.release(sb2));
            return TakePhotoMode.TAKE_PHOTO_HD;
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("takePhotoHDDefaultMode default close facing:");
        sb3.append(i);
        ToolsLogUtil.i(c1339120kqJ2, "TakePhotoHD", StringBuilderCache.release(sb3));
        return TakePhotoMode.TAKE_PHOTO_FAST;
    }

    public static VESize LIZJ(VESize inSize, List list, int i) {
        Intrinsics.checkNotNullParameter(inSize, "inSize");
        boolean z = true;
        if (!ToolsRecordHDPhotoSizeOpti.LIZ()) {
            TakePhotoHDMonitor.LIZJ(inSize, Integer.valueOf(i), true, list);
            return inSize;
        }
        if (inSize.height > ToolsRecordHDPhotoSizeOptiResolution.LIZ().getFirst().intValue() && inSize.height <= ToolsRecordHDPhotoSizeOptiResolution.LIZ().getSecond().intValue()) {
            z = false;
        }
        boolean z2 = !z;
        Keva keva = (Keva) ToolsRecordHDPhotoKeva.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hd_photo_default_open_");
        sb.append(i);
        keva.storeBoolean(StringBuilderCache.release(sb), z2);
        TakePhotoHDMonitor.LIZJ(inSize, Integer.valueOf(i), z2, list);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processHDPictureSize inSize width:");
        sb2.append(inSize.height);
        sb2.append(", height:");
        sb2.append(inSize.width);
        sb2.append(", facing:");
        sb2.append(i);
        sb2.append(", sizeInvalid:");
        sb2.append(z);
        ToolsLogUtil.i(c1339120kqJ, "TakePhotoHD", StringBuilderCache.release(sb2));
        return inSize;
    }
}
