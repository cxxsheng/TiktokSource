package X;

import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.ReplyRoomChannelMessage")
/* renamed from: X.0r5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579150r5S extends AbstractC1579450r5w {

    @SerializedName("channel_info")
    public C1579700r6L b;

    @SerializedName("permit")
    public boolean c;

    @SerializedName("toast")
    public String d;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelAccessReply;
    }
}
