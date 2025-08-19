package X;

import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomChannelDisbandMessage")
/* renamed from: X.0r5R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579140r5R extends AbstractC1579450r5w {

    @SerializedName("toast")
    public String b;

    @Override // X.AbstractC1579450r5w
    public final InteractivityMessageType LJIILJJIL() {
        return InteractivityMessageType.RoomChannelDisband;
    }
}
