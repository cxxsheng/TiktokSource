package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.14SR, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SR {

    @SerializedName("remove_view_opt")
    public boolean LIZ;

    @SerializedName("reset_edit_opt")
    public boolean LIZIZ = true;

    @SerializedName("pre_populate_scene")
    public String LIZJ = "";

    public final void LIZLLL() {
        this.LIZ = true;
    }

    public final void LJ() {
        this.LIZIZ = false;
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ() {
        this.LIZJ = "homepage_hot#homepage_follow#homepage_nearby#detail_page";
    }
}
