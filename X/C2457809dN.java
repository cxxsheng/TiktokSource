package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.GameGiftStatusMessage")
/* renamed from: X.09dN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2457809dN extends BaseLiveMessage {

    @SerializedName("game_id")
    public long a;

    @SerializedName("status")
    public int b;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String c;

    public C2457809dN() {
        this.type = MessageType.ANCHOR_GAME_GIFT_STATUS_MESSAGE;
    }
}
