package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.ShowLinkedLiveRoomsMessage")
/* renamed from: X.09ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2446709ba extends BaseLiveMessage {

    @SerializedName("episode_id")
    public long a;

    @SerializedName("entry_title")
    public String b;

    @SerializedName("linked_live_rooms")
    public List<C2473609fv> c;

    public C2446709ba() {
        this.type = MessageType.SHOW_LINKED_ROOM_MESSAGE;
    }
}
