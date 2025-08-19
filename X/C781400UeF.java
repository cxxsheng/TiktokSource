package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781400UeF {
    public final String LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final Function0<Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781400UeF)) {
            return false;
        }
        C781400UeF c781400UeF = (C781400UeF) obj;
        return Intrinsics.areEqual(this.LIZ, c781400UeF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781400UeF.LIZIZ) && this.LIZJ == c781400UeF.LIZJ && Intrinsics.areEqual(this.LIZLLL, c781400UeF.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (view == null ? 0 : view.hashCode())) * 31) + this.LIZJ) * 31;
        Function0<Unit> function0 = this.LIZLLL;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownGradeViewWithExtra(name=");
        sb.append(this.LIZ);
        sb.append(", view=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", downGradeMethod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781400UeF(int i, View view, String name, Function0 function0) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = view;
        this.LIZJ = i;
        this.LIZLLL = function0;
    }
}
