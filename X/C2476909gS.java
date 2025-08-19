package X;

import com.bytedance.android.live.base.model.message.IOfficialChannelForAnchorMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.OChannelAnchorMessage")
/* renamed from: X.09gS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476909gS extends BaseLiveMessage implements IOfficialChannelForAnchorMessage {

    @SerializedName("start_timestamp")
    public long a;

    @SerializedName("end_timestamp")
    public long b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("room_id")
    public long d;

    @SerializedName("channel_user")
    public User e;

    @Override // com.bytedance.android.live.base.model.message.IOfficialChannelForAnchorMessage
    public final IBaseUser getChannelUser() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.message.IOfficialChannelForAnchorMessage
    public final long getEndTimeStamp() {
        return this.b;
    }

    public C2476909gS() {
        this.type = MessageType.OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE;
    }
}
