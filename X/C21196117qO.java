package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.17qO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21196117qO {

    @SerializedName("business_scene")
    public Integer LIZ;

    @SerializedName("callback_scheme")
    public String LIZIZ;

    @SerializedName("charge_type")
    public Integer LIZJ;

    @SerializedName("request_page")
    public String LIZLLL;

    @SerializedName("type")
    public String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public JsonObject LJFF;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }
}
