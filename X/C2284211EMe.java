package X;

import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1EMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284211EMe {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("default")
    public int LIZJ;

    @SerializedName("url")
    public String LIZLLL;

    @SerializedName("inter_url")
    public String LJ;

    @SerializedName("style")
    public int LJFF;

    @SerializedName("type")
    public int LJI;

    @SerializedName("umeng_event")
    public String LJII;

    @SerializedName("umeng_source")
    public int LJIIIIZZ;

    @SerializedName("event")
    public String LJIIIZ;

    @SerializedName("source")
    public int LJIIJ;

    @SerializedName("enable_dislike")
    public int LJIIJJI;

    @SerializedName("enable_draw_stream")
    public int LJIIL;

    @SerializedName("req_from")
    public String LJIILIIL;

    @SerializedName("inner_req_from")
    public String LJIILJJIL;

    @SerializedName("enter_source")
    public List<String> LJIILL;

    @SerializedName("shield_enter_source")
    public List<String> LJIILLIIL;

    @SerializedName("custom_layout")
    public boolean LJIIZILJ;
    public boolean LJIJ;

    public final List<String> LIZIZ() {
        return this.LJIILLIIL;
    }

    public final int LIZJ() {
        return this.LJIIJJI;
    }

    public final List<String> LIZLLL() {
        return this.LJIILL;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJIILJJIL;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIIIZ() {
        return this.LJIIIZ;
    }

    public final String LJIIJ() {
        return this.LJIILIIL;
    }

    public final int LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final int LJIILIIL() {
        return this.LJI;
    }

    public final String LJIILJJIL() {
        return this.LIZLLL;
    }

    public final boolean LJIILL() {
        return this.LJIIZILJ;
    }

    public final boolean LIZ() {
        if (this.LJIIL == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIJ() {
        if (this.LJI == 1) {
            return true;
        }
        return false;
    }

    public final String LJ() {
        if (TextUtils.isEmpty(this.LJII)) {
            return this.LJIIIZ;
        }
        return this.LJII;
    }

    public final int LJIIL() {
        int i = this.LJFF;
        if (i < 1 || i > 4) {
            this.LJFF = 2;
        }
        return this.LJFF;
    }

    public final boolean LJIILLIIL() {
        if (this.LJI == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJIIZILJ() {
        return !StringUtils.isEmpty(this.LIZIZ);
    }

    public final void LJIJI(boolean z) {
        this.LJIIZILJ = z;
    }

    public final void LJIJJ(List<String> list) {
        this.LJIILLIIL = list;
    }

    public final void LJIJJLI(int i) {
        this.LJIIJJI = i;
    }

    public final void LJIL(List<String> list) {
        this.LJIILL = list;
    }

    public final void LJJ(String str) {
        this.LJII = str;
    }

    public final void LJJI(long j) {
        this.LIZ = j;
    }

    public final void LJJIFFI(String str) {
        this.LJ = str;
    }

    public final void LJJII(String str) {
        this.LIZIZ = str;
    }

    public final void LJJIII(String str) {
        this.LJIIIZ = str;
    }

    public final void LJJIIJ(int i) {
        this.LIZJ = i;
    }

    public final void LJJIIJZLJL(int i) {
        this.LJIIIIZZ = i;
    }

    public final void LJJIIZ(int i) {
        this.LJFF = i;
    }

    public final void LJJIIZI(int i) {
        this.LJI = i;
    }

    public final void LJJIJ(String str) {
        this.LIZLLL = str;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }
}
