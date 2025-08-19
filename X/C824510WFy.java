package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0WFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824510WFy {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C824510WFy) {
            return CheckNpe.checkEqual(((C824510WFy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AtmLancetModel:%s,%s", LIZ());
    }

    public C824510WFy() {
        this(null, null);
    }

    public C824510WFy(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
