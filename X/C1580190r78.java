package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.RoomChannelChatMessage")
/* renamed from: X.0r78, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580190r78 extends AbstractC1579450r5w {

    @SerializedName("user")
    public User b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("rtf_content_v2")
    public Text d;

    @SerializedName("show_identity")
    public int e;

    @SerializedName("mention")
    public boolean f;
    public boolean g;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelChat;
    }
}
