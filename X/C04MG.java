package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.04MG, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04MG {

    @SerializedName("enable_minimize")
    public boolean LIZ;

    @SerializedName("min_watch_duration")
    public int LIZIZ;

    @SerializedName("enable_red_point")
    public boolean LIZJ;

    @SerializedName("red_point_show_duration")
    public int LIZLLL;

    public C04MG() {
        this(false, 5, true, 300);
    }

    public C04MG(boolean z, int i, boolean z2, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
    }
}
