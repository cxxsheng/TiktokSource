package X;

import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageFillMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.ImageResizeAlgorithm;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762440Tol implements InterfaceC762500Tor {
    public final InfiniPreviewMode LIZIZ;

    public /* synthetic */ C762440Tol() {
        this(InfiniPreviewMode.FILL.INSTANCE);
    }

    public C762440Tol(InfiniPreviewMode previewMode) {
        Intrinsics.checkNotNullParameter(previewMode, "previewMode");
        this.LIZIZ = previewMode;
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
        boolean zIs9to16 = RatioUtils.INSTANCE.is9to16(pair2.getFirst().intValue(), pair2.getSecond().intValue());
        int iIntValue2 = pair.getSecond().intValue();
        if (zIs9to16) {
            iIntValue = (int) ((pair.getSecond().floatValue() / 16.0f) * 9.0f);
        } else {
            iIntValue = pair.getFirst().intValue();
        }
        if (zIs9to16) {
            iFloatValue = iIntValue2;
        } else {
            iFloatValue = (int) ((iIntValue / pair2.getFirst().floatValue()) * pair2.getSecond().floatValue());
        }
        if (context.LIZLLL) {
            C762490Toq c762490Toq = InterfaceC762500Tor.LIZ;
            Pair pair3 = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            c762490Toq.getClass();
            pairLIZ = C762490Toq.LIZ(zIs9to16, pair3, pair2, false);
        } else {
            pairLIZ = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return new PreviewRenderInfo(context.LIZ, context.LIZIZ, "WYSIWYGRenderInfoStrategy", iIntValue, iIntValue2, iIntValue, iFloatValue, ((Number) pairLIZ.getFirst()).intValue(), ((Number) pairLIZ.getSecond()).intValue(), true, ImageFillMode.FREE_MODE.INSTANCE, this.LIZIZ, ImageResizeAlgorithm.LANCZOS.INSTANCE, false);
    }
}
