package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQE {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("light_bg_color")
    public final String LIZIZ;

    @SerializedName("dark_bg_color")
    public final String LIZJ;

    @SerializedName("mango_light_bg_color")
    public final String LIZLLL;

    @SerializedName("mango_dark_bg_color")
    public final String LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQE) {
            return CheckNpe.checkEqual(((C0UQE) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMIncentiveMessageTabIconSettings$IconConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public C0UQE() {
        this(true, "#FFF3F3F4", "#FF373738", "#ffeeef", "#3c2727");
    }

    public C0UQE(boolean z, String lightBGColor, String darkBGColor, String mangoLightBgColor, String mangoDarkBgColor) {
        Intrinsics.checkNotNullParameter(lightBGColor, "lightBGColor");
        Intrinsics.checkNotNullParameter(darkBGColor, "darkBGColor");
        Intrinsics.checkNotNullParameter(mangoLightBgColor, "mangoLightBgColor");
        Intrinsics.checkNotNullParameter(mangoDarkBgColor, "mangoDarkBgColor");
        this.LIZ = z;
        this.LIZIZ = lightBGColor;
        this.LIZJ = darkBGColor;
        this.LIZLLL = mangoLightBgColor;
        this.LJ = mangoDarkBgColor;
    }
}
