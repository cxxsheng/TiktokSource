package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.15WX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15WX {

    @SerializedName("main_title")
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    @SerializedName("agree_desc")
    public final String LIZJ;

    @SerializedName("confirm")
    public final String LIZLLL;

    @SerializedName("later")
    public final String LJ;

    @SerializedName("laws")
    public final List<C15WY> LJFF;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final List<C15WY> LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C15WX() {
        this(null, null, null, null, null, null);
    }

    public C15WX(String str, String str2, String str3, String str4, String str5, List<C15WY> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = list;
    }
}
