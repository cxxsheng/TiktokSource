package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.MagicGestureActivityMessage")
/* renamed from: X.09fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472409fj extends BaseLiveMessage {

    @SerializedName("status")
    public int a;

    @SerializedName("effect_id")
    public String b;

    @SerializedName("action_type")
    public int c;

    @SerializedName("action_schema")
    public String d;

    @SerializedName("biz_id")
    public String e;

    public C2472409fj() {
        this.type = MessageType.MAGIC_GESTURE_ACTIVITY_MESSAGE;
    }
}
