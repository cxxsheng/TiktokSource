package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02FJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FJ {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C02FJ() {
        this((String) null, (JSONObject) (0 == true ? 1 : 0), 7);
    }

    public final int hashCode() {
        Iterator<String> itKeys;
        int iHashCode;
        String strOptString;
        int iHashCode2 = this.LIZ.hashCode();
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int iHashCode3 = iHashCode2 + next.hashCode();
                JSONObject jSONObject2 = this.LIZIZ;
                if (jSONObject2 != null && (strOptString = jSONObject2.optString(next)) != null) {
                    iHashCode = strOptString.hashCode();
                } else {
                    iHashCode = 0;
                }
                iHashCode2 = iHashCode3 + iHashCode;
            }
        }
        return iHashCode2;
    }

    public final boolean equals(Object obj) {
        Iterator<String> itKeys;
        String strOptString;
        String strOptString2;
        if (!(obj instanceof C02FJ)) {
            return false;
        }
        JSONObject jSONObject = this.LIZIZ;
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = ((C02FJ) obj).LIZIZ;
                if (jSONObject2 != null && (strOptString = jSONObject2.optString(next)) != null) {
                    JSONObject jSONObject3 = this.LIZIZ;
                    if (jSONObject3 != null) {
                        strOptString2 = jSONObject3.optString(next);
                    } else {
                        strOptString2 = null;
                    }
                    if (!strOptString.equals(strOptString2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public C02FJ(String eventName, JSONObject jSONObject, long j) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = jSONObject;
        this.LIZJ = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C02FJ(String str, JSONObject jSONObject, int i) {
        long j;
        str = (i & 1) != 0 ? "" : str;
        jSONObject = (i & 2) != 0 ? null : jSONObject;
        if ((i & 4) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        this(str, jSONObject, j);
    }
}
