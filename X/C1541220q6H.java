package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q6H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541220q6H {

    @SerializedName("land_page_settings")
    public final C1544470qBW LIZ;

    @SerializedName("rifle_self_settings")
    public final C1541030q5y LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1541220q6H) {
            return CheckNpe.checkEqual(((C1541220q6H) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RifleAdSettingManager$SettingsModel:%s,%s", LIZJ());
    }

    public final C1544470qBW LIZ() {
        return this.LIZ;
    }

    public final C1541030q5y LIZIZ() {
        return this.LIZIZ;
    }

    public C1541220q6H() {
        this(new C1544470qBW(null, null, true, true, true, null, null, true, 0, 0, null, null, null, null), new C1541030q5y(false, true, true, false, false, true, true));
    }

    public C1541220q6H(C1544470qBW c1544470qBW, C1541030q5y c1541030q5y) {
        this.LIZ = c1544470qBW;
        this.LIZIZ = c1541030q5y;
    }
}
