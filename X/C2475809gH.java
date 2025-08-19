package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;

@ProtoMessage("webcast.im.GameChannelMessage")
/* renamed from: X.09gH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475809gH extends BaseLiveMessage {

    @SerializedName("game_id")
    public long a;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public long b;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String c;

    @SerializedName("user")
    public User d;

    public C2475809gH() {
        this.type = MessageType.GAME_CHANNEL_MESSAGE;
    }
}
