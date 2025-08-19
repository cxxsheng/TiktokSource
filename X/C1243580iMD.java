package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iMD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243580iMD {

    @SerializedName("ts")
    public long LIZ;

    @SerializedName("event_name")
    public String LIZIZ;

    @SerializedName("event_params")
    public JSONObject LIZJ;

    @SerializedName("extra_context")
    public JSONObject LIZLLL;

    @SerializedName("dup_feature")
    public String LJ;

    @SerializedName("is_dup")
    public boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243580iMD) {
            return CheckNpe.checkEqual(((C1243580iMD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimonCombineLog$DataInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1243580iMD() {
        this(0L, "", null, null, null, false);
    }

    public final JSONObject LJII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("ts", Long.valueOf(this.LIZ));
        jSONObject.putOpt("event_name", this.LIZIZ);
        JSONObject jSONObject2 = this.LIZJ;
        if (jSONObject2 != null) {
            jSONObject.putOpt("event_params", jSONObject2);
        }
        JSONObject jSONObject3 = this.LIZLLL;
        if (jSONObject3 != null) {
            jSONObject.putOpt("extra_context", jSONObject3);
        }
        String str = this.LJ;
        if (str != null && str.length() != 0) {
            jSONObject.putOpt("dup_feature", this.LJ);
            jSONObject.putOpt("is_dup", Boolean.valueOf(this.LJFF));
        }
        return jSONObject;
    }

    public final void LIZIZ(boolean z) {
        this.LJFF = z;
    }

    public final void LIZJ(String str) {
        this.LJ = str;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
    }

    public final void LJ(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
    }

    public final void LJFF(JSONObject jSONObject) {
        this.LIZLLL = jSONObject;
    }

    public final void LJI(long j) {
        this.LIZ = j;
    }

    public C1243580iMD(long j, String str, JSONObject jSONObject, JSONObject jSONObject2, String str2, boolean z) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
        this.LIZLLL = jSONObject2;
        this.LJ = str2;
        this.LJFF = z;
    }
}
