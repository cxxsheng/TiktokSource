package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.QuizChangeMessage")
/* renamed from: X.09WH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WH extends BaseLiveMessage {

    @SerializedName("quiz_change_data")
    public List<C09WJ> a;

    public C09WH() {
        this.type = MessageType.QUIZ_CHANGE_MESSAGE;
    }
}
