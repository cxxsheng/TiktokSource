package X;

import Y.AObjectS126S0000000_34;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716330uei implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;
    public final Function1<C1716060ueH, C1716060ueH> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716330uei)) {
            return false;
        }
        C1716330uei c1716330uei = (C1716330uei) obj;
        return Intrinsics.areEqual(this.a, c1716330uei.a) && Intrinsics.areEqual(this.b, c1716330uei.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Function1<C1716060ueH, C1716060ueH> function1 = this.b;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewMsgTipsConfig(ripsContext=");
        sb.append(this.a);
        sb.append(", updateEventFilter=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    public C1716330uei(InterfaceC1728110uxi ripsContext, AObjectS126S0000000_34 aObjectS126S0000000_34) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.a = ripsContext;
        this.b = aObjectS126S0000000_34;
    }
}
