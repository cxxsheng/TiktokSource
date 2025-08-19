package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BattleCancelMessage")
/* renamed from: X.09Yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2433609Yt extends BaseLiveMessage {

    @SerializedName("channel_id")
    public long a;

    public C2433609Yt() {
        this.type = MessageType.LINK_MIC_BATTLE_CANCEL;
    }
}
