package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750250vXQ implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;
    public final Function1<Integer, Unit> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1750250vXQ)) {
            return false;
        }
        C1750250vXQ c1750250vXQ = (C1750250vXQ) obj;
        return Intrinsics.areEqual(this.a, c1750250vXQ.a) && Intrinsics.areEqual(this.b, c1750250vXQ.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Function1<Integer, Unit> function1 = this.b;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatStickTopBarConfig(ripsContext=");
        sb.append(this.a);
        sb.append(", onDrawStateUpdate=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1750250vXQ(InterfaceC1728110uxi ripsContext, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.a = ripsContext;
        this.b = function1;
    }
}
