package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.QuizBeginMessage")
/* renamed from: X.09Xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2429709Xg extends BaseLiveMessage {

    @SerializedName("quizInfos")
    public List<C2429909Xi> a;

    @SerializedName("quizID")
    public long b;

    @SerializedName("status")
    public int c = -1;

    public C2429709Xg() {
        this.type = MessageType.GAME_GUESS_PREDICTOR_START_MESSAGE;
    }
}
