package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.BattleUserInfo")
/* renamed from: X.0AP4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AP4 {

    @SerializedName("user")
    public C0AHW LIZ;

    @SerializedName("tags")
    public List<C0APC> LIZIZ;

    @SerializedName("consecutive_record")
    public C0AP6 LIZJ;

    @SerializedName("grade")
    public C0AP0 LIZLLL;

    @SerializedName("grade_change")
    public C265620AMj LJ;

    @SerializedName("team_coach_score")
    public String LJFF;

    @SerializedName("pk_role")
    public int LJI;

    @SerializedName("pk_result")
    public int LJII;

    @SerializedName("multi_pk_team_id")
    public long LJIIIIZZ;
}
