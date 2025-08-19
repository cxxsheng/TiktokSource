package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777200wEt {
    public final C1777350wF8 LIZ;
    public final AbstractC972770bJQ LIZIZ;
    public final C1777240wEx LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1777200wEt)) {
            return false;
        }
        C1777200wEt c1777200wEt = (C1777200wEt) obj;
        return Intrinsics.areEqual(this.LIZ, c1777200wEt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1777200wEt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1777200wEt.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C1777240wEx c1777240wEx = this.LIZJ;
        return iHashCode + (c1777240wEx == null ? 0 : c1777240wEx.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperationResult(project=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", response=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1777200wEt(C1777350wF8 project, AbstractC972770bJQ action, C1777240wEx c1777240wEx) {
        Intrinsics.checkNotNullParameter(project, "project");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = project;
        this.LIZIZ = action;
        this.LIZJ = c1777240wEx;
    }
}
