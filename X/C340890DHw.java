package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0DHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340890DHw extends C0DIM {

    @SerializedName("id")
    public final Integer LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("logo")
    public final ECUrlModel LJ;

    @SerializedName(Constants.PHONE_BRAND)
    public final ECUrlModel LJFF;

    @SerializedName("is_live")
    public final Boolean LJI;

    @SerializedName("live_icon")
    public final ECUrlModel LJII;

    @SerializedName("rec_tag")
    public final List<String> LJIIIIZZ;

    @SerializedName("link")
    public final String LJIIIZ;

    public final ECUrlModel LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final ECUrlModel LJ() {
        return this.LJII;
    }

    public final ECUrlModel LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final List<String> LJII() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJI;
    }
}
