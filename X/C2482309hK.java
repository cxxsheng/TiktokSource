package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.09hK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2482309hK extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName("color")
    public String b;

    @SerializedName("traceid")
    public String c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("action_content")
    public String e;

    @SerializedName("action_type")
    public String f;

    @SerializedName("push_message_display_time")
    public long g;

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        return true;
    }

    public C2482309hK() {
        this.type = MessageType.ROOM_RICH_CHAT_MESSAGE;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().getDisplayText() != null) {
            return true;
        }
        return false;
    }
}
