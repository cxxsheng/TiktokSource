package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030E, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030E {

    @SerializedName("upload_name")
    public final String LIZ;

    @SerializedName("feature_name")
    public final String LIZIZ;

    @SerializedName("business_name")
    public final String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C030E) {
            return CheckNpe.checkEqual(((C030E) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PitayaFeatureData:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C030E() {
        this("", "", "douyin_clientai_cloud_feature");
    }

    public final String LIZIZ() {
        if (Intrinsics.areEqual(this.LIZIZ, "")) {
            return this.LIZ;
        }
        return this.LIZIZ;
    }

    public C030E(String uploadName, String featureName, String businessName) {
        Intrinsics.checkNotNullParameter(uploadName, "uploadName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.LIZ = uploadName;
        this.LIZIZ = featureName;
        this.LIZJ = businessName;
    }
}
