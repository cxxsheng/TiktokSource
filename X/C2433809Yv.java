package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.NobleEnterLeaveMessage")
/* renamed from: X.09Yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2433809Yv extends BaseLiveMessage {

    @SerializedName("noble_count")
    public long a;

    public C2433809Yv() {
        this.type = MessageType.NOBLE_ENTER_LEAVE_MESSAGE;
    }
}
