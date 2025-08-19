package X;

import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChannelSaveGroupMessage")
/* renamed from: X.0r6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580040r6t extends AbstractC1579450r5w {

    @SerializedName("con_id")
    public String b;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelSocialGroup;
    }
}
