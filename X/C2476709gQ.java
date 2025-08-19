package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.HotRoomInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.HotRoomMessage")
/* renamed from: X.09gQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476709gQ extends BaseLiveMessage {

    @SerializedName("info")
    public HotRoomInfo a;

    public final HotRoomInfo LJIILJJIL() {
        return this.a;
    }

    public C2476709gQ() {
        this.type = MessageType.HOT_ROOM;
    }
}
