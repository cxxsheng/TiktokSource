package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0qjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565410qjI {
    public static final C1565410qjI LJI = new C1565410qjI(false, 1, false, true, 600, false);

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cache_size")
    public final int LIZIZ;

    @SerializedName("cache_latest")
    public final boolean LIZJ;

    @SerializedName("cache_auto_expire")
    public final boolean LIZLLL;

    @SerializedName("cache_expire_time")
    public final int LJ;

    @SerializedName("mem_optimize")
    public final boolean LJFF;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public C1565410qjI() {
        this(false, 1, false, true, 600, false);
    }

    static {
        new C1565410qjI(true, 1, false, true, 600, false);
    }

    public C1565410qjI(boolean z, int i, boolean z2, boolean z3, int i2, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = i2;
        this.LJFF = z4;
    }
}
