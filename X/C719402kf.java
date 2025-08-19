package X;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.02kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C719402kf {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName("conf")
    public JsonElement b;

    @SerializedName("cel")
    public String c;

    @SerializedName("key")
    public String d;

    public final String LIZ() {
        return this.c;
    }

    public final JsonElement LIZIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final String getKey() {
        return this.d;
    }

    public C719402kf() {
        this(null, null, null, null);
    }

    public final void LIZLLL(String str) {
        this.c = str;
    }

    public final void LJ(JsonElement jsonElement) {
        this.b = jsonElement;
    }

    public final void LJFF(String str) {
        this.d = str;
    }

    public final void LJI(String str) {
        this.a = str;
    }

    public C719402kf(String str, JsonElement jsonElement, String str2, String str3) {
        this.a = str;
        this.b = jsonElement;
        this.c = str2;
        this.d = str3;
    }
}
