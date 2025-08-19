package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GameInviteMessage")
/* renamed from: X.09gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2479409gr extends BaseLiveMessage {

    @SerializedName("invite_item")
    public C2518909nE a;

    @SerializedName("invitation_switch")
    public C2479009gn b;

    @SerializedName("config_extra")
    public String c;

    public C2479409gr() {
        this.type = MessageType.GAME_INVITE_MESSAGE;
    }
}
