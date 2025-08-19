package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249890iWO {

    @SerializedName("enable_lynx_bridge_intercept")
    public final boolean LIZ;

    @SerializedName("enable_webview_bridge_intercept")
    public final boolean LIZIZ;

    @SerializedName("enable_lynx_bridge_report")
    public final boolean LIZJ;

    @SerializedName("enable_webview_bridge_report")
    public final boolean LIZLLL;

    @SerializedName("enable_helium_bridge_intercept")
    public final boolean LJ;

    @SerializedName("enable_timor_bridge_intercept")
    public final boolean LJFF;

    @SerializedName("enable_rule_engine")
    public final boolean LJI;

    public final Object[] LJII() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249890iWO) {
            return CheckNpe.checkEqual(((C1249890iWO) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrivacyBridgeConfig:%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public C1249890iWO() {
        this(false, false, false, false, true, true, false);
    }

    public C1249890iWO(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
    }
}
