package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0DI0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DI0 extends C0DIM {

    @SerializedName("author_id")
    public String LIZJ;

    @SerializedName("author_name")
    public final String LIZLLL;

    @SerializedName("author_avatar")
    public final ECUrlModel LJ;

    @SerializedName("window_interest")
    public final String LJFF;

    @SerializedName("follow_status")
    public final boolean LJI;

    @SerializedName("promotions")
    public final List<Promotion> LJII;

    public final ECUrlModel LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final List<Promotion> LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LJFF;
    }
}
