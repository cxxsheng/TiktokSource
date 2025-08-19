package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.01Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C350401Hn {
    public static final JsonObject LIZLLL;

    @SerializedName("enable")
    public final boolean LIZ = false;

    @SerializedName("enable_collect_stack")
    public final boolean LIZIZ = false;

    @SerializedName("sample_rate")
    public final JsonObject LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZJ() {
        JsonObject jsonObject = this.LIZJ;
        if (jsonObject == null) {
            return LIZLLL;
        }
        return jsonObject;
    }

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("default", (Number) 0);
        jsonObject.addProperty("android/telephony/TelephonyManager#getNetworkType", (Number) 0);
        LIZLLL = jsonObject;
    }
}
