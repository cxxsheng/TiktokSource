package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.OChannelUserMessage")
/* renamed from: X.09fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472809fn extends BaseLiveMessage {

    @SerializedName("start_timestamp")
    public long a;

    @SerializedName("end_timestamp")
    public long b;

    @SerializedName("max_enter_time")
    public long c;

    @SerializedName("room_id")
    public long d;

    public C2472809fn() {
        this.type = MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE;
    }
}
