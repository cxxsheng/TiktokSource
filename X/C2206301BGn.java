package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206301BGn {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("enable_bottom_tab_reverse")
    public final int LIZIZ;

    @SerializedName("return_button_change_time")
    public final int LIZJ;

    @SerializedName("return_button_change_times_limit")
    public final int LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("title_icon_url_dark")
    public final String LJFF;

    @SerializedName("title_icon_url_light")
    public final String LJI;

    @SerializedName("enable_search_bar")
    public final int LJII;

    @SerializedName("search_guess_auto_update_interval")
    public final int LJIIIIZZ;

    @SerializedName("enable_search_bar_fold")
    public final int LJIIIZ;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI, Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2206301BGn) {
            return CheckNpe.checkEqual(((C2206301BGn) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2TopHeaderConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIJ() {
        return this.LJ;
    }

    public C2206301BGn() {
        this(0, 0, 3, 5, "发现", "", "", 1, -1, 0);
    }

    public C2206301BGn(int i, int i2, int i3, int i4, String title, String iconUrlDark, String iconUrlLight, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconUrlDark, "iconUrlDark");
        Intrinsics.checkNotNullParameter(iconUrlLight, "iconUrlLight");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = title;
        this.LJFF = iconUrlDark;
        this.LJI = iconUrlLight;
        this.LJII = i5;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = i7;
    }
}
