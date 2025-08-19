package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443910HMc {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("mobile")
    public final C443920HMd LIZIZ;

    @SerializedName("telecom")
    public final C443920HMd LIZJ;

    @SerializedName("unicom")
    public final C443920HMd LIZLLL;

    @SerializedName("enable_feature_V2")
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C443910HMc) {
            return CheckNpe.checkEqual(((C443910HMc) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UAIDConfigModel:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final C443920HMd LIZJ() {
        return this.LIZIZ;
    }

    public final C443920HMd LJ() {
        return this.LIZJ;
    }

    public final C443920HMd LJFF() {
        return this.LIZLLL;
    }

    public C443910HMc() {
        this(false, new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), new C443920HMd(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), false);
    }

    public C443910HMc(boolean z, C443920HMd mobile, C443920HMd telecom, C443920HMd unicom, boolean z2) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(telecom, "telecom");
        Intrinsics.checkNotNullParameter(unicom, "unicom");
        this.LIZ = z;
        this.LIZIZ = mobile;
        this.LIZJ = telecom;
        this.LIZLLL = unicom;
        this.LJ = z2;
    }
}
