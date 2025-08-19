package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843080xx9 {

    @SerializedName("msglist_cell_height")
    public final int LIZ;

    @SerializedName("msglist_cell_headview_size")
    public final int LIZIZ;

    @SerializedName("msglist_cell_nickname_size")
    public final int LIZJ;

    @SerializedName("online_state_size")
    public final int LIZLLL;

    @SerializedName("msglist_cell_share_btn_weight")
    public final int LJ;

    @SerializedName("msglist_cell_share_btn_height")
    public final int LJFF;

    @SerializedName("msglist_cell_share_btn_text_size")
    public final int LJI;

    @SerializedName("msglist_fragment_height_rate")
    public final float LJII;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Float.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1843080xx9) {
            return CheckNpe.checkEqual(((C1843080xx9) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareMsgListSizeSettingConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final float LJI() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public C1843080xx9() {
        this(72, 56, 16, 22, 72, 28, 13, 0.8f);
    }

    public C1843080xx9(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = f;
    }
}
