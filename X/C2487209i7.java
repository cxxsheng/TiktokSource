package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.UpdateFanTicketMessage")
/* renamed from: X.09i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2487209i7 extends BaseLiveMessage {

    @SerializedName("room_fan_ticket_count_text")
    public String a;

    @SerializedName("room_fan_ticket_count")
    public Long b;

    @SerializedName("force_update")
    public boolean c;

    public C2487209i7() {
        this.type = MessageType.UPDATE_FAN_TICKET_MESSAGE;
    }
}
