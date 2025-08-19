package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968730bCu {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968730bCu) {
            return CheckNpe.checkEqual(((C968730bCu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LatestComponentInfo:%s,%s,%s", LIZ());
    }

    public C968730bCu(String tabId, String componentId, long j) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = tabId;
        this.LIZIZ = componentId;
        this.LIZJ = j;
    }
}
