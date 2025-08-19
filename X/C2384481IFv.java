package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.api.moment.VideoFragment")
/* renamed from: X.1IFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384481IFv {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("vid")
    public String LIZIZ;

    @SerializedName("cover")
    public ImageModel LIZJ;

    @SerializedName("fragment_id")
    public long LIZLLL;

    @SerializedName("play_url")
    public String LJ;

    @SerializedName("item_id")
    public long LJFF;

    @SerializedName("status")
    public int LJI;

    @SerializedName("play_number")
    public long LJII;

    @SerializedName("duration")
    public long LJIIIIZZ;

    @SerializedName("paid_live_type")
    public int LJIIIZ;
}
