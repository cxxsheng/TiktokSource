package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.OChannelModifyMessage")
/* renamed from: X.09fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472609fl extends BaseLiveMessage {

    @SerializedName("start_timestamp")
    public long a;

    @SerializedName("end_timestamp")
    public long b;

    @SerializedName("channel_uid")
    public long c;

    @SerializedName("channel_open_id")
    public String d;

    public C2472609fl() {
        this.type = MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE;
    }

    public final String LJIILJJIL() {
        return UserIdCompat.CC.userId(Long.valueOf(this.c), this.d);
    }
}
