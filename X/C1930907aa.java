package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomHotSentenceMessage")
/* renamed from: X.07aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1930907aa extends BaseLiveMessage {

    @SerializedName("hot_sentence_info")
    public String a;

    public C1930907aa() {
        this.type = MessageType.ROOM_HOTSPOT_MESSAGE;
    }
}
