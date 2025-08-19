package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.OfficialRoomMessage")
/* renamed from: X.07G9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07G9 extends BaseLiveMessage {

    @SerializedName("official_room_info")
    public C0A1K a;

    public final C0A1K LJIILJJIL() {
        return this.a;
    }

    public C07G9() {
        this.type = MessageType.OFFICIAL_ROOM_MESSAGE;
    }
}
