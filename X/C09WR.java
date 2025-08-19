package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.SandwichBorderMessage")
/* renamed from: X.09WR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WR extends BaseLiveMessage {

    @SerializedName("sandwich_border_info")
    public C2452809cZ a;

    public C09WR() {
        this.type = MessageType.SANDWICH_BORDER_MESSAGE;
    }
}
