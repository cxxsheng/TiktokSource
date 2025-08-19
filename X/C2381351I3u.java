package X;

import X.InterfaceC2381371I3w;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381351I3u<T extends InterfaceC2381371I3w> implements InterfaceC2381371I3w, InterfaceC2381381I3x, C1I45<T> {
    public final Object LIZ;
    public final InterfaceC2381381I3x LIZIZ;
    public final C2381361I3v<T> LIZJ;

    @Override // X.InterfaceC2381381I3x
    public final void LIZ(Object obj) {
        this.LIZIZ.LIZ(obj);
    }

    @Override // X.InterfaceC2381381I3x
    public final void LIZJ(AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.LIZIZ.LIZJ(cause);
    }

    @Override // X.InterfaceC2381371I3w
    public final void LIZLLL(AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.LIZJ.LIZLLL(cause);
    }

    @Override // X.InterfaceC2381371I3w
    public final void LJ(WaveException e, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZJ.LJ(e, happenTime);
    }

    @Override // X.InterfaceC2381371I3w
    public final void LJFF(Object obj) {
        this.LIZJ.LJFF(obj);
    }

    @Override // X.InterfaceC2381381I3x
    public final void LJI(WaveException e, boolean z, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZIZ.LJI(e, z, happenTime);
    }

    @Override // X.InterfaceC2381371I3w
    public final void LJII(Object obj, boolean z, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZJ.LJII(obj, z, happenTime);
    }

    @Override // X.InterfaceC2381381I3x
    public final void LJIIIIZZ(Object obj, boolean z, boolean z2, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        this.LIZIZ.LJIIIIZZ(obj, z, z2, happenTime);
    }

    @Override // X.InterfaceC2381381I3x
    public final void onStart() {
        this.LIZIZ.onStart();
    }

    @Override // X.InterfaceC2381371I3w
    public final void start() {
        this.LIZJ.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1I4Q
    public final void LIZIZ(InterfaceC2381371I3w newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Node:");
        sb.append(this.LIZ);
        sb.append(" ChangeState from:");
        T t2 = this.LIZJ.LIZ;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        sb.append(t2);
        sb.append(" to ");
        sb.append(newState);
        C2381321I3r.LIZ(StringBuilderCache.release(sb));
        C2381361I3v<T> c2381361I3v = this.LIZJ;
        c2381361I3v.getClass();
        c2381361I3v.LIZ = newState;
    }

    public C2381351I3u(Object tag, Function1 initState, InterfaceC2381381I3x worker) {
        C2381361I3v<T> c2381361I3v = new C2381361I3v<>();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(initState, "initState");
        Intrinsics.checkNotNullParameter(worker, "worker");
        this.LIZ = tag;
        this.LIZIZ = worker;
        this.LIZJ = c2381361I3v;
        T invoker = (T) initState.invoke(this);
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        c2381361I3v.LIZ = invoker;
    }
}
