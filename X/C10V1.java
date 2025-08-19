package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10V1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10V1 {
    public final User LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC1652306Sg LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public C10V6 LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10V1)) {
            return false;
        }
        C10V1 c10v1 = (C10V1) obj;
        return Intrinsics.areEqual(this.LIZ, c10v1.LIZ) && this.LIZIZ == c10v1.LIZIZ && this.LIZJ == c10v1.LIZJ && Intrinsics.areEqual(this.LIZLLL, c10v1.LIZLLL) && this.LJ == c10v1.LJ && this.LJFF == c10v1.LJFF && Intrinsics.areEqual(this.LJI, c10v1.LJI) && Intrinsics.areEqual(this.LJII, c10v1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c10v1.LJIIIIZZ) && this.LJIIIZ == c10v1.LJIIIZ && this.LJIIJ == c10v1.LJIIJ;
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (((((user == null ? 0 : user.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        InterfaceC1652306Sg interfaceC1652306Sg = this.LIZLLL;
        return ((((((((((((((iHashCode + (interfaceC1652306Sg != null ? interfaceC1652306Sg.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "ProfileCoverParams(user=" + this.LIZ + ", isSelf=" + this.LIZIZ + ", isVs=" + this.LIZJ + ", coverEventsListener=" + this.LIZLLL + ", width=" + this.LJ + ", height=" + this.LJFF + ", enterFrom=" + this.LJI + ", enterMethod=" + this.LJII + ", previousPage=" + this.LJIIIIZZ + ", inMainTab=" + this.LJIIIZ + ", isPadStyleHolder=" + this.LJIIJ + ')';
    }

    public C10V1(User user, boolean z, boolean z2, InterfaceC1652306Sg interfaceC1652306Sg, int i, int i2, String enterFrom, String enterMethod, String previousPage, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = user;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = interfaceC1652306Sg;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = enterFrom;
        this.LJII = enterMethod;
        this.LJIIIIZZ = previousPage;
        this.LJIIIZ = z3;
        this.LJIIJ = z4;
    }
}
