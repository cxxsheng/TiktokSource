package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0s9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1620080s9T implements InterfaceC1620450sA4 {

    @SerializedName("default_value")
    public int LIZIZ;

    @SerializedName("single_use")
    public boolean LJ;

    @SerializedName("name")
    public String LIZ = "";

    @SerializedName("relative_factors")
    public List<String> LIZJ = new ArrayList();

    @SerializedName("relative_scenes")
    public List<String> LIZLLL = new ArrayList();

    @Override // X.InterfaceC1620450sA4
    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1620450sA4
    public final String LIZLLL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1620450sA4
    public final List<String> LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final List<String> LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1620450sA4
    public final boolean LIZIZ() {
        return !this.LJ;
    }

    @Override // X.InterfaceC1620450sA4
    public final Object LIZJ() {
        return Integer.valueOf(this.LIZIZ);
    }
}
