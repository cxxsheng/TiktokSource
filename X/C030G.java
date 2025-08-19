package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030G, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030G {

    @SerializedName("upload_name")
    public final String LIZ;

    @SerializedName("feature_name")
    public final String LIZIZ;

    @SerializedName("from_cache")
    public final boolean LIZJ;

    @SerializedName("feature_type")
    public final int LIZLLL;

    @SerializedName("producer")
    public final String LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C030G) {
            return CheckNpe.checkEqual(((C030G) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwarenessFeatureData:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C030G() {
        this("", "", false, 0, "static");
    }

    public final String LIZ() {
        if (Intrinsics.areEqual(this.LIZIZ, "")) {
            return this.LIZ;
        }
        return this.LIZIZ;
    }

    public C030G(String uploadName, String featureName, boolean z, int i, String producerName) {
        Intrinsics.checkNotNullParameter(uploadName, "uploadName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        this.LIZ = uploadName;
        this.LIZIZ = featureName;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = producerName;
    }
}
