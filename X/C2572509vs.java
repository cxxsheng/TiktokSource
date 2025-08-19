package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.ProfileViewMessage")
/* renamed from: X.09vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2572509vs extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Text a;

    @SerializedName("sub_title")
    public Text b;

    @SerializedName("show_duration")
    public Long c;

    @SerializedName("source")
    public int d;

    public C2572509vs() {
        setType(MessageType.PROFILE_VIEW_MESSAGE);
    }
}
