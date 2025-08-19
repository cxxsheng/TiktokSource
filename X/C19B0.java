package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.19B0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19B0 implements InterfaceC938890aQm {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("component_show_second")
    public final int LIZIZ;

    @SerializedName("business_name")
    public final String LIZJ;

    @SerializedName("enable_by_ea")
    public final Boolean LIZLLL;

    @SerializedName("enable_ea_list")
    public final List<String> LJ;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        return this.LIZ;
    }

    public C19B0() {
        this(false, -1, "quick_slide_predict_for_ad", Boolean.TRUE, null);
    }

    public C19B0(boolean z, int i, String str, Boolean bool, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = list;
    }
}
