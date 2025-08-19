package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.15Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20545715Ky {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZ = "[friend_name] 提醒你打开私信通知";

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZIZ = "打开后，仅接收来自朋友的私信通知";

    @SerializedName("primary_btn_text")
    public String LIZJ = "立即开启";

    @SerializedName("secondary_btn_text")
    public String LIZLLL = "以后再说";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }
}
