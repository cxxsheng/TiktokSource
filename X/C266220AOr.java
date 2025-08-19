package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.gift.GiftExhibitionHomeResponse.Data")
/* renamed from: X.0AOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266220AOr {

    @SerializedName("anchor_name")
    public String LIZ;

    @SerializedName("lighted_items")
    public List<C266200AOp> LIZIZ;

    @SerializedName("unlighted_items")
    public List<C266200AOp> LIZJ;

    @SerializedName("default_gift")
    public C266200AOp LIZLLL;

    @SerializedName("right_img")
    public ImageModel LJ;

    @SerializedName("exhibition_entrance_url")
    public String LJFF;

    @SerializedName("anchor_id")
    public long LJI;

    @SerializedName("notice")
    public C2434309Za LJII;

    @SerializedName("star_info")
    public C0A4Z LJIIIIZZ;
}
