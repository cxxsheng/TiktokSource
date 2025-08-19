package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GameStatusMessage")
/* renamed from: X.09fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471409fZ extends BaseLiveMessage {

    @SerializedName("gameID")
    public long a;

    @SerializedName("status")
    public int b;

    @SerializedName("config_extra")
    public String c;

    public C2471409fZ() {
        this.type = MessageType.ANCHOR_GAME_STATE_MESSAGE;
    }
}
