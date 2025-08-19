package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GameStatusUpdateMessage")
/* renamed from: X.09gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2479209gp extends BaseLiveMessage {

    @SerializedName("anchor_id")
    public long a;

    @SerializedName("room_id")
    public long b;

    @SerializedName("game_id")
    public long c;

    @SerializedName("game_kind")
    public int d;

    @SerializedName("round_id")
    public long e;

    @SerializedName("event_time")
    public int f;

    @SerializedName("present_msg_type")
    public int g;

    @SerializedName("config_extra")
    public String h;

    @SerializedName("play_kind")
    public long i;

    @SerializedName("switch_id")
    public long j;

    public C2479209gp() {
        this.type = MessageType.GAME_UPDATE_PRESENT_MESSAGE;
    }
}
