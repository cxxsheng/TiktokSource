package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0oGR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470640oGR {

    @SerializedName("icon")
    @Expose
    public C1470650oGS LIZIZ;

    @SerializedName("cover_url")
    @Expose
    public C1470650oGS LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @Expose
    public JsonObject LJ;

    @SerializedName("app_name")
    @Expose
    public String LJFF;

    @SerializedName("mp_live_channel")
    @Expose
    public String LJI;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    @Expose
    public String LIZ = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    @Expose
    public String LIZJ = "";

    public final String LIZ() {
        return this.LJFF;
    }

    public final C1470650oGS LIZIZ() {
        return this.LIZLLL;
    }

    public final JsonObject LIZJ() {
        return this.LJ;
    }

    public final C1470650oGS LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final void LJII(String str) {
        this.LJI = str;
    }
}
