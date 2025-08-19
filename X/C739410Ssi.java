package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ssi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739410Ssi {
    public final User LIZ;
    public float LIZIZ;
    public float LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;

    public final int hashCode() {
        return (((((((((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public C739410Ssi(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LJFF = 1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C739410Ssi)) {
            return false;
        }
        C739410Ssi c739410Ssi = (C739410Ssi) obj;
        if (!Intrinsics.areEqual(this.LIZ, c739410Ssi.LIZ) || this.LIZIZ != c739410Ssi.LIZIZ || this.LIZJ != c739410Ssi.LIZJ || this.LIZLLL != c739410Ssi.LIZLLL || this.LJ != c739410Ssi.LJ || this.LJFF != c739410Ssi.LJFF || this.LJI != c739410Ssi.LJI) {
            return false;
        }
        return true;
    }
}
