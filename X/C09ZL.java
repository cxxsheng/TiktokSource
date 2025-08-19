package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CarBallShowMessage")
/* renamed from: X.09ZL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09ZL extends BaseLiveMessage {

    @SerializedName("is_show")
    public boolean a;

    public C09ZL() {
        this.type = MessageType.CAR_SHOW_MESSAGE;
    }
}
