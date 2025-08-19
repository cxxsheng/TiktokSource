package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

@ProtoMessage("webcast.im.RealTimePlayBackMessage")
/* renamed from: X.09eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2465909eg extends BaseLiveMessage {

    @SerializedName("realtime_playback_enabled")
    public boolean a;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String b;

    @SerializedName("message_text")
    public String c;

    public final boolean LJIILJJIL() {
        return this.a;
    }

    public C2465909eg() {
        this.type = MessageType.LIVE_PLAY_BACK_SIGNAL;
    }
}
