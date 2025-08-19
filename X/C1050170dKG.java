package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050170dKG extends C1060600db5 implements InterfaceC1050160dKF {
    public final C1050070dK6 LJFF;

    @Override // X.InterfaceC1050160dKF
    public final C1050070dK6 LIZ() {
        return this.LJFF;
    }

    public final int hashCode() {
        return this.LIZ + this.LJFF.hashCode();
    }

    public C1050170dKG(C1050070dK6 commentLoadMore) {
        Intrinsics.checkNotNullParameter(commentLoadMore, "commentLoadMore");
        this.LJFF = commentLoadMore;
        this.LIZ = 5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C1050170dKG.class, obj.getClass())) {
            return false;
        }
        C1050170dKG c1050170dKG = (C1050170dKG) obj;
        if (c1050170dKG.LIZ == this.LIZ && Intrinsics.areEqual(c1050170dKG.LJFF, this.LJFF)) {
            return true;
        }
        return false;
    }
}
