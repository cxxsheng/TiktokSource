package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0ZUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904720ZUl {

    @SerializedName("preview_surface_render")
    public boolean LIZ;

    @SerializedName("surface_render_vs")
    public boolean LIZIZ = true;

    @SerializedName("surface_render_VR")
    public boolean LIZJ = true;

    @SerializedName("surface_render_common")
    public boolean LIZLLL = true;

    @SerializedName("surface_render_media")
    public boolean LJ = true;

    @SerializedName("surface_render_audio")
    public boolean LJFF = true;

    @SerializedName("surface_render_other")
    public boolean LJI = true;

    @SerializedName("surface_render_scene")
    public List<String> LJII = new ArrayList();

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final List<String> LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LIZ;
    }
}
