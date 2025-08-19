package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20288214Jx {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20288214Jx) {
            return CheckNpe.checkEqual(((C20288214Jx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentNotifyFeedTopAd:%s,%s", LIZ());
    }

    public C20288214Jx(String componentType, String componentId) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = componentType;
        this.LIZIZ = componentId;
    }
}
