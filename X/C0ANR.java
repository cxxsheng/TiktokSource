package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.data.BattleMode.StealTowerData")
/* renamed from: X.0ANR, reason: invalid class name */
/* loaded from: classes51.dex */
public class C0ANR {

    @SerializedName("start_time")
    public long LIZ;

    @SerializedName("finish_time")
    public long LIZIZ;

    @SerializedName("duration")
    public int LIZJ;

    @SerializedName("open_score")
    public int LIZLLL;

    @SerializedName("target_score")
    public int LJ;

    @SerializedName("attacker_id")
    public String LJFF;

    @SerializedName("finish")
    public boolean LJI;

    @SerializedName("win")
    public int LJII;

    @SerializedName("trigger_time")
    public int LJIIIIZZ;

    @SerializedName("count")
    public int LJIIIZ;
}
