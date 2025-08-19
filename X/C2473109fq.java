package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.RoomAuthInterventionVerifyMessage")
/* renamed from: X.09fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2473109fq extends BaseLiveMessage implements InterfaceC917340Zs1 {

    @SerializedName("name")
    public String a;

    @SerializedName("status")
    public long b;

    @SerializedName("unableStyle")
    public int c;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String d;

    @SerializedName("switch_status_tip_msg")
    public String e;

    @SerializedName("switch_status_anchor_tip_msg")
    public String f;

    @Override // X.InterfaceC917340Zs1
    public final String getName() {
        return this.a;
    }

    @Override // X.InterfaceC917340Zs1
    public final long getStatus() {
        return this.b;
    }

    public C2473109fq() {
        this.type = MessageType.ROOM_AUTH_INTERVENTION_MESSAGE;
    }
}
