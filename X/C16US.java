package X;

import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoader;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16US, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16US implements C16UY {
    public final boolean LIZ;
    public final Pair<C20825916Us, LynxLoader> LIZIZ;
    public final /* synthetic */ C20825316Um LIZJ;

    @Override // X.C16UY
    public final void LIZJ(C962380b2f state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ.getFirst().LIZ.LIZLLL.LIZJ(state);
    }

    @Override // X.C16UY
    public final void onLoadError(Throwable th) {
        this.LIZIZ.getFirst().LIZ.LIZLLL.onLoadError(th);
        C20825316Um c20825316Um = this.LIZJ;
        c20825316Um.f.post(new RunnableC20825516Uo(this, c20825316Um));
    }

    @Override // X.C16UY
    public final void LIZIZ(C962380b2f state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ.getFirst().LIZ.LIZLLL.LIZIZ(state);
        C20825316Um c20825316Um = this.LIZJ;
        c20825316Um.f.post(new RunnableC20825516Uo(this, c20825316Um));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C16US(C20825316Um c20825316Um, boolean z, Pair<C20825916Us, ? extends LynxLoader> lynxLoadTaskAndLoader) {
        Intrinsics.checkNotNullParameter(lynxLoadTaskAndLoader, "lynxLoadTaskAndLoader");
        this.LIZJ = c20825316Um;
        this.LIZ = z;
        this.LIZIZ = lynxLoadTaskAndLoader;
    }

    @Override // X.C16UY
    public final void LIZ(C962380b2f stats, String str, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.getFirst().LIZ.LIZLLL.LIZ(stats, str, data);
    }
}
