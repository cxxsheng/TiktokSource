package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0afG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947870afG {

    @SerializedName("product_id")
    public final Long LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("start_price")
    public final Long LIZJ;

    @SerializedName("image")
    public final IImageModel LIZLLL;

    @SerializedName("product_id_str")
    public final String LJ;

    public final IImageModel LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public C947870afG() {
        this(null, null, null, null, null);
    }

    public C947870afG(Long l, String str, Long l2, IImageModel iImageModel, String str2) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = l2;
        this.LIZLLL = iImageModel;
        this.LJ = str2;
    }
}
