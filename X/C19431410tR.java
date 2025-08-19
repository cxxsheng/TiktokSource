package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.10tR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19431410tR {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("sub_title")
    public final String LIZIZ;

    @SerializedName("button")
    public final String LIZJ;

    @SerializedName("show_limit")
    public final int LIZLLL;

    @SerializedName("exit_hour")
    public final int LJ;

    @SerializedName("default_toast_text")
    public final String LJFF;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C19431410tR() {
        this(null, null, null, 1, UserPublishActiveness.INVALID_VALUE, null);
    }

    public C19431410tR(String str, String str2, String str3, int i, int i2, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = str4;
    }
}
