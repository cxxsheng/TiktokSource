package Y;

import X.AbstractC21647719h2;
import X.C1016980cSj;
import X.C1BK1;
import X.C1BKF;
import X.C20175513qA;
import X.C2209361BSh;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AObserverS402S0200000_46 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS402S0200000_46 aObserverS402S0200000_46, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) aObserverS402S0200000_46.l0;
        DualRecommendHomeTab dualRecommendHomeTab = (DualRecommendHomeTab) aObserverS402S0200000_46.l1;
        String pagerNameByIndex = abstractC21647719h2.getPagerNameByIndex(iIntValue);
        C1BKF c1bkfLJJLI = dualRecommendHomeTab.LJJLI();
        if (c1bkfLJJLI != null) {
            c1bkfLJJLI.sj(pagerNameByIndex);
        }
    }

    public static final void onChanged$5(AObserverS402S0200000_46 aObserverS402S0200000_46, Object obj) {
        String pagerNameByIndex = ((AbstractC21647719h2) aObserverS402S0200000_46.l0).getPagerNameByIndex(((Number) obj).intValue());
        C1BKF c1bkfLJJLI = ((C1BK1) aObserverS402S0200000_46.l1).LJJLI();
        if (c1bkfLJJLI != null) {
            c1bkfLJJLI.sj(pagerNameByIndex);
        }
    }

    public static final void onChanged$1(AObserverS402S0200000_46 aObserverS402S0200000_46, Object obj) {
        int iIntValue;
        C1016980cSj it = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numLJFF = ((C2209361BSh) aObserverS402S0200000_46.l0).x.d.LJFF(it.LIZIZ);
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        ((Observer) aObserverS402S0200000_46.l1).onChanged(Integer.valueOf(iIntValue));
    }

    public static final void onChanged$3(AObserverS402S0200000_46 aObserverS402S0200000_46, Object obj) {
        int iIntValue;
        C1016980cSj it = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numLJFF = ((C2209361BSh) aObserverS402S0200000_46.l0).x.d.LJFF(it.LIZIZ);
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        ((Observer) aObserverS402S0200000_46.l1).onChanged(Integer.valueOf(iIntValue));
    }

    public static final void onChanged$2(AObserverS402S0200000_46 aObserverS402S0200000_46, Object obj) {
        int iIntValue;
        C1016980cSj it = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Integer numLJFF = ((C2209361BSh) aObserverS402S0200000_46.l0).x.d.LJFF(it.LIZIZ);
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = 0;
            }
            ((Observer) aObserverS402S0200000_46.l1).onChanged(Integer.valueOf(iIntValue));
            C2209361BSh c2209361BSh = (C2209361BSh) aObserverS402S0200000_46.l0;
            if (c2209361BSh.y) {
                c2209361BSh.z = iIntValue;
                c2209361BSh.y = false;
            }
            if (c2209361BSh.z != iIntValue) {
                C20175513qA.LIZ().LIZIZ(4);
                ((C2209361BSh) aObserverS402S0200000_46.l0).z = iIntValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.api.int1.ScrollSwitchStateManagerForTetris$observeTopPageSelected$observerOwner$1", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("ScrollSwitchStateManagerForTetris observeTopPageSelected onchange crash", e);
        }
    }

    public static final void onChanged$4(AObserverS402S0200000_46 aObserverS402S0200000_46, Object obj) {
        int iIntValue;
        C1016980cSj it = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Integer numLJFF = ((C2209361BSh) aObserverS402S0200000_46.l0).x.d.LJFF(it.LIZIZ);
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = 0;
            }
            ((Observer) aObserverS402S0200000_46.l1).onChanged(Integer.valueOf(iIntValue));
            C2209361BSh c2209361BSh = (C2209361BSh) aObserverS402S0200000_46.l0;
            if (c2209361BSh.y) {
                c2209361BSh.z = iIntValue;
                c2209361BSh.y = false;
            }
            if (c2209361BSh.z != iIntValue) {
                C20175513qA.LIZ().LIZIZ(4);
                ((C2209361BSh) aObserverS402S0200000_46.l0).z = iIntValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.api.int1.ScrollSwitchStateManagerForTetris$observeTopPageSelected$observerOwner$2", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("ScrollSwitchStateManagerForTetris observeTopPageSelected onchange crash", e);
        }
    }

    public AObserverS402S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
