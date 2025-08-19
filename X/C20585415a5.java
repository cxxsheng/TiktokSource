package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net.PhoneBody;

/* renamed from: X.15a5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20585415a5 {

    @SerializedName("mobile_number")
    public PhoneBody LIZ;

    @SerializedName("sms_code_type")
    public Integer LIZIZ;

    public C20585415a5() {
        this(null, null);
    }

    public C20585415a5(PhoneBody phoneBody, Integer num) {
        this.LIZ = phoneBody;
        this.LIZIZ = num;
    }
}
