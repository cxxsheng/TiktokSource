package X;

import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomSecretCreateMessage")
/* renamed from: X.0r5T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579160r5T extends AbstractC1579450r5w {

    @SerializedName("channel_info")
    public C1579700r6L b;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelSecretChatCreate;
    }
}
