package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.ChatLikeMessage")
/* renamed from: X.09zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2597609zv extends BaseLiveMessage {

    @SerializedName("total_msg_data")
    public Map<Long, C2598009zz> a;

    public C2597609zv() {
        this.type = MessageType.CHAT_LIKE;
    }
}
