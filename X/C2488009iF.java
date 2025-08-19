package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomBorderMessage")
/* renamed from: X.09iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2488009iF extends BaseLiveMessage {

    @SerializedName("border_info")
    public RoomBorderInfo a;

    public C2488009iF() {
        this.type = MessageType.ROOM_BORDER_MESSAGE;
    }
}
