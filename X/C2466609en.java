package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.UserStatsMessage")
/* renamed from: X.09en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466609en extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName("user_id")
    public long b;

    @SerializedName("user_open_id")
    public String c;

    @SerializedName("action_type")
    public long d;

    public final long LJIILJJIL() {
        return this.d;
    }

    public C2466609en() {
        this.type = MessageType.USER_STATS;
    }

    public final String getUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.b), this.c);
    }
}
