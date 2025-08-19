package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.RealTimeChatLikeMessage")
/* renamed from: X.09zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2597809zx extends BaseLiveMessage {

    @SerializedName("need_refresh")
    public Map<Long, C2598009zz> a;

    public C2597809zx() {
        this.type = MessageType.REALTIME_CHAT_LIKE;
    }
}
