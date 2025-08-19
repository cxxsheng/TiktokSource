package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CommentaryChangeMessage")
/* renamed from: X.0AGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264210AGy extends BaseLiveMessage {

    @SerializedName("commentary_room_info")
    public CommentaryRoomInfo a;

    @SerializedName("operation")
    public int b;

    public C264210AGy() {
        this.type = MessageType.COMMENTARY_CHANGE_MESSAGE;
    }
}
