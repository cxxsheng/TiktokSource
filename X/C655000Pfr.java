package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS477S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655000Pfr {
    public final InterfaceC271390Ada LIZ;
    public final Function3<String, TabLayout, Context, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<List<InterfaceC654820PfZ>, Unit> LIZLLL;

    public C655000Pfr() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C655000Pfr)) {
            return false;
        }
        C655000Pfr c655000Pfr = (C655000Pfr) obj;
        return Intrinsics.areEqual(this.LIZ, c655000Pfr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c655000Pfr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c655000Pfr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c655000Pfr.LIZLLL);
    }

    public final int hashCode() {
        InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
        return ((((((interfaceC271390Ada == null ? 0 : interfaceC271390Ada.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSongRequiredConfig(commonOrderSongViewModel=");
        sb.append(this.LIZ);
        sb.append(", fillCustomTabAction=");
        sb.append(this.LIZIZ);
        sb.append(", fillFirstLevelTabArrayListAction=");
        sb.append(this.LIZJ);
        sb.append(", bindFirstLevelTabFragmentAction=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C655000Pfr(int i) {
        this(null, AFLambdaS477S0000000_15.get$arr$(2), AFLambdaS312S0000000_15.get$arr$(51), AFLambdaS369S0000000_15.get$arr$(36));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C655000Pfr(InterfaceC271390Ada interfaceC271390Ada, Function3<? super String, ? super TabLayout, ? super Context, Unit> fillCustomTabAction, Function0<Unit> fillFirstLevelTabArrayListAction, Function1<? super List<InterfaceC654820PfZ>, Unit> bindFirstLevelTabFragmentAction) {
        Intrinsics.checkNotNullParameter(fillCustomTabAction, "fillCustomTabAction");
        Intrinsics.checkNotNullParameter(fillFirstLevelTabArrayListAction, "fillFirstLevelTabArrayListAction");
        Intrinsics.checkNotNullParameter(bindFirstLevelTabFragmentAction, "bindFirstLevelTabFragmentAction");
        this.LIZ = interfaceC271390Ada;
        this.LIZIZ = fillCustomTabAction;
        this.LIZJ = fillFirstLevelTabArrayListAction;
        this.LIZLLL = bindFirstLevelTabFragmentAction;
    }
}
