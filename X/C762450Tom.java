package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.sticker.NewTextStickerOpt;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.factory.InfiniFeedSurfaceSize;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniFeedSurfaceSizeImpl;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Tom, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762450Tom implements InterfaceC762500Tor {
    public final InfiniPreviewMode LIZIZ;

    public /* synthetic */ C762450Tom() {
        this(InfiniPreviewMode.FIT.INSTANCE);
    }

    public C762450Tom(InfiniPreviewMode previewMode) {
        Intrinsics.checkNotNullParameter(previewMode, "previewMode");
        this.LIZIZ = previewMode;
    }

    @Override // X.InterfaceC762500Tor
    public final PreviewRenderInfo LIZ(C762410Toi context) {
        InfiniFeedSurfaceSize infiniFeedSurfaceSizeLIZIZ;
        int iIntValue;
        int iCoerceAtMost;
        float fDip2Px;
        int iFloatValue;
        Pair pairLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C762170ToK c762170ToK = context.LIZJ;
        Pair<Integer, Integer> pair = c762170ToK.LIZIZ;
        Pair<Integer, Integer> pair2 = c762170ToK.LIZ;
        boolean zIs9to16 = RatioUtils.INSTANCE.is9to16(pair2.getFirst().intValue(), pair2.getSecond().intValue());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(InfiniFeedSurfaceSize.class, false);
        if (serviceFromMap != null) {
            infiniFeedSurfaceSizeLIZIZ = (InfiniFeedSurfaceSize) serviceFromMap;
        } else {
            infiniFeedSurfaceSizeLIZIZ = InfiniFeedSurfaceSizeImpl.LIZIZ();
        }
        infiniFeedSurfaceSizeLIZIZ.LIZ();
        if (zIs9to16) {
            iIntValue = (int) ((pair.getSecond().floatValue() / 16.0f) * 9.0f);
        } else {
            iIntValue = pair.getFirst().intValue();
        }
        if (zIs9to16) {
            iCoerceAtMost = pair.getSecond().intValue();
        } else {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(pair.getSecond().intValue(), (int) ((iIntValue / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue()));
            Lazy lazy = NewTextStickerOpt.LIZ;
            if (NewTextStickerOpt.LIZ(null) == 1 && iCoerceAtMost < ((int) UIUtils.dip2Px(400.0f))) {
                fDip2Px = UIUtils.dip2Px(400.0f);
            } else if (iCoerceAtMost < ((int) UIUtils.dip2Px(180.0f))) {
                fDip2Px = UIUtils.dip2Px(180.0f);
            }
            iCoerceAtMost = (int) fDip2Px;
        }
        if (zIs9to16) {
            iFloatValue = iCoerceAtMost;
        } else {
            iFloatValue = (int) ((iIntValue / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
        }
        if (context.LIZLLL) {
            C762490Toq c762490Toq = InterfaceC762500Tor.LIZ;
            Pair pair3 = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iCoerceAtMost));
            c762490Toq.getClass();
            pairLIZ = C762490Toq.LIZ(zIs9to16, pair3, pair2, false);
        } else {
            pairLIZ = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iCoerceAtMost));
        }
        return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "NoteStructUpdateStrategy", iIntValue, iCoerceAtMost, iIntValue, iFloatValue, ((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue(), true, ImageFillMode.FREE_MODE.INSTANCE, this.LIZIZ, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
    }
}
