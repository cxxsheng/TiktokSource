package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.PhoneBody;

/* renamed from: X.15a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20585215a3 {

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("mobile_number")
    public PhoneBody LIZIZ;

    @SerializedName("sms_code")
    public String LIZJ;

    @SerializedName("enterprise_uid")
    public String LIZLLL;

    @SerializedName("submit_key")
    public String LJ;

    public C20585215a3() {
        this(null, null, null, null, null);
    }

    public C20585215a3(Integer num, PhoneBody phoneBody, String str, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = phoneBody;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
