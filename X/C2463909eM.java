package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.GameInviteReplyMessage")
/* renamed from: X.09eM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2463909eM extends BaseLiveMessage {

    @SerializedName("reply")
    public int a;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String b;

    public C2463909eM() {
        this.type = MessageType.GAME_INVITE_REPLY_MESSAGE;
    }
}
