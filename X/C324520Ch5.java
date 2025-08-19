package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0Ch5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324520Ch5 {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C324520Ch5) {
            return CheckNpe.checkEqual(((C324520Ch5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SliceUpdateAction:%s,%s,%s", LIZ());
    }

    public C324520Ch5() {
        this(null, null, null);
    }

    public C324520Ch5(String str, String str2, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = map;
    }
}
