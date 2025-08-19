package X;

import androidx.collection.RenamedArrayMap;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzCurrentVersionLimit;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzNetworkStateLimit;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzSameTimeShowOptLimit;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzUnConsumeDowngradeLimit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wa7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790360wa7 {
    public static final RenamedArrayMap<String, Class<? extends InterfaceC1790810waq>> LIZ;
    public static final RenamedArrayMap<String, InterfaceC1790810waq> LIZIZ;

    static {
        RenamedArrayMap<String, Class<? extends InterfaceC1790810waq>> renamedArrayMap = new RenamedArrayMap<>();
        LIZ = renamedArrayMap;
        LIZIZ = new RenamedArrayMap<>();
        renamedArrayMap.put("period_consume_limit", C1790100wZh.class);
        renamedArrayMap.put("period_show_limit", C1790130wZk.class);
        renamedArrayMap.put("total_show_limit", C1790090wZg.class);
        renamedArrayMap.put("unconsumed_cool_down", C1790120wZj.class);
        renamedArrayMap.put("black_list", C1790220wZt.class);
        renamedArrayMap.put("white_list", C1790410waC.class);
        renamedArrayMap.put("same_time_show_limit", C1790500waL.class);
        renamedArrayMap.put("same_time_show_opt_limit", PzSameTimeShowOptLimit.class);
        renamedArrayMap.put("continuous_display_unconsumed_limit", PzContinuousShowUnConsumeLimit.class);
        renamedArrayMap.put("exit_limit", C1790140wZl.class);
        renamedArrayMap.put("downgrade_limit", C1790420waD.class);
        renamedArrayMap.put("exposure_degradation_limit", PzUnConsumeDowngradeLimit.class);
        renamedArrayMap.put("net_state_limit", PzNetworkStateLimit.class);
        renamedArrayMap.put("version_limit", PzCurrentVersionLimit.class);
        renamedArrayMap.put("component_group_period_show_limit", C1790210wZs.class);
    }

    public static InterfaceC1790810waq LIZIZ(String strategyId, String type) throws IllegalAccessException, InstantiationException {
        InterfaceC1790810waq interfaceC1790810waqNewInstance;
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(type, "type");
        RenamedArrayMap<String, InterfaceC1790810waq> renamedArrayMap = LIZIZ;
        if (renamedArrayMap.get(strategyId) == null) {
            Class<? extends InterfaceC1790810waq> cls = LIZ.get(type);
            if (cls != null) {
                interfaceC1790810waqNewInstance = cls.newInstance();
            } else {
                interfaceC1790810waqNewInstance = null;
            }
            renamedArrayMap.put(strategyId, interfaceC1790810waqNewInstance);
        }
        return renamedArrayMap.get(strategyId);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r1.containsAll(r0) == true) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        if (r1.containsAll(r0) == true) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r4, X.C1790490waK r5, X.C1790020wZZ r6) {
        /*
            java.lang.String r0 = "component"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "componentModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.LIZJ()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L2c
            int r0 = r0.length()
            if (r0 == 0) goto L2c
            java.lang.String r1 = r4.domain()
            java.lang.String r0 = r6.LIZJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2c
            return r3
        L2c:
            java.lang.String r0 = r6.LIZIZ()
            if (r0 == 0) goto L47
            int r0 = r0.length()
            if (r0 == 0) goto L47
            java.lang.String r1 = r5.LJFF()
            java.lang.String r0 = r6.LIZIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L47
            return r3
        L47:
            java.util.List r0 = r6.LJ()
            if (r0 == 0) goto L69
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
            java.util.List r1 = r5.LJ()
            if (r1 == 0) goto La8
            java.util.List r0 = r6.LJ()
            if (r0 != 0) goto L63
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L63:
            boolean r0 = r1.containsAll(r0)
            if (r0 != r2) goto La8
        L69:
            java.util.List r0 = r6.LIZLLL()
            if (r0 == 0) goto L8b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L8b
            java.util.List r1 = r4.LJII()
            if (r1 == 0) goto La7
            java.util.List r0 = r6.LIZLLL()
            if (r0 != 0) goto L85
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L85:
            boolean r0 = r1.containsAll(r0)
            if (r0 != r2) goto La7
        L8b:
            java.lang.String r0 = r6.LIZ()
            if (r0 == 0) goto La6
            int r0 = r0.length()
            if (r0 == 0) goto La6
            java.lang.String r1 = r4.id()
            java.lang.String r0 = r6.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto La6
            return r3
        La6:
            return r2
        La7:
            return r3
        La8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1790360wa7.LIZ(com.ss.android.ugc.aweme.pizza_impl.component.PzComponent, X.0waK, X.0wZZ):boolean");
    }
}
