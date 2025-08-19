package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0jWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288520jWh {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public long LJ;
    public String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1288520jWh) {
            return CheckNpe.checkEqual(((C1288520jWh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1288520jWh(String str, String str2, String str3, long j, long j2, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = str4;
    }
}
