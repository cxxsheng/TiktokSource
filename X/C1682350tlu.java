package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682350tlu {
    public int LIZ;
    public final int LIZIZ;
    public final Map<Integer, C1682310tlq> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1682350tlu) {
            return CheckNpe.checkEqual(((C1682350tlu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarCardInsertContext:%s,%s,%s", LIZ());
    }

    public C1682350tlu(int i, Map insertMap) {
        Intrinsics.checkNotNullParameter(insertMap, "insertMap");
        this.LIZ = 0;
        this.LIZIZ = i;
        this.LIZJ = insertMap;
    }
}
