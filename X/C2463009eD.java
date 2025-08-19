package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

@ProtoMessage("webcast.im.ChijiNoticeMessage")
/* renamed from: X.09eD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463009eD extends BaseLiveMessage {

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int a;

    @SerializedName("banner_url")
    public String b;

    public C2463009eD() {
        this.type = MessageType.CHIJI_NOTICE_MESSAGE;
    }
}
