package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.GradeBuffAnchorShareMessage")
/* renamed from: X.09hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2485609hr extends BaseLiveMessage {

    @SerializedName("scheme_url")
    public String a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Text b;

    @SerializedName("score")
    public int c;

    public C2485609hr() {
        setType(MessageType.GRADE_BUFF_ANCHOR_SHARE_MESSAGE);
    }
}
