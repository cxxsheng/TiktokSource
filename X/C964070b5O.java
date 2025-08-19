package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0b5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964070b5O {
    public String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964070b5O) {
            return CheckNpe.checkEqual(((C964070b5O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MetaFetchInfo:%s,%s", LIZ());
    }

    public C964070b5O(List<String> list, String str) {
        this.LIZIZ = list;
        this.LIZJ = str;
    }
}
