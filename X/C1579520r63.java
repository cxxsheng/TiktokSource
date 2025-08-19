package X;

import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChannelRoleMessage")
/* renamed from: X.0r63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579520r63 extends AbstractC1579450r5w {

    @SerializedName("new_role")
    public int b;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelRole;
    }
}
