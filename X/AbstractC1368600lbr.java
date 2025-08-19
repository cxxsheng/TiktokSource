package X;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1368600lbr implements InterfaceC1357730lKK<C1368610lbs, Unit, C359301Ky> {
    public abstract void LJ(String str, long j, Exception exc, Integer num);

    public abstract void LJFF(long j, String str);

    @Override // X.InterfaceC1357730lKK
    public final void LIZ(int i, Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1357730lKK
    public final void LIZLLL(C1368610lbs key, Unit result) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC1357730lKK
    public final void LIZIZ(C1368610lbs c1368610lbs, Unit result, C359301Ky info, long j) {
        C1368610lbs key = c1368610lbs;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(info, "info");
        LJFF(j, key.LIZ);
    }

    @Override // X.InterfaceC1357730lKK
    public final void LIZJ(C1368610lbs c1368610lbs, Exception exc, C359301Ky info, long j) {
        C1368610lbs key = c1368610lbs;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(info, "info");
        String str = key.LIZ;
        info.getClass();
        LJ(str, j, null, null);
    }
}
