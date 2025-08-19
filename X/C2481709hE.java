package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.FansclubGuideMessage")
/* renamed from: X.09hE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2481709hE extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Text a;

    @SerializedName("sub_title")
    public Text b;

    public C2481709hE() {
        setType(MessageType.FANS_CLUB_GUIDE);
    }
}
