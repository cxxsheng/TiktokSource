package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomStreamAdaptationMessage")
/* renamed from: X.09vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2571509vi extends BaseLiveMessage {

    @SerializedName("adaptation_height_ratio")
    public float b;

    @SerializedName("adaptation_body_center_ratio")
    public float c;

    @SerializedName("adaptation_content_top_ratio")
    public float d;

    @SerializedName("adaptation_type")
    public int a = 1;

    @SerializedName("adaptation_content_bottom_ratio")
    public float e = 1.0f;

    public C2571509vi() {
        this.type = MessageType.STREAM_ADAPTATION_MESSAGE;
    }
}
