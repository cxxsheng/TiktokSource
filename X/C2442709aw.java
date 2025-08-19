package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomGroupChannelNotifyMessage")
/* renamed from: X.09aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2442709aw extends BaseLiveMessage {

    @SerializedName("group_id")
    public long a;

    public C2442709aw() {
        this.type = MessageType.ROOM_GROUP_CHANNEL_NOTIFY;
    }
}
