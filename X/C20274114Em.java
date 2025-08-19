package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20274114Em {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20274114Em) {
            return CheckNpe.checkEqual(((C20274114Em) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabGuideLabelBaseInfo:%s,%s,%s", LIZ());
    }

    public C20274114Em(String componentId, String targetTabId, String clientExtra) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(targetTabId, "targetTabId");
        Intrinsics.checkNotNullParameter(clientExtra, "clientExtra");
        this.LIZ = componentId;
        this.LIZIZ = targetTabId;
        this.LIZJ = clientExtra;
    }
}
