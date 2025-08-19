package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.17r3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21200217r3 {

    @SerializedName("is_new")
    public final boolean LIZ = true;

    @SerializedName("point")
    public final String LIZIZ = "音浪";

    @SerializedName("coin")
    public final String LIZJ = "钻";

    @SerializedName("coin_desc")
    public final String LIZLLL = "钻石";

    @SerializedName("coin_full_desc")
    public final String LJ = "抖音钻石";

    @SerializedName("ic_coin")
    public final String LJFF = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_coin_diamond.png";

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZ;
    }

    public final IImageModel LIZLLL() {
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        ArrayList arrayList = new ArrayList();
        String str = this.LJFF;
        if (str == null) {
            str = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_coin_diamond.png";
        }
        arrayList.add(str);
        iImageModel.setUrls(arrayList);
        return iImageModel;
    }
}
