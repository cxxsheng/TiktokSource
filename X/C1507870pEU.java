package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.0pEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507870pEU {
    public final HashMap<Method, C1507970pEe> LIZ;
    public final HashMap<String, C1507970pEe> LIZIZ;

    public C1507870pEU() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1507870pEU) {
            return CheckNpe.checkEqual(((C1507870pEU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IDLAnnotationModel:%s,%s", LIZ());
    }

    public C1507870pEU(Object obj) {
        HashMap<Method, C1507970pEe> map = new HashMap<>();
        HashMap<String, C1507970pEe> map2 = new HashMap<>();
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
