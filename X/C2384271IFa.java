package X;

import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.api.feed.FeedExtra")
/* renamed from: X.1IFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384271IFa extends Extra {

    @SerializedName("cost")
    public long LIZ;

    @SerializedName("rank_round_banner")
    public C1IFW LIZIZ;

    @SerializedName("unread_extra")
    public String LIZJ;

    @SerializedName("log_pb")
    @IgnoreProtoDecode
    public JsonObject LIZLLL;

    @SerializedName("max_time")
    public long LJ;

    @SerializedName("min_time")
    public long LJFF;

    @SerializedName("req_id")
    @IgnoreProtoDecode
    public String LJI;

    @SerializedName("banner")
    public C1IFL LJII;

    @SerializedName("total")
    public int LJIIIIZZ;

    @SerializedName("style")
    public int LJIIIZ;

    @SerializedName("offset")
    public long LJIIJ;

    @SerializedName("offset_type")
    public int LJIIJJI;
}
