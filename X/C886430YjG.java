package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0YjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886430YjG {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public JsonObject LIZ;

    @SerializedName("summary")
    public JsonObject LIZIZ;

    @SerializedName("info")
    public JsonObject LIZJ;

    @SerializedName("data_ext")
    public JsonObject LIZLLL;

    @SerializedName("emphasized")
    public JsonObject LJ;

    @SerializedName("content_origin")
    public String LJFF;

    public final String LIZ() {
        return this.LJFF;
    }

    public final JsonObject LIZIZ() {
        return this.LIZJ;
    }

    public final JsonObject LIZJ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZLLL() {
        return this.LIZ;
    }
}
