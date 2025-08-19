package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.UnionLiveInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomUnionLiveMessage")
/* renamed from: X.07LZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LZ extends BaseLiveMessage {

    @SerializedName("union_live_info")
    public UnionLiveInfo a;

    public C07LZ() {
        this.type = MessageType.ROOM_UNION_LIVE_MESSAGE;
    }
}
