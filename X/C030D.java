package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030D {

    @SerializedName("upload_name")
    public final String LIZ;

    @SerializedName("feature_name")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C030D) {
            return CheckNpe.checkEqual(((C030D) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveOuterFeatureData:%s,%s", LIZIZ());
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C030D() {
        this("", "");
    }

    public final String LIZ() {
        if (Intrinsics.areEqual(this.LIZIZ, "")) {
            return this.LIZ;
        }
        return this.LIZIZ;
    }

    public C030D(String uploadName, String featureName) {
        Intrinsics.checkNotNullParameter(uploadName, "uploadName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        this.LIZ = uploadName;
        this.LIZIZ = featureName;
    }
}
