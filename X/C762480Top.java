package X;

import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Top, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762480Top implements InterfaceC762500Tor {
    public final Pair<Integer, Integer> LIZIZ;
    public final boolean LIZJ;

    @Override // X.InterfaceC762500Tor
    public final PreviewRenderInfo LIZ(C762410Toi context) {
        int iFloatValue;
        int iFloatValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        C762170ToK c762170ToK = context.LIZJ;
        Pair<Integer, Integer> pair = c762170ToK.LIZIZ;
        Pair<Integer, Integer> pair2 = c762170ToK.LIZ;
        RatioUtils ratioUtils = RatioUtils.INSTANCE;
        boolean zIs9to16 = ratioUtils.is9to16(this.LIZIZ.getFirst().intValue(), this.LIZIZ.getSecond().intValue());
        if (this.LIZJ && zIs9to16) {
            boolean zIs9to162 = ratioUtils.is9to16(pair2.getFirst().intValue(), pair2.getSecond().intValue());
            int iIntValue = pair.getSecond().intValue();
            int iFloatValue3 = (int) ((pair.getSecond().floatValue() / 16.0f) * 9.0f);
            int iIntValue2 = this.LIZIZ.getSecond().intValue();
            int iFloatValue4 = (int) ((this.LIZIZ.getSecond().floatValue() / 16.0f) * 9.0f);
            if (zIs9to162) {
                iFloatValue2 = iIntValue;
            } else {
                iFloatValue2 = (int) ((iFloatValue3 / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
            }
            return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "PixelImageTemplateStrategy", iFloatValue3, iIntValue, iFloatValue3, iFloatValue2, iFloatValue4, iIntValue2, true, ImageFillMode.FREE_MODE.INSTANCE, InfiniPreviewMode.FILL.INSTANCE, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
        }
        boolean zIs9to163 = ratioUtils.is9to16(pair2.getFirst().intValue(), pair2.getSecond().intValue());
        int iIntValue3 = (pair.getFirst().intValue() * this.LIZIZ.getSecond().intValue()) / this.LIZIZ.getFirst().intValue();
        int iIntValue4 = pair.getFirst().intValue();
        if (iIntValue3 > pair.getSecond().intValue()) {
            iIntValue4 = (int) ((pair.getSecond().intValue() / this.LIZIZ.getSecond().floatValue()) * this.LIZIZ.getFirst().floatValue());
            iIntValue3 = pair.getSecond().intValue();
        }
        if (zIs9to163) {
            iFloatValue = iIntValue3;
        } else {
            iFloatValue = (int) ((iIntValue4 / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
        }
        return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "PixelImageTemplateStrategy", iIntValue4, iIntValue3, iIntValue4, iFloatValue, this.LIZIZ.getFirst().intValue(), this.LIZIZ.getSecond().intValue(), true, ImageFillMode.FREE_MODE.INSTANCE, InfiniPreviewMode.FIT.INSTANCE, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
    }

    public C762480Top(boolean z, Pair canvasSize) {
        Intrinsics.checkNotNullParameter(canvasSize, "canvasSize");
        this.LIZIZ = canvasSize;
        this.LIZJ = z;
    }
}
