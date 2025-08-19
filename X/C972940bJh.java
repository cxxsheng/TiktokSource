package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972940bJh {
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C972940bJh) {
            return CheckNpe.checkEqual(((C972940bJh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MPFTabFragmentCleanComponent$TabStatueInfo:%s,%s,%s", LIZ());
    }

    public C972940bJh(String tabId, String parentTabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        this.LIZ = tabId;
        this.LIZIZ = parentTabId;
        this.LIZJ = Long.MAX_VALUE;
    }
}
