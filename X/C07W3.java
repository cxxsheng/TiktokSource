package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07W3, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07W3 {

    @SerializedName("total_count")
    public final long LIZ;

    @SerializedName("receive_count")
    public final long LIZIZ;

    @SerializedName("share_ticket_url")
    public final String LIZJ;

    @SerializedName("investor_url")
    public final String LIZLLL;

    @SerializedName("guide_img")
    public final IImageModel LJ;

    public final IImageModel LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public C07W3() {
        this(0L, 0L, "", "", null);
    }

    public final boolean LIZ() {
        if (this.LIZ > this.LIZIZ) {
            return true;
        }
        return false;
    }

    public C07W3(long j, long j2, String str, String str2, IImageModel iImageModel) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = iImageModel;
    }
}
