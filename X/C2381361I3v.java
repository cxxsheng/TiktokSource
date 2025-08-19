package X;

import X.InterfaceC2381371I3w;
import com.bytedance.wave.core.WaveException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381361I3v<T extends InterfaceC2381371I3w> implements InterfaceC2381371I3w {
    public T LIZ;

    @Override // X.InterfaceC2381371I3w
    public final void start() {
        T t2 = this.LIZ;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        t2.start();
    }

    @Override // X.InterfaceC2381371I3w
    public final void LJFF(Object obj) {
        T t2 = this.LIZ;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        t2.LJFF(obj);
    }

    @Override // X.InterfaceC2381371I3w
    public final void LIZLLL(AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        T t2 = this.LIZ;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        t2.LIZLLL(cause);
    }

    @Override // X.InterfaceC2381371I3w
    public final void LJ(WaveException e, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        T t2 = this.LIZ;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        t2.LJ(e, happenTime);
    }

    @Override // X.InterfaceC2381371I3w
    public final void LJII(Object obj, boolean z, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        T t2 = this.LIZ;
        if (t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        t2.LJII(obj, z, happenTime);
    }
}
