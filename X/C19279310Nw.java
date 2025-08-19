package X;

import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19279310Nw implements C039G {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final IProfileSubTabVisibleListener.VisibleChangeType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19279310Nw) {
            return CheckNpe.checkEqual(((C19279310Nw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OnCollectSubTabVisibleChangeModel:%s,%s,%s", LIZ());
    }

    public C19279310Nw(boolean z, boolean z2, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = changeType;
    }
}
