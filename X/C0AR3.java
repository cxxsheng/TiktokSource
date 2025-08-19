package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.interact.PunishEffect;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;

@ProtoMessage("webcast.im.LinkMicBattlePunish")
/* renamed from: X.0AR3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AR3 extends BaseLiveMessage {

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int a;

    @SerializedName("punish_effect_list")
    public List<PunishEffect> b;

    @SerializedName("prompts")
    public String c;

    @SerializedName("mvp")
    public User d;

    @SerializedName("medicine_count")
    public int e;

    @SerializedName("target_effect")
    public PunishEffect f;

    @SerializedName("start_time")
    public long g;

    @SerializedName("target_user")
    public User h;

    @SerializedName("speedy_gift_id")
    public long i;

    @SerializedName("duration")
    public long j;

    @SerializedName("channel_id")
    public long k;

    @SerializedName("battle_id")
    public long l;

    public C0AR3() {
        this.type = MessageType.LINK_MIC_BATTLE_PUNISH;
    }
}
