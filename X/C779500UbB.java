package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0UbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779500UbB {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779500UbB) {
            return CheckNpe.checkEqual(((C779500UbB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EventCacheBean:%s,%s", LIZ());
    }

    public C779500UbB(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
