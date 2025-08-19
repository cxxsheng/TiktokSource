package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0svg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649970svg {

    @SerializedName("touch_down_enable")
    public final boolean LIZ;

    @SerializedName("click_icon_enable")
    public final boolean LIZIZ;

    @SerializedName("change_tab_enable")
    public final boolean LIZJ;

    @SerializedName("scroll_list_enable")
    public final boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        if (!this.LIZ && !this.LIZIZ && !this.LIZJ && !this.LIZLLL) {
            return false;
        }
        return true;
    }
}
