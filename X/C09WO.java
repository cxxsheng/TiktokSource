package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.QuizResultMessage")
/* renamed from: X.09WO, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WO extends BaseLiveMessage {

    @SerializedName("quiz_result")
    public C2449109by a;

    public C09WO() {
        this.type = MessageType.QUIZ_RESULT_MESSAGE;
    }
}
