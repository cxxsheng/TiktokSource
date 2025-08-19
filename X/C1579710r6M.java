package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.RoomChannelStateMessage")
/* renamed from: X.0r6M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579710r6M extends AbstractC1579450r5w {

    @SerializedName("member_count")
    public long b;

    @SerializedName("top_user_list")
    public List<User> c;

    @SerializedName("channel_name")
    public String d;

    @SerializedName("owner")
    public User e;

    @SerializedName("need_approval_user")
    public User f;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelState;
    }
}
