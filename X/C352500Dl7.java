package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Dl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C352500Dl7 {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ;

    @SerializedName("button_text")
    public final String LIZLLL;

    @SerializedName("button_action")
    public final String LJ;

    @SerializedName("debounce_time")
    public final Integer LJFF;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C352500Dl7() {
        this(null, null, null, null, null, null);
    }

    public C352500Dl7(String str, String str2, String str3, String str4, String str5, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = num;
    }
}
