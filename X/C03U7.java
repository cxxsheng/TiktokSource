package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03U7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03U7 {
    public final Map<String, Object> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShortTermJSBDynamicFactorUpdateEvent:%s", this.LIZ);
    }

    public C03U7(Map<String, ? extends Object> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.LIZ = features;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03U7)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C03U7) obj).LIZ}, new Object[]{this.LIZ});
    }
}
