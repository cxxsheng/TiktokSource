package X;

import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BattleTeamTaskAskMessage")
/* renamed from: X.09a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2437009a1 extends BaseLiveMessage {

    @SerializedName("team_task_json")
    public String a;

    public C2437009a1() {
        this.type = MessageType.LINK_MIC_BATTLE_TEAM_TASK_ASK;
    }
}
