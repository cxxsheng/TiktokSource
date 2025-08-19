package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.CreateRedPacketMessage")
/* renamed from: X.09WX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WX extends BaseLiveMessage {

    @SerializedName("red_packets")
    public List<C2447309bg> a;

    public C09WX() {
        setType(MessageType.CREATE_RED_PACKET);
    }
}
