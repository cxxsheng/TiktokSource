package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762390Tog implements InterfaceC762500Tor {
    public static final C762390Tog LIZIZ = new C762390Tog();

    @Override // X.InterfaceC762500Tor
    public final PreviewRenderInfo LIZ(C762410Toi context) {
        Pair pair;
        Pair pair2;
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<Integer, Integer> pair3 = context.LIZJ.LIZ;
        int iIntValue = pair3.getFirst().intValue();
        int iIntValue2 = pair3.getSecond().intValue();
        Pair<Integer, Integer> pair4 = context.LIZJ.LIZIZ;
        int iIntValue3 = pair4.getFirst().intValue();
        int iIntValue4 = pair4.getSecond().intValue();
        Rect rect = context.LIZJ.LIZJ;
        if (rect != null && (pair = TuplesKt.to(Integer.valueOf(rect.width()), Integer.valueOf(rect.height()))) != null) {
            float fIntValue = ((Number) pair.getFirst()).intValue() / ((Number) pair.getSecond()).intValue();
            float f = iIntValue / iIntValue2;
            Pair pair5 = TuplesKt.to(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4));
            int iIntValue5 = ((Number) pair5.getFirst()).intValue();
            int iIntValue6 = ((Number) pair5.getSecond()).intValue();
            if (f < fIntValue) {
                pair2 = TuplesKt.to(Integer.valueOf((int) (iIntValue4 * f)), Integer.valueOf(iIntValue4));
            } else {
                pair2 = TuplesKt.to(Integer.valueOf(iIntValue3), Integer.valueOf((int) (iIntValue3 / f)));
            }
            return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "CoverEditRenderInfoStrategy", iIntValue5, iIntValue6, ((Number) pair2.getFirst()).intValue(), ((Number) pair2.getSecond()).intValue(), iIntValue5, iIntValue6, true, ImageFillMode.FREE_MODE.INSTANCE, InfiniPreviewMode.FIT.INSTANCE, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
        }
        return C762460Ton.LIZIZ.LIZ(context);
    }
}
