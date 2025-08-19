package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoField;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.LinkMicBattleTaskMessage")
/* renamed from: X.09bU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2446109bU extends BaseLiveMessage {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @IgnoreProtoDecode
    public C2446209bV a;

    @ProtoField(MiPushMessage.KEY_CONTENT)
    public transient String b;

    public C2446109bU() {
        setType(MessageType.LINK_MIC_BATTLE_TASK);
    }
}
