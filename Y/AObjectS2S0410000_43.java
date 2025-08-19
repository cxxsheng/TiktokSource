package Y;

import X.C171K;
import X.C171R;
import X.C17NQ;
import X.InterfaceC1641620siD;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS2S0410000_43 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS2S0410000_43 aObjectS2S0410000_43, Object obj) {
        MultiDynamicManager multiDynamicManager = (MultiDynamicManager) aObjectS2S0410000_43.l0;
        C171K c171k = (C171K) aObjectS2S0410000_43.l1;
        Function2 function2 = (Function2) aObjectS2S0410000_43.l2;
        C171R c171r = (C171R) aObjectS2S0410000_43.l3;
        boolean z = aObjectS2S0410000_43.z4;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJ(new AObjectS2S0410000_43(c171k, c171r, multiDynamicManager, function2, z, 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS2S0410000_43 aObjectS2S0410000_43, Object obj) {
        final MultiDynamicManager multiDynamicManager = (MultiDynamicManager) aObjectS2S0410000_43.l0;
        final C171K c171k = (C171K) aObjectS2S0410000_43.l1;
        final Function2 function2 = (Function2) aObjectS2S0410000_43.l2;
        final C171R c171r = (C171R) aObjectS2S0410000_43.l3;
        final boolean z = aObjectS2S0410000_43.z4;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS76S0400000_43(multiDynamicManager, c171k, function2, c171r, 5));
        componentLifecycle.LIZJ(new Function3() { // from class: X.171I
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                C171M c171m;
                C20924616nh c20924616nhEd;
                MultiDynamicManager multiDynamicManager2 = multiDynamicManager;
                boolean z2 = z;
                C171K c171k2 = c171k;
                Function2 function22 = function2;
                C171R c171r2 = c171r;
                String str = (String) obj3;
                String str2 = (String) obj4;
                AnonymousClass1700 anonymousClass1700 = AnonymousClass1700.LIZ;
                anonymousClass1700.getClass();
                if (((Boolean) AnonymousClass1700.LJJIIJZLJL.getValue(anonymousClass1700, AnonymousClass1700.LIZIZ[27])).booleanValue()) {
                    C17MI c17mi = null;
                    if (z2 && (c171m = multiDynamicManager2.d) != null && (c20924616nhEd = c171m.ed()) != null) {
                        String str3 = "";
                        if (str == null) {
                            str = "";
                        }
                        if (str2 != null) {
                            str3 = str2;
                        }
                        C20924616nh.LJIILJJIL(c20924616nhEd, "link_multi_dynamic_central_load_failed", str, str3, 0, multiDynamicManager2.e.LIZ, 8);
                    }
                    multiDynamicManager2.j.remove(c171k2.LJIILJJIL());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c171k2.LJIILJJIL());
                    sb.append(" lynx load error errMsg = ");
                    sb.append(str2);
                    C21223317um.LIZJ(4, "MultiDynamicManager", StringBuilderCache.release(sb), null);
                    C17MI c17miRemove = multiDynamicManager2.g.remove(c171k2.LJIILJJIL());
                    if (c17miRemove != null) {
                        c17miRemove.dispose();
                        c17mi = c17miRemove;
                    }
                    multiDynamicManager2.h.remove(c171k2.LJIILJJIL());
                    C171J c171j = multiDynamicManager2.f6093m;
                    String tag = c171k2.LJIILJJIL();
                    c171j.getClass();
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    c171j.LIZ.LIZLLL(c17mi, tag);
                }
                if (function22 != null) {
                    function22.invoke(c171r2.LIZ, Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public AObjectS2S0410000_43(C171K c171k, C171R c171r, MultiDynamicManager multiDynamicManager, Function2 function2, boolean z, int i) {
        this.$t = i;
        this.l0 = multiDynamicManager;
        this.l1 = c171k;
        this.l2 = function2;
        this.l3 = c171r;
        this.z4 = z;
    }
}
