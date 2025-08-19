package X;

import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.1Ex6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302131Ex6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<C963270b46> LJ;
    public final List<Header> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2302131Ex6) {
            return CheckNpe.checkEqual(((C2302131Ex6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2302131Ex6(String str, String str2, String str3, List list, List list2, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = list;
        this.LJFF = list2;
    }
}
