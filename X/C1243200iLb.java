package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0iLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243200iLb<T> {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final JsonObject LIZIZ;

    @SerializedName("status_code")
    public final int LIZJ;

    @SerializedName("data")
    public final T LIZLLL;

    public final T LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        if (this.LIZJ == 0) {
            return true;
        }
        return false;
    }

    public C1243200iLb(String str, JsonObject jsonObject, int i, T t2) {
        this.LIZ = str;
        this.LIZIZ = jsonObject;
        this.LIZJ = i;
        this.LIZLLL = t2;
    }
}
