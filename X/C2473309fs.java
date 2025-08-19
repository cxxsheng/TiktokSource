package X;

import com.bytedance.android.live.base.model.message.IRoomVerifyMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.RoomVerifyMessage")
/* renamed from: X.09fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2473309fs extends BaseLiveMessage implements IRoomVerifyMessage {

    @SerializedName("action")
    public int a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName("unable_style")
    public int c;

    @SerializedName("tip_content")
    public String d;

    @SerializedName("anchor_switch")
    public int e;

    @SerializedName("switch_status_tip_msg")
    public String f;

    @SerializedName("switch_status_anchor_tip_msg")
    public String g;

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final void LJIIL() {
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final void LJIILIIL() {
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final int LJI() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final int getAnchorSwitch() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final String getContent() {
        return this.b;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final String getSwitchStatusAnchorTipMsg() {
        return this.g;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final String getSwitchStatusTipMsg() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final String getTipContent() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomVerifyMessage
    public final int getUnableStyle() {
        return this.c;
    }

    public C2473309fs() {
        setType(MessageType.ROOM_VERIFY);
    }
}
