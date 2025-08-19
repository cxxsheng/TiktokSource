package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.07oN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2016407oN {
    public final Map<String, Object> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2016407oN) {
            return CheckNpe.checkEqual(((C2016407oN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ManualSendModel:%s,%s", LIZ());
    }

    public C2016407oN(Map<String, ? extends Object> map, boolean z) {
        this.LIZ = map;
        this.LIZIZ = z;
    }
}
