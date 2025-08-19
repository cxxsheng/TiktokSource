package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomAuthMessage")
/* renamed from: X.07Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1889107Li extends BaseLiveMessage {

    @SerializedName("show_user_card")
    public boolean a;

    public C1889107Li() {
        this.type = MessageType.ROOM_AUTH_MESSAGE;
    }
}
