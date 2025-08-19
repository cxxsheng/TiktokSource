package X;

import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Toj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762420Toj implements InterfaceC762500Tor {
    public final boolean LIZIZ;

    public C762420Toj(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC762500Tor
    public final PreviewRenderInfo LIZ(C762410Toi context) {
        int iIntValue;
        int iFloatValue;
        Pair pairLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C762170ToK c762170ToK = context.LIZJ;
        Pair<Integer, Integer> pair = c762170ToK.LIZIZ;
        Pair<Integer, Integer> pair2 = c762170ToK.LIZ;
        int iIntValue2 = pair.getSecond().intValue();
        if (this.LIZIZ) {
            iIntValue = (int) ((pair.getSecond().floatValue() / 16.0f) * 9.0f);
        } else {
            iIntValue = pair.getFirst().intValue();
        }
        if (this.LIZIZ) {
            iFloatValue = iIntValue2;
        } else {
            iFloatValue = (int) ((iIntValue / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
        }
        if (context.LIZLLL) {
            C762490Toq c762490Toq = InterfaceC762500Tor.LIZ;
            boolean z = this.LIZIZ;
            Pair pair3 = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            boolean z2 = context.LJ;
            c762490Toq.getClass();
            pairLIZ = C762490Toq.LIZ(z, pair3, pair2, z2);
        } else {
            pairLIZ = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "Force9To16Strategy", iIntValue, iIntValue2, iIntValue, iFloatValue, ((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue(), true, ImageFillMode.FREE_MODE.INSTANCE, InfiniPreviewMode.FILL.INSTANCE, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
    }
}
