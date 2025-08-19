package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q6C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541170q6C {

    @SerializedName("webview_settings")
    public final C1541130q68 LIZ;

    @SerializedName("bullet_settings")
    public final C1541180q6D LIZIZ;

    @SerializedName("land_page_settings")
    public final C1544460qBV LIZJ;

    @SerializedName("bridge_settings")
    public final C2003807mL LIZLLL;

    @SerializedName("gecko_settings")
    public final C2077907yI LJ;

    @SerializedName("rifle_self_settings")
    public final C1541010q5w LJFF;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541170q6C) {
            return CheckNpe.checkEqual(((C1541170q6C) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RifleSettingsModel:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final C2003807mL LIZ() {
        return this.LIZLLL;
    }

    public final C1541180q6D LIZIZ() {
        return this.LIZIZ;
    }

    public final C2077907yI LIZJ() {
        return this.LJ;
    }

    public final C1544460qBV LIZLLL() {
        return this.LIZJ;
    }

    public final C1541010q5w LJFF() {
        return this.LJFF;
    }

    public final C1541130q68 LJI() {
        return this.LIZ;
    }

    public C1541170q6C() {
        this(new C1541130q68(false, null, false, 7, null), new C1541180q6D(new C1540860q5h(false, false, true, false, true, true, false, false, false, true, true, true, true, true, true, true), new C418501dE(null)), new C1544460qBV(null, null, true, true, true, true, null, null, null, 0, true, 0, 0, null, null), new C2003807mL(null), new C2077907yI(null), new C1541010q5w(false, true, true, false, false, false, 0, false, false, true));
    }

    public C1541170q6C(C1541130q68 c1541130q68, C1541180q6D c1541180q6D, C1544460qBV c1544460qBV, C2003807mL c2003807mL, C2077907yI c2077907yI, C1541010q5w c1541010q5w) {
        this.LIZ = c1541130q68;
        this.LIZIZ = c1541180q6D;
        this.LIZJ = c1544460qBV;
        this.LIZLLL = c2003807mL;
        this.LJ = c2077907yI;
        this.LJFF = c1541010q5w;
    }
}
