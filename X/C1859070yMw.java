package X;

import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;

/* renamed from: X.0yMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859070yMw {

    @SerializedName("avatar")
    public AppImageUri LIZ;
    public transient IMUser LIZIZ;

    @SerializedName("name")
    public String LIZJ;

    @SerializedName("label_name")
    public String LIZLLL;

    @SerializedName("enterprise_verify")
    public String LJ;

    @SerializedName("role_tag")
    public String LJFF;

    @SerializedName("role_tag_style")
    public Integer LJI;

    @SerializedName("session_tag")
    public String LJII;

    @SerializedName("hint")
    public String LJIIIIZZ;

    @SerializedName("last_hint_type")
    public Integer LJIIIZ;

    @SerializedName("time")
    public long LJIIJ;

    @SerializedName("unread_ui")
    public C1859180yN7 LJIIJJI = new C1859180yN7();
    public transient List<Integer> LJIIL;

    public final AppImageUri LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJII;
    }

    public final int LJFF() {
        Integer num = this.LJI;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void LJIIIIZZ(AppImageUri appImageUri) {
        this.LIZ = appImageUri;
    }

    public final void LJIIIZ(String str) {
        this.LJ = str;
    }

    public final void LJIIJ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIJJI(Integer num) {
        this.LJIIIZ = num;
    }

    public final void LJIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILIIL(String str) {
        this.LIZJ = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJFF = str;
    }

    public final void LJIILL(Integer num) {
        this.LJI = num;
    }

    public final void LJIILLIIL(String str) {
        this.LJII = str;
    }

    public final void LJIIZILJ(long j) {
        this.LJIIJ = j;
    }

    public final void LIZ(int i, int i2, int i3, int i4) {
        C1859180yN7 c1859180yN7 = this.LJIIJJI;
        if (c1859180yN7 == null) {
            PlatformAbility.LIZIZ.getLocalTest().LJ();
            c1859180yN7 = new C1859180yN7();
            this.LJIIJJI = c1859180yN7;
        }
        c1859180yN7.LIZJ(i);
        c1859180yN7.LIZIZ(i2);
        c1859180yN7.LIZLLL(i3);
        c1859180yN7.LIZ(i4);
    }
}
