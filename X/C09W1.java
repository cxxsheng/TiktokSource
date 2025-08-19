package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.QuizAnchorStatusMessage")
/* renamed from: X.09W1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09W1 extends BaseLiveMessage {

    @SerializedName("items")
    public List<C2445509bO> a;

    public C09W1() {
        this.type = MessageType.PREDICTOR_ANCHOR_STATUS_MESSAGE;
    }
}
