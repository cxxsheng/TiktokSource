package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChannelAccessMessage")
/* renamed from: X.0r5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579370r5o extends AbstractC1579450r5w {

    @SerializedName("user")
    public User b;

    @SerializedName("inviter")
    public User c;

    @SerializedName("type")
    public int d;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelAccess;
    }
}
