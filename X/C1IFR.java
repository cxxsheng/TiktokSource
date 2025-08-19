package X;

import com.bytedance.android.gamecp.host_api.model.ImageModelLive;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.feed.RankRoundBanner.Item.Rank")
/* renamed from: X.1IFR, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFR {

    @SerializedName("user_id")
    public long LIZ;

    @SerializedName("user_avatar")
    public ImageModelLive LIZIZ;

    @SerializedName("rank")
    public int LIZJ;

    @SerializedName("score")
    public int LIZLLL;
}
