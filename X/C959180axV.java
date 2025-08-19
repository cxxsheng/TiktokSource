package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0axV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959180axV {
    public final String LIZ;
    public final String LIZIZ;
    public final List<C959190axW> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959180axV) {
            return CheckNpe.checkEqual(((C959180axV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MetaInfoResult$Data:%s,%s,%s", LIZ());
    }

    public C959180axV(String str, String str2, List<C959190axW> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
