package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPU, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPU {
    public final C0ZPV LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0ZPU) && Intrinsics.areEqual(this.LIZ, ((C0ZPU) obj).LIZ);
    }

    public final int hashCode() {
        C0ZPV c0zpv = this.LIZ;
        if (c0zpv == null) {
            return 0;
        }
        return c0zpv.hashCode();
    }

    public static int LIZ() {
        if (OrientationUtils.LJIIL()) {
            return 0;
        }
        return UtilityKotlinExtentionsKt.LJIIJ(16);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pkProgressBarOption = ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C0ZPU(C0ZPV c0zpv) {
        this.LIZ = c0zpv;
    }
}
