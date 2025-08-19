package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990500bm1 implements Comparable<C990500bm1> {
    public final InterfaceC990540bm5 a;
    public final String b;
    public final int c;
    public final boolean d;
    public final int e;

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.lang.Comparable
    public final int compareTo(C990500bm1 c990500bm1) {
        C990500bm1 other = c990500bm1;
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.d) {
            return -1;
        }
        int i = this.e;
        int i2 = other.e;
        if (i != i2) {
            return i - i2;
        }
        return this.c - other.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C990500bm1)) {
            return false;
        }
        return Intrinsics.areEqual(this.b, ((C990500bm1) obj).b);
    }

    public C990500bm1(InterfaceC990540bm5 player, String uniqueId, int i, boolean z, int i2) {
        uniqueId = (i2 & 2) != 0 ? player.getUniqueId() : uniqueId;
        i = (i2 & 4) != 0 ? player.LJ() : i;
        z = (i2 & 8) != 0 ? false : z;
        int iPriority = (i2 & 16) != 0 ? player.priority() : 0;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        this.a = player;
        this.b = uniqueId;
        this.c = i;
        this.d = z;
        this.e = iPriority;
    }
}
