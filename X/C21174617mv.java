package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21174617mv implements C07VH, InterfaceC21182517oC {
    public final Set<C21176017n9> a = new LinkedHashSet();
    public final Set<C21174517mu> b = new HashSet();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator it = CollectionsKt___CollectionsKt.toMutableList((Collection) this.b).iterator();
        while (it.hasNext()) {
            ((C21174517mu) it.next()).LIZJ(null);
        }
        ((HashSet) this.b).clear();
        this.a.clear();
    }

    @Override // X.InterfaceC21182517oC
    public final void LJII(InterfaceC21186917ou processor, BusinessType businessType) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerOrderProcessor: processor = ");
        sb.append(processor);
        sb.append(", businessType = ");
        sb.append(businessType);
        C21223317um.LIZ("Recharge/OrderService", StringBuilderCache.release(sb));
        this.a.add(new C21176017n9(processor, businessType));
    }

    @Override // X.InterfaceC21182517oC
    public final C21174517mu LJIJ(AbstractC21156117jw deal, C21167817lp options, BusinessType businessType) {
        InterfaceC21186917ou interfaceC21186917ou;
        Intrinsics.checkNotNullParameter(deal, "deal");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        C21174517mu c21174517mu = new C21174517mu(deal, options, businessType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buy: order = ");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c21174517mu);
        sb3.append('(');
        sb2.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("state=");
        sb4.append(c21174517mu.LJ.LIZIZ);
        sb2.append(StringBuilderCache.release(sb4));
        if (c21174517mu.LJI.LIZIZ != C21191217pb.LIZ) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", progress=");
            sb5.append(c21174517mu.LJI.LIZIZ);
            sb2.append(StringBuilderCache.release(sb5));
        }
        if (c21174517mu.LJFF != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(", result = ");
            sb6.append(c21174517mu.LJFF);
            sb2.append(StringBuilderCache.release(sb6));
        }
        if (c21174517mu.LIZLLL != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(", owner = ");
            C21174417mt c21174417mt = c21174517mu.LIZLLL;
            if (c21174417mt != null) {
                interfaceC21186917ou = c21174417mt.LIZIZ;
            } else {
                interfaceC21186917ou = null;
            }
            sb7.append(interfaceC21186917ou);
            sb2.append(StringBuilderCache.release(sb7));
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(", deal=");
        sb8.append(c21174517mu.LIZ);
        sb2.append(StringBuilderCache.release(sb8));
        sb2.append(")");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        C21223317um.LIZLLL("Recharge/OrderService", StringBuilderCache.release(sb));
        ((HashSet) this.b).add(c21174517mu);
        Observable observableLIZ = C21180417nr.LIZ(c21174517mu.LJ, false);
        final AObjectS134S0000000_43 aObjectS134S0000000_43 = new AObjectS134S0000000_43(85);
        observableLIZ.filter(new Predicate() { // from class: X.17on
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object p0) {
                Function1 function1 = aObjectS134S0000000_43;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Boolean) function1.invoke(p0)).booleanValue();
            }
        }).take(1L).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, c21174517mu, 25), 340));
        Set<C21176017n9> set = this.a;
        ArrayList arrayList = new ArrayList();
        for (C21176017n9 c21176017n9 : set) {
            if (c21176017n9.LIZIZ == businessType) {
                arrayList.add(c21176017n9);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C21176017n9) it.next()).LIZ.LIZ(c21174517mu);
        }
        c21174517mu.LIZLLL();
        return c21174517mu;
    }
}
