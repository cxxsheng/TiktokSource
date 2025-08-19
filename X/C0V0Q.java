package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0V0Q, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0V0Q {

    @SerializedName("error_code")
    public Integer LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZIZ;
    public BaseApiResponse LIZJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C0V0Q() {
        this(0, "");
    }

    public C0V0Q(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
