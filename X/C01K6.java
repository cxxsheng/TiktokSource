package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01K6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K6 {

    @SerializedName("show_feature_desc")
    public final String LIZ;

    @SerializedName("show_cancel_btn")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01K6) {
            return CheckNpe.checkEqual(((C01K6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComplianceSixElementsV2Config:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C01K6() {
        this(ProfileManager.VERSION, "0");
    }

    public C01K6(String showFeatureDesc, String showCancelBtn) {
        Intrinsics.checkNotNullParameter(showFeatureDesc, "showFeatureDesc");
        Intrinsics.checkNotNullParameter(showCancelBtn, "showCancelBtn");
        this.LIZ = showFeatureDesc;
        this.LIZIZ = showCancelBtn;
    }
}
