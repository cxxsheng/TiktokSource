package X;

import com.bytedance.android.shopping.infeed.data.idl.ImageURL;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.15fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20618815fT {

    @SerializedName("cover")
    public ImageURL LIZ;

    @SerializedName("images")
    public List<InFeedUrlModel> LIZIZ;

    @SerializedName("cover_white_bg")
    public final ImageURL LIZJ;

    @SerializedName("cover_long")
    public final ImageURL LIZLLL;

    @SerializedName("cover_promotion")
    public final ImageURL LJ;

    @SerializedName("cover_recommend")
    public final ImageURL LJFF;

    @SerializedName("replay_info")
    public final C15ZN LJI;

    @SerializedName("product_videos")
    public List<C15ZL> LJII;

    public final ImageURL LIZ() {
        return this.LIZ;
    }

    public final List<InFeedUrlModel> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C15ZL> LIZJ() {
        return this.LJII;
    }

    public final C15ZN LIZLLL() {
        return this.LJI;
    }

    public C20618815fT() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void LJ(List<InFeedUrlModel> list) {
        this.LIZIZ = list;
    }

    public final void LJFF(List<C15ZL> list) {
        this.LJII = list;
    }

    public C20618815fT(ImageURL imageURL, List<InFeedUrlModel> list, ImageURL imageURL2, ImageURL imageURL3, ImageURL imageURL4, ImageURL imageURL5, C15ZN c15zn, List<C15ZL> list2) {
        this.LIZ = imageURL;
        this.LIZIZ = list;
        this.LIZJ = imageURL2;
        this.LIZLLL = imageURL3;
        this.LJ = imageURL4;
        this.LJFF = imageURL5;
        this.LJI = c15zn;
        this.LJII = list2;
    }
}
