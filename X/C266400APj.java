package X;

import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.BattleRival")
/* renamed from: X.0APj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266400APj {

    @IgnoreProtoFieldCheck
    @SerializedName("room")
    public Room LIZ;

    @SerializedName("extra_info")
    public RivalExtraInfo LIZIZ;

    @SerializedName("tags")
    public List<C0APC> LIZJ;

    @SerializedName("room_tags")
    public List<C0APC> LIZLLL;

    @SerializedName("user_tags")
    public List<C0APC> LJ;

    @SerializedName("recommend_reason")
    public String LJFF;

    @SerializedName("is_highlight")
    public boolean LJI;

    @SerializedName("invite_button")
    public C0ARB LJII;

    @SerializedName("activity_medal")
    public C0AP2 LJIIIIZZ;

    @SerializedName("from_server_invite_type")
    public int LJIIIZ;
}
