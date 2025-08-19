package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomTopMessage")
/* renamed from: X.0A1C, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1C extends BaseLiveMessage {

    @SerializedName("action_icon")
    public ImageModel a;

    @SerializedName("fold_duration")
    public int b;

    @SerializedName("display_duration")
    public int c;

    @SerializedName("first_title")
    public Text d;

    @SerializedName("second_title")
    public Text e;

    public C0A1C() {
        this.type = MessageType.ROOM_TOP_MESSAGE;
    }
}
