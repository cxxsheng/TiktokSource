package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0anS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952950anS {

    @SerializedName("cover")
    public ImageModel LIZJ;

    @SerializedName("price")
    public int LIZLLL;

    @SerializedName("sales")
    public int LJFF;

    @SerializedName("product_id")
    public String LIZ = "";

    @SerializedName("promotion_id")
    public String LIZIZ = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LJ = "";

    @SerializedName("detail_url")
    public String LJI = "";

    @SerializedName("mark")
    public String LJII = "";

    public final ImageModel LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJ;
    }
}
