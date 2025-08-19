package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.QuizAudienceStatusMessage")
/* renamed from: X.09WL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WL extends BaseLiveMessage {

    @SerializedName("quiz_list")
    public List<C2445309bM> a;

    public C09WL() {
        this.type = MessageType.PREDICTOR_AUDIENCE_STATUS_MESSAGE;
    }
}
