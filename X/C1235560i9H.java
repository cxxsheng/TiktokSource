package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0i9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1235560i9H {

    @SerializedName("traffic_type")
    public final String LIZ;

    @SerializedName("happens_time")
    public final long LIZIZ;

    @SerializedName("cost_time")
    public final long LIZJ;

    @SerializedName("hit_features")
    public String LIZLLL;

    @SerializedName("hit_scene")
    public String LJ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final void LIZIZ(String str) {
        this.LIZLLL = str;
    }

    public C1235560i9H(String str, long j, long j2, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
