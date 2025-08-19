package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1AWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184921AWh {

    @SerializedName("amount")
    public final int LIZ;

    @SerializedName("amount_type")
    public final int LIZIZ;

    @SerializedName("gift_type")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("desc")
    public final String LJ;

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C2184921AWh() {
        this(0, 0, 0, "", "");
    }

    public C2184921AWh(int i, int i2, int i3, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
