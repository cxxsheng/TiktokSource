package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.14zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20486614zF {

    @SerializedName("position")
    public final String LIZ;

    @SerializedName("icon_url_complete")
    public final String LIZIZ;

    @SerializedName("icon_url_doing")
    public final String LIZJ;

    @SerializedName("text_color")
    public final String LIZLLL;

    @SerializedName("tab_bg")
    public final List<String> LJ;

    @SerializedName("state_contents")
    public final List<C523501uA> LJFF;

    @SerializedName("process_bar_enable")
    public final boolean LJI;

    @SerializedName("process_bar_color")
    public final String LJII;

    @SerializedName("process_bar_background_color")
    public final String LJIIIIZZ;

    @SerializedName("completion_toast")
    public final String LJIIIZ;

    @SerializedName("completion_fail_toast")
    public final String LJIIJ;

    @SerializedName("schema")
    public String LJIIJJI;

    @SerializedName("tips_conf")
    public final C0AQV LJIIL;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20486614zF) {
            return CheckNpe.checkEqual(((C20486614zF) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$PendantConf:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final String LIZ() {
        return this.LJIIJ;
    }

    public final String LIZIZ() {
        return this.LJIIIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        return this.LJI;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final List<C523501uA> LJIIJ() {
        return this.LJFF;
    }

    public final List<String> LJIIJJI() {
        return this.LJ;
    }

    public final String LJIIL() {
        return this.LIZLLL;
    }

    public final C0AQV LJIILIIL() {
        return this.LJIIL;
    }

    public final void LJIILJJIL(String str) {
        this.LJIIJJI = str;
    }

    public C20486614zF(String str, String str2, String str3, String str4, List<String> list, List<C523501uA> list2, boolean z, String str5, String str6, String str7, String str8, String str9, C0AQV c0aqv) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = list;
        this.LJFF = list2;
        this.LJI = z;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = c0aqv;
    }
}
