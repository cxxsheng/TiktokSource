package X;

import com.bytedance.squirtle.security.route.api.LaunchFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0i9X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235720i9X {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final LaunchFrom LJ;
    public final Boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1235720i9X) {
            return CheckNpe.checkEqual(((C1235720i9X) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WebAccessInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1235720i9X(String str, String str2, String str3, String str4, LaunchFrom launchFrom, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = launchFrom;
        this.LJFF = bool;
    }
}
