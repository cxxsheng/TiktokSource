package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.ranklist.Rank")
/* renamed from: X.0ANT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANT {

    @SerializedName("user")
    public User LIZ;

    @SerializedName("score")
    public long LIZIZ;

    @SerializedName("rank")
    public long LIZJ;

    @SerializedName("gap_description")
    public String LIZLLL;

    @SerializedName("raw_ad_data")
    public String LJ;

    @SerializedName("room")
    public C0ANV LJFF;

    @SerializedName("label")
    public String LJI;
}
