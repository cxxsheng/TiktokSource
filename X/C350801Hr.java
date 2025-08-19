package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.01Hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C350801Hr {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("subtitle")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C350801Hr() {
        this("", "");
    }

    public C350801Hr(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
