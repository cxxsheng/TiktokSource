package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916980ZrR {
    public final AbstractC917010ZrU LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ;
    public final Function0<Unit> LIZLLL;

    public /* synthetic */ C916980ZrR() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C916980ZrR)) {
            return false;
        }
        C916980ZrR c916980ZrR = (C916980ZrR) obj;
        return Intrinsics.areEqual(this.LIZ, c916980ZrR.LIZ) && this.LIZIZ == c916980ZrR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c916980ZrR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c916980ZrR.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZLLL;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewMannorWidgetVisibility(slot=");
        sb.append(this.LIZ);
        sb.append(", visible=");
        sb.append(this.LIZIZ);
        sb.append(", showOrHideList=");
        sb.append(this.LIZJ);
        sb.append(", visibleChanged=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C916980ZrR(AbstractC917010ZrU slot, boolean z, List<String> list, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LIZ = slot;
        this.LIZIZ = z;
        this.LIZJ = list;
        this.LIZLLL = function0;
    }
}
