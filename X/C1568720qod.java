package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568720qod {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1568720qod) {
            return CheckNpe.checkEqual(((C1568720qod) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdFeedLiveComponentVM$TriggerPreviewInfoEvent:%s,%s", LIZ());
    }

    public C1568720qod(boolean z, String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = z;
        this.LIZIZ = componentId;
    }
}
