package X;

import com.bytedance.android.livesdk.chatroom.model.GameQuizInfo;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GamblingStatusChangedMessage")
/* renamed from: X.09gJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476009gJ extends BaseLiveMessage {

    @SerializedName("prev_status")
    public int a;

    @SerializedName("game_quiz_info")
    public GameQuizInfo b;

    public final GameQuizInfo LJIILJJIL() {
        return this.b;
    }

    public C2476009gJ() {
        this.type = MessageType.GAME_QUIZ;
    }
}
