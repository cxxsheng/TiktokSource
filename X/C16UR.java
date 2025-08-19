package X;

import com.bytedance.locallife.pdp.container.view.lynx.LynxLoader;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16UR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16UR implements C16UX {
    public final boolean LIZ;
    public final Pair<C20825816Ur, LynxLoader> LIZIZ;
    public final /* synthetic */ C20825216Ul LIZJ;

    @Override // X.C16UX
    public final void LIZJ(C962370b2e state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ.getFirst().LIZ.LIZLLL.LIZJ(state);
    }

    @Override // X.C16UX
    public final void onLoadError(Throwable th) {
        this.LIZIZ.getFirst().LIZ.LIZLLL.onLoadError(th);
        C20825216Ul c20825216Ul = this.LIZJ;
        c20825216Ul.f.post(new RunnableC20825416Un(this, c20825216Ul));
    }

    @Override // X.C16UX
    public final void LIZ(C962370b2e state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ.getFirst().LIZ.LIZLLL.LIZ(state);
        C20825216Ul c20825216Ul = this.LIZJ;
        c20825216Ul.f.post(new RunnableC20825416Un(this, c20825216Ul));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C16UR(C20825216Ul c20825216Ul, boolean z, Pair<C20825816Ur, ? extends LynxLoader> lynxLoadTaskAndLoader) {
        Intrinsics.checkNotNullParameter(lynxLoadTaskAndLoader, "lynxLoadTaskAndLoader");
        this.LIZJ = c20825216Ul;
        this.LIZ = z;
        this.LIZIZ = lynxLoadTaskAndLoader;
    }

    @Override // X.C16UX
    public final void LIZIZ(C962370b2e stats, String str, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.getFirst().LIZ.LIZLLL.LIZIZ(stats, str, data);
    }
}
