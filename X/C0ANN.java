package X;

import com.bytedance.android.livesdk.chatroom.model.interact.BattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.BattleLinkerInviteMessageExtra")
/* renamed from: X.0ANN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANN {

    @SerializedName("match_type")
    public int LIZ;

    @SerializedName("tips")
    public String LIZIZ;

    @SerializedName("invite_type")
    public int LIZJ;

    @SerializedName("sub_type")
    public int LIZLLL;

    @SerializedName(Scene.SCENE_SERVICE)
    public int LJ;

    @SerializedName("theme")
    public String LJFF;

    @SerializedName("duration")
    public int LJI;

    @SerializedName("invite_room")
    public Room LJII;

    @SerializedName("game_info")
    public C0ANK LJIIIIZZ;

    @SerializedName("tags")
    public List<BattleRivalTag> LJIIIZ;

    @SerializedName("preview_live_stream")
    public boolean LJIIJ;

    @SerializedName("room_tags")
    public List<BattleRivalTag> LJIIJJI;

    @SerializedName("user_tags")
    public List<BattleRivalTag> LJIIL;

    @SerializedName("recommend_reason")
    public String LJIILIIL;

    @SerializedName("activity_name")
    public String LJIILJJIL;

    @SerializedName("switch_play_mode")
    public int LJIILL;
}
