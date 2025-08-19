package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.factory.FixCoverEditRenderInfoStrategyCrash;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ton, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762460Ton implements InterfaceC762500Tor {
    public static final C762460Ton LIZIZ = new C762460Ton();

    @Override // X.InterfaceC762500Tor
    public final PreviewRenderInfo LIZ(C762410Toi context) {
        int iIntValue;
        int iIntValue2;
        Pair pairLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C762170ToK c762170ToK = context.LIZJ;
        Pair<Integer, Integer> pair = c762170ToK.LIZIZ;
        Pair<Integer, Integer> pair2 = c762170ToK.LIZ;
        if (pair2.getFirst().floatValue() / pair2.getSecond().intValue() <= pair.getFirst().floatValue() / pair.getSecond().intValue()) {
            iIntValue2 = pair.getSecond().intValue();
            iIntValue = (((Boolean) FixCoverEditRenderInfoStrategyCrash.LIZ.getValue()).booleanValue() && pair2.getSecond().intValue() == 0) ? pair.getFirst().intValue() : (pair2.getFirst().intValue() * iIntValue2) / pair2.getSecond().intValue();
        } else {
            iIntValue = pair.getFirst().intValue();
            iIntValue2 = (((Boolean) FixCoverEditRenderInfoStrategyCrash.LIZ.getValue()).booleanValue() && pair2.getFirst().intValue() == 0) ? pair.getSecond().intValue() : (pair2.getSecond().intValue() * iIntValue) / pair2.getFirst().intValue();
        }
        if (context.LIZLLL) {
            C762490Toq c762490Toq = InterfaceC762500Tor.LIZ;
            Pair pair3 = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            c762490Toq.getClass();
            pairLIZ = C762490Toq.LIZ(false, pair3, pair2, false);
        } else {
            pairLIZ = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "CoverEditRenderInfoStrategy", iIntValue, iIntValue2, iIntValue, iIntValue2, ((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue(), true, ImageFillMode.FREE_MODE.INSTANCE, InfiniPreviewMode.FIT.INSTANCE, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
    }
}
