package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0axW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959190axW {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959190axW) {
            return CheckNpe.checkEqual(((C959190axW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MetaInfoResult$PackageItem:%s,%s,%s", LIZ());
    }

    public C959190axW(String str, String str2, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
