package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0XnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863480XnL {

    @SerializedName("pre_text")
    public String LIZ;

    @SerializedName("pre_icon")
    public String LIZIZ;

    @SerializedName("has_dividing_line")
    public boolean LIZJ;

    @SerializedName("has_arrow")
    public boolean LIZLLL;

    @SerializedName("text")
    public String LJ;

    @SerializedName("text_color")
    public String LJFF;

    @SerializedName("text_font")
    public String LJI;

    @SerializedName("jump_schema")
    public String LJII;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public C863480XnL() {
        this(null, null, false, false, null, null, null, null, true);
    }

    public C863480XnL(String str, String str2, boolean z, boolean z2, String str3, String str4, String str5, String str6, boolean z3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
