package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.133k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199905133k {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C199905133k) {
            return CheckNpe.checkEqual(((C199905133k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartAudioVolumeAdjusterServiceImpl$FeatureParams:%s,%s,%s,%s", LIZ());
    }

    public C199905133k(String featureName, String group, String valueType, String strategyName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(strategyName, "strategyName");
        this.LIZ = featureName;
        this.LIZIZ = group;
        this.LIZJ = valueType;
        this.LIZLLL = strategyName;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C199905133k(String str, String str2, String str3, int i) {
        String str4;
        str3 = (i & 4) != 0 ? "" : str3;
        if ((i & 8) != 0) {
            str4 = "default";
        } else {
            str4 = null;
        }
        this(str, str2, str3, str4);
    }
}
