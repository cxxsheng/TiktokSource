package X;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1ICd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383521ICd {

    @Expose
    public final transient long LIZ;

    @SerializedName("initial_duration")
    public long LIZIZ;

    @SerializedName("load_duration")
    public long LIZJ;

    @SerializedName("page_replace_duration")
    public long LIZLLL;

    @SerializedName("total_duration")
    public long LJ;

    @Expose
    public transient long LJFF;

    @Expose
    public transient long LJI;

    public C2383521ICd() {
        this(System.currentTimeMillis());
    }

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJFF = jCurrentTimeMillis;
        this.LIZIZ = jCurrentTimeMillis - this.LIZ;
    }

    public final void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJI = jCurrentTimeMillis;
        this.LIZJ = jCurrentTimeMillis - this.LJFF;
    }

    public final void LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZLLL = jCurrentTimeMillis - this.LJI;
        this.LJ = jCurrentTimeMillis - this.LIZ;
    }

    public C2383521ICd(long j) {
        this.LIZ = j;
    }
}
