package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0yyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882240yyJ {
    public boolean LIZ;
    public boolean LIZIZ;
    public List<? extends InterfaceC1882230yyI> LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882240yyJ) {
            return CheckNpe.checkEqual(((C1882240yyJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelationData:%s,%s,%s,%s", LIZ());
    }

    public C1882240yyJ(List<String> list, List<String> list2, String str, String str2) {
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = str;
        this.LJI = str2;
    }
}
