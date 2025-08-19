package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0rmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605760rmN {

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("enableTap")
    public boolean LJ;

    @SerializedName("maskContainer")
    public C1605790rmQ LJI;

    @SerializedName("name")
    public String LIZ = "";

    @SerializedName("rgbFrame")
    public int[] LIZJ = new int[0];

    @SerializedName("alphaFrame")
    public int[] LIZLLL = new int[0];

    @SerializedName("originSize")
    public int[] LJFF = {0, 0};

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1605710rmI LIZIZ() {
        int[] iArr = this.LJFF;
        return new C1605710rmI(iArr[0], iArr[1]);
    }

    public final boolean LIZJ() {
        C1605790rmQ c1605790rmQ = this.LJI;
        if (c1605790rmQ == null || c1605790rmQ.LIZ() != 2) {
            return false;
        }
        return true;
    }
}
