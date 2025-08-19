package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.battle.RecordResponse.BattleRecord")
/* renamed from: X.0AP8, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AP8 {

    @SerializedName("user_info")
    public C0AP4 LIZ;

    @SerializedName("battle_start_time")
    public long LIZIZ;

    @SerializedName("rival_living_room_id")
    public long LIZJ;

    @SerializedName("battle_result_type")
    public int LIZLLL;

    @SerializedName("own_historic_room_id")
    public long LJ;

    @SerializedName("channel_id")
    public long LJFF;

    @SerializedName("match_type")
    public int LJI;

    @SerializedName("rival_open_id")
    public String LJII;

    @SerializedName("rival_living_room")
    public Room LJIIIIZZ;
}
