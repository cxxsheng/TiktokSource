package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1356390lIA {
    public final Map<String, Boolean> LIZ;

    public C1356390lIA() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKExclusionBeautyData:%s", this.LIZ);
    }

    public /* synthetic */ C1356390lIA(int i) {
        this((Map<String, Boolean>) MapsKt__MapsKt.emptyMap());
    }

    public C1356390lIA(Map<String, Boolean> exclusionMap) {
        Intrinsics.checkNotNullParameter(exclusionMap, "exclusionMap");
        this.LIZ = exclusionMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1356390lIA)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1356390lIA) obj).LIZ}, new Object[]{this.LIZ});
    }
}
