package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GameBackgroundImageMessage")
/* renamed from: X.09gF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475609gF extends BaseLiveMessage implements InterfaceC1185304dc {

    @SerializedName("image")
    public ImageModel a;

    @SerializedName("change_ms")
    public Long b;

    @Override // X.InterfaceC1185304dc
    public final Long LJ() {
        return this.b;
    }

    @Override // X.InterfaceC1185304dc
    public final IImageModel getImage() {
        return this.a;
    }

    public C2475609gF() {
        this.type = MessageType.GAME_ROOM_BG_MESSAGE;
    }
}
