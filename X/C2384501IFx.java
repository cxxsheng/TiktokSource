package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.api.moment.HistoryPrecipitationDetail")
/* renamed from: X.1IFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384501IFx extends C265680AMp {

    @SerializedName("start_time")
    public long LIZ;

    @SerializedName("end_time")
    public long LIZIZ;

    @SerializedName("room_id")
    public long LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("is_hide")
    public boolean LJ;

    @SerializedName("moment_list")
    public List<C2384481IFv> LJFF;

    @SerializedName("record_list")
    public List<C2384481IFv> LJI;

    @SerializedName("replay_list")
    public List<C2384481IFv> LJII;

    @SerializedName("total_user")
    public long LJIIIIZZ;

    @SerializedName("unpublish_moment_list")
    public List<C2384481IFv> LJIIIZ;

    @SerializedName("unpublish_replay_list")
    public List<C2384481IFv> LJIIJ;

    @SerializedName("type")
    public int LJIIJJI;

    @SerializedName("fold_count")
    public long LJIIL;

    @SerializedName("fold_max_time")
    public long LJIILIIL;
}
