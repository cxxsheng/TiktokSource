package com.bytedance.android.live.broadcast.stability.factor;

import X.C1438830nR8;
import X.InterfaceC1456040nst;
import com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategyConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorNormalFactorCenter implements InterfaceC1456040nst {
    public final DataCenter LIZ;
    public final C1438830nR8 LIZIZ;
    public final HashSet<String> LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public ArrayList<AbsAnchorFactor<? extends Object>> LJFF;

    @Override // X.InterfaceC1456040nst
    public final void onClear() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1456040nst
    public final void LIZ() {
        ArrayList arrayList = new ArrayList();
        if (this.LJFF == null || this.LJ) {
            ALogger.i("AnchorStableMode", "find factors from global.");
            C1438830nR8 c1438830nR8 = this.LIZIZ;
            HashSet<String> list = this.LIZJ;
            c1438830nR8.getClass();
            Intrinsics.checkNotNullParameter(list, "list");
            ArrayList<AbsAnchorFactor<? extends Object>> arrayList2 = new ArrayList<>();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                AbsAnchorFactor<?> absAnchorFactor = c1438830nR8.LIZ.get(it.next());
                if (absAnchorFactor != null) {
                    arrayList2.add(absAnchorFactor);
                }
            }
            this.LJFF = arrayList2;
            if (arrayList2.size() == this.LIZJ.size()) {
                this.LJ = false;
            }
        }
        ArrayList<AbsAnchorFactor<? extends Object>> arrayList3 = this.LJFF;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList<>();
        }
        Iterator<AbsAnchorFactor<? extends Object>> it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            AbsAnchorFactor absAnchorFactor2 = (AbsAnchorFactor) it2.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update factor : ");
            sb.append(absAnchorFactor2.LIZ());
            ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
            arrayList.add(absAnchorFactor2.LIZ.getValue());
            absAnchorFactor2.LIZJ(arrayList);
        }
        IDynamicStrategyContext iDynamicStrategyContext = (IDynamicStrategyContext) this.LIZLLL.getValue();
        if (iDynamicStrategyContext != null) {
            iDynamicStrategyContext.Uk0(arrayList);
        }
    }

    @Override // X.InterfaceC1456040nst
    public final void LIZIZ(AnchorStrategyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator<AbsAnchorFactor<? extends Object>> it = config.LJI.iterator();
        while (it.hasNext()) {
            AbsAnchorFactor<? extends Object> factor = it.next();
            Intrinsics.checkNotNullParameter(factor, "factor");
            String factorKey = factor.LIZ();
            Intrinsics.checkNotNullParameter(factorKey, "factorKey");
            this.LIZJ.add(factorKey);
            this.LJ = true;
            C1438830nR8 c1438830nR8 = this.LIZIZ;
            c1438830nR8.getClass();
            if (!c1438830nR8.LIZ.containsKey(factor.LIZ())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerFactor ");
                sb.append(factor.LIZ());
                ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
                c1438830nR8.LIZ.put(factor.LIZ(), factor);
            }
        }
    }

    public AnchorNormalFactorCenter(DataCenter dataCenter, C1438830nR8 globalFactorCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(globalFactorCenter, "globalFactorCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = globalFactorCenter;
        this.LIZJ = new HashSet<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 221));
        this.LJ = true;
    }
}
