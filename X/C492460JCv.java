package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0JCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492460JCv {
    public final String LIZ = "2035";
    public final JSONObject LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C492460JCv) {
            return CheckNpe.checkEqual(((C492460JCv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OneCardSDKMonitor$InitParams:%s,%s,%s", LIZ());
    }

    public C492460JCv(List list, JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
        this.LIZJ = list;
    }
}
