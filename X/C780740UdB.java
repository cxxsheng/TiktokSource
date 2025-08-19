package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0UdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780740UdB {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("boot_opt_num")
    public final int LIZIZ;

    @SerializedName("disable_bottom_bar")
    public final boolean LIZJ;

    @SerializedName("disable_bottom_button")
    public final boolean LIZLLL;

    @SerializedName("disable_music_title")
    public final boolean LJ;

    @SerializedName("feed_type_list")
    public final int[] LJFF;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final int[] LJFF() {
        return this.LJFF;
    }

    public C780740UdB() {
        this(false, 0, false, false, false, new int[]{0, 95, 96});
    }

    public C780740UdB(boolean z, int i, boolean z2, boolean z3, boolean z4, int[] iArr) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = iArr;
    }
}
