package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GW6, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GW6 implements InterfaceC586702Ak {
    @Override // X.InterfaceC586702Ak
    public final int LIZ() {
        return 2;
    }

    @Override // X.InterfaceC586702Ak
    public final int LIZIZ() {
        return 2;
    }

    public abstract boolean LJ(Object obj, Object obj2);

    @Override // X.InterfaceC586702Ak
    public final boolean LIZLLL(List<? extends Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return LJ(args.get(0), args.get(1));
    }
}
