package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.RoomImgMessage")
/* renamed from: X.09ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466109ei extends BaseLiveMessage {

    @SerializedName("action")
    public long a;

    @SerializedName("bg_img_url")
    public String b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    public C2466109ei() {
        this.type = MessageType.ROOM_IMG_MESSAGE;
    }
}
