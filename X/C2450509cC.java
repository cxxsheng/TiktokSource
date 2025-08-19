package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.GamePVPMessage")
/* renamed from: X.09cC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2450509cC extends BaseLiveMessage {

    @SerializedName("game_id")
    public long a;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String b;

    public C2450509cC() {
        this.type = MessageType.GAME_ZHUFEN_MESSAGE;
    }
}
