package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.12iL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19872212iL {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("button_text")
    public final String LIZJ;

    @SerializedName("gift_count")
    public final int LIZLLL;

    @SerializedName("balance_amount")
    public final int LJ;

    public C19872212iL() {
        this(null, null, null, 0, 0);
    }

    public C19872212iL(String str, String str2, String str3, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
