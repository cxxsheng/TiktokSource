package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChannelGiftMessage")
/* renamed from: X.0r5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579470r5y extends AbstractC1579450r5w {

    @SerializedName("user")
    public User b;

    @SerializedName("rtf_content")
    public Text c;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelGift;
    }
}
