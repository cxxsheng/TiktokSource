package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomBackgroundMessage")
/* renamed from: X.09Zm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2435509Zm extends BaseLiveMessage implements InterfaceC2435609Zn {

    @SerializedName("room_background")
    public ImageModel a;

    @Override // X.InterfaceC2435609Zn
    public final IImageModel getRoomBackground() {
        return this.a;
    }

    public C2435509Zm() {
        this.type = MessageType.ROOM_BG_MESSAGE;
    }
}
