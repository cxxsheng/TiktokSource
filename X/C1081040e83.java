package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0e83, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081040e83 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ;

    @SerializedName("subtitle")
    public String LIZIZ;

    @SerializedName("toast")
    public String LIZJ;

    @SerializedName("fail_toast")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1081040e83() {
        this(null, null, null, null);
    }

    public C1081040e83(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
