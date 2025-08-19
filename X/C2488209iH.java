package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@ProtoMessage("webcast.im.TopLeftBubbleMessage")
/* renamed from: X.09iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2488209iH extends BaseLiveMessage {

    @SerializedName("bubble_config")
    public C262260A9l a;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> b;

    public C2488209iH() {
        setType(MessageType.TOP_LEFT_BUBBLE_MESSAGE);
    }
}
