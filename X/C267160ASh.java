package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.data.FreeCellData")
/* renamed from: X.0ASh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267160ASh {

    @SerializedName("gift_id")
    public long LIZ;

    @SerializedName("time_now_ms")
    public long LIZIZ;

    @SerializedName("time_start_ms")
    public long LIZJ;

    @SerializedName("time_freeze_end_ms")
    public long LIZLLL;

    @SerializedName("time_double_end_ms")
    public long LJ;

    @SerializedName("time_end_ms")
    public long LJFF;

    @SerializedName("free_cell_length")
    public long LJI;

    @SerializedName("is_freeze")
    public boolean LJII;

    @SerializedName("is_double")
    public boolean LJIIIIZZ;

    @SerializedName("contribute_most_user")
    public User LJIIIZ;

    @SerializedName("contribute_most_coins")
    public long LJIIJ;

    @SerializedName("distance_from_previous_one")
    public long LJIIJJI;

    @SerializedName("index_in_day_ranklist")
    public long LJIIL;
}
