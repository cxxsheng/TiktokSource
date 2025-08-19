package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0y5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848160y5L {

    @SerializedName("display")
    public final String LIZ;

    @SerializedName("emoji")
    public final String LIZIZ;

    @SerializedName("type")
    public final int LIZJ;

    @SerializedName("imageResId")
    public final int LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("click_count")
    public long LJFF;

    @SerializedName("click_time")
    public long LJI;

    @SerializedName("douyin_emotion")
    public boolean LJII;

    public final String LIZ() {
        return this.LJ;
    }

    public C1848160y5L() {
        this("", "", 0, 0, "");
    }

    public C1848160y5L(String str) {
        this(str, "", 0, 0, "");
    }

    public C1848160y5L(String str, String str2) {
        this(str, str2, 0, 0, "");
    }

    public C1848160y5L(String str, String str2, int i) {
        this(str, str2, i, 0, "");
    }

    public C1848160y5L(String str, String str2, int i, int i2) {
        this(str, str2, i, i2, "");
    }

    public C1848160y5L(String str, String str2, int i, int i2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str3;
    }
}
