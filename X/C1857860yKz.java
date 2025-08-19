package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857860yKz extends C1708580uSD {
    public final boolean b;
    public final boolean c;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1857860yKz) {
            return CheckNpe.checkEqual(((C1857860yKz) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FriendTopBarState:%s,%s", LIZLLL());
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1857860yKz() {
        this(false, false);
    }

    public C1857860yKz(boolean z, boolean z2) {
        super(z);
        this.b = z;
        this.c = z2;
    }

    public static C1857860yKz LIZIZ(C1857860yKz c1857860yKz, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = c1857860yKz.b;
        }
        if ((i & 2) != 0) {
            z2 = c1857860yKz.c;
        }
        c1857860yKz.getClass();
        return new C1857860yKz(z, z2);
    }
}
