package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChannelEmojiChatMessage")
/* renamed from: X.0r75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580160r75 extends AbstractC1579450r5w {

    @SerializedName("user")
    public User b;

    @SerializedName("emoji_id")
    public long c;

    @SerializedName("emoji_content")
    public Text d;

    @SerializedName("default_content")
    public String e;
    public boolean f;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelEmojiChat;
    }
}
