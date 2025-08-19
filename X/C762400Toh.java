package X;

import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Toh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762400Toh implements InterfaceC762500Tor {
    public final float LIZIZ;

    public C762400Toh(float f) {
        this.LIZIZ = f;
    }

    @Override // X.InterfaceC762500Tor
    public final PreviewRenderInfo LIZ(C762410Toi context) {
        int iIntValue;
        int iFloatValue;
        int iFloatValue2;
        InfiniPreviewMode infiniPreviewMode;
        Intrinsics.checkNotNullParameter(context, "context");
        float f = this.LIZIZ;
        if (f <= 0.0f) {
            f = 0.5625f;
        }
        RatioUtils ratioUtils = RatioUtils.INSTANCE;
        boolean zIs9to16 = ratioUtils.is9to16(f);
        C762170ToK c762170ToK = context.LIZJ;
        Pair<Integer, Integer> pair = c762170ToK.LIZIZ;
        Pair<Integer, Integer> pair2 = c762170ToK.LIZ;
        if (zIs9to16) {
            iIntValue = (int) ((pair.getSecond().floatValue() / 16.0f) * 9.0f);
            iFloatValue = pair.getSecond().intValue();
        } else {
            iIntValue = pair.getFirst().intValue();
            iFloatValue = (int) (pair.getFirst().floatValue() * (1.0f / f));
        }
        if (ratioUtils.is9to16(pair2.getFirst().intValue(), pair2.getSecond().intValue())) {
            iFloatValue2 = iFloatValue;
        } else {
            iFloatValue2 = (int) ((iIntValue / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
        }
        String str = context.LIZ;
        RenderChangeFrom renderChangeFrom = context.LIZIZ;
        if (zIs9to16) {
            infiniPreviewMode = InfiniPreviewMode.FILL.INSTANCE;
        } else {
            infiniPreviewMode = InfiniPreviewMode.FIT.INSTANCE;
        }
        return new PreviewRenderInfo(str, renderChangeFrom, "FollowTemplateStrategy", iIntValue, iFloatValue, iIntValue, iFloatValue2, iIntValue, iFloatValue, true, ImageFillMode.FREE_MODE.INSTANCE, infiniPreviewMode, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
    }
}
