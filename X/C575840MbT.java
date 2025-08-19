package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0MbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575840MbT {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("subtitle")
    public final String LIZIZ;

    @SerializedName("create_group")
    public final String LIZJ;

    @SerializedName("send")
    public final String LIZLLL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C575840MbT() {
        this(null, null, null, null);
    }

    public C575840MbT(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
