package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15CC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15CC {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Function2<Object, C2CardContext, Unit> LIZLLL;
    public final Function2<Object, C2CardContext, Unit> LJ;

    public C15CC() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15CC)) {
            return false;
        }
        C15CC c15cc = (C15CC) obj;
        return this.LIZ == c15cc.LIZ && this.LIZIZ == c15cc.LIZIZ && this.LIZJ == c15cc.LIZJ && Intrinsics.areEqual(this.LIZLLL, c15cc.LIZLLL) && Intrinsics.areEqual(this.LJ, c15cc.LJ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Function2<Object, C2CardContext, Unit> function2 = this.LIZLLL;
        int iHashCode = (i + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<Object, C2CardContext, Unit> function22 = this.LJ;
        return iHashCode + (function22 != null ? function22.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRouteConfig(defaultDataSource=");
        sb.append(this.LIZ);
        sb.append(", enterAnimation=");
        sb.append(this.LIZIZ);
        sb.append(", exitAnimation=");
        sb.append(this.LIZJ);
        sb.append(", feedParamsInjector=");
        sb.append(this.LIZLLL);
        sb.append(", feedRouterInjector=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C15CC(int i) {
        this(true, true, true, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C15CC(boolean z, boolean z2, boolean z3, Function2<Object, ? super C2CardContext, Unit> function2, Function2<Object, ? super C2CardContext, Unit> function22) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = function2;
        this.LJ = function22;
    }
}
