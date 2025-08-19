package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VR4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VR4 {

    @SerializedName("show_name")
    public final String LIZ;

    @SerializedName("user_id")
    public final String LIZIZ;

    @SerializedName("login_platform")
    public final String LIZJ;

    @SerializedName("order")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0VR4) {
            return CheckNpe.checkEqual(((C0VR4) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiAccountsLoginIn:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public C0VR4() {
        this("", "", "", 0);
    }

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("show_name", this.LIZ);
        jSONObject.put("user_id", this.LIZIZ);
        jSONObject.put("login_platform", this.LIZJ);
        jSONObject.put("order", this.LIZLLL);
        return jSONObject;
    }

    public C0VR4(String showName, String userId, String loginPlatform, int i) {
        Intrinsics.checkNotNullParameter(showName, "showName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(loginPlatform, "loginPlatform");
        this.LIZ = showName;
        this.LIZIZ = userId;
        this.LIZJ = loginPlatform;
        this.LIZLLL = i;
    }
}
