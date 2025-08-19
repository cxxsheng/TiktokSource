package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.15fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20619615fb {

    @SerializedName("shop_id")
    public final String LIZ;

    @SerializedName("sec_shop_id")
    public final String LIZIZ;

    @SerializedName("bind_author_id")
    public final String LIZJ;

    @SerializedName("sec_bind_author_id")
    public final String LIZLLL;

    @SerializedName("shop_name")
    public String LJ;

    @SerializedName("shop_link")
    public final String LJFF;

    @SerializedName("shop_logo")
    public ECUrlModel LJI;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final ECUrlModel LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final void LJ(ECUrlModel eCUrlModel) {
        this.LJI = eCUrlModel;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }
}
