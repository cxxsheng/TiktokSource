package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Too, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762470Too implements InterfaceC762500Tor {
    public static final C762470Too LIZIZ = new C762470Too();

    @Override // X.InterfaceC762500Tor
    public final PreviewRenderInfo LIZ(C762410Toi context) {
        Pair pairLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C762170ToK c762170ToK = context.LIZJ;
        Pair<Integer, Integer> pair = c762170ToK.LIZIZ;
        Pair<Integer, Integer> pair2 = c762170ToK.LIZ;
        int iIntValue = pair.getFirst().intValue();
        int iFloatValue = (int) ((iIntValue / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
        if (context.LIZLLL) {
            C762490Toq c762490Toq = InterfaceC762500Tor.LIZ;
            Pair pair3 = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iFloatValue));
            c762490Toq.getClass();
            pairLIZ = C762490Toq.LIZ(false, pair3, pair2, false);
        } else {
            pairLIZ = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iFloatValue));
        }
        return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "AlignWidthStrategy", iIntValue, iFloatValue, iIntValue, iFloatValue, ((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue(), true, ImageFillMode.FREE_MODE.INSTANCE, InfiniPreviewMode.FIT.INSTANCE, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
    }
}
