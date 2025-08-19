package X;

import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.RoomChannelKickOutMessage")
/* renamed from: X.0r5U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579170r5U extends AbstractC1579450r5w {

    @SerializedName("online_channel_list")
    public List<C1579700r6L> b;

    @SerializedName("toast")
    public String c;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelKickOut;
    }
}
