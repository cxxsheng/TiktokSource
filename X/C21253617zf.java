package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21253617zf {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("account")
    public String LIZIZ;

    @SerializedName("alpha")
    public int LIZJ;

    @SerializedName("w")
    public double LIZLLL;

    @SerializedName("h")
    public double LJ;

    @SerializedName("x")
    public double LJFF;

    @SerializedName("y")
    public double LJI;

    @SerializedName("zorder")
    public int LJII;

    @SerializedName("stat")
    public int LJIIIIZZ;

    @SerializedName("uid")
    public long LJIIIZ;

    @SerializedName("uid_str")
    public String LJIIJ;

    @SerializedName("talk")
    public int LJIIJJI;

    @SerializedName("mute_audio")
    public int LJIIL;

    @SerializedName("p")
    public int LJIILIIL;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final double LIZIZ() {
        return this.LJ;
    }

    public final double LIZLLL() {
        return this.LJI;
    }

    public final String LIZJ() {
        if (!TextUtils.isEmpty(this.LJIIJ)) {
            String str = this.LJIIJ;
            if (!"null".equals(str) && !"nil".equals(str)) {
                return this.LJIIJ;
            }
        }
        return String.valueOf(this.LJIIIZ);
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(double d) {
        this.LJ = d;
    }

    public final void LJI(int i) {
        this.LJIIIIZZ = i;
    }

    public final void LJII(int i) {
        this.LIZ = i;
    }

    public final void LJIIIIZZ(long j) {
        this.LJIIIZ = j;
    }

    public final void LJIIIZ(double d) {
        this.LIZLLL = d;
    }

    public final void LJIIJ(double d) {
        this.LJFF = d;
    }

    public final void LJIIJJI(double d) {
        this.LJI = d;
    }
}
