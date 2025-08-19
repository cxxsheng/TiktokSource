package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.QuizStartMessage")
/* renamed from: X.09Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2435309Zk extends BaseLiveMessage {

    @SerializedName("display_text")
    public Text a;

    public C2435309Zk() {
        this.type = MessageType.QUIZ_START_MESSAGE;
    }
}
