package Y;

import X.AbstractC21647719h2;
import X.C1BSL;
import X.C565630M0g;
import X.C786060Ull;
import X.C788130Up6;
import X.InterfaceC1000940c2r;
import X.InterfaceC1005800cAh;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.basic.monitor.page.NearbyFullScreenPageMonitor;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.component.MFNearbyGeneralBubbleComponent;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.guidescene.NearbyGuideSceneTriggerManager;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AObserverS392S0200000_23 implements Observer {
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
        }
    }

    public static final void onChanged$1(AObserverS392S0200000_23 aObserverS392S0200000_23, Object obj) {
        ((Number) obj).intValue();
        NearbyFullScreenPageMonitor nearbyFullScreenPageMonitor = (NearbyFullScreenPageMonitor) aObserverS392S0200000_23.l0;
        String pageName = ((AbstractC21647719h2) aObserverS392S0200000_23.l1).getCurrentPagerName();
        nearbyFullScreenPageMonitor.getClass();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Iterator<T> it = nearbyFullScreenPageMonitor.LIZIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1000940c2r) it.next()).LJIIIIZZ(pageName, NearbyFullScreenPageMonitor.LIZJ);
        }
    }

    public static final void onChanged$0(AObserverS392S0200000_23 aObserverS392S0200000_23, Object obj) {
        if (((Number) obj).intValue() == 0 && ((AbstractC21647719h2) aObserverS392S0200000_23.l0).isCurrentPager("page_feed") && MainActivityTabServiceImpl.LJI().isUnderMainTab(((MFNearbyGeneralBubbleComponent) aObserverS392S0200000_23.l1).getActivity())) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = ((MFNearbyGeneralBubbleComponent) aObserverS392S0200000_23.l1).getActivity();
            c565630M0g.getClass();
            if (C565630M0g.LIZ(activity).isCurrentPager("page_feed")) {
                C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                if (iMPFPageAbility != null && iMPFPageAbility.Qd()) {
                    return;
                }
                Lazy lazy = NearbyGuideSceneTriggerManager.LIZ;
                NearbyGuideSceneTriggerManager.LIZ(((MFNearbyGeneralBubbleComponent) aObserverS392S0200000_23.l1).getActivity(), new C786060Ull());
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity2 = ((MFNearbyGeneralBubbleComponent) aObserverS392S0200000_23.l1).getActivity();
                c788130Up6.getClass();
                InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity2);
                if (interfaceC1005800cAh == null || !interfaceC1005800cAh.isUnderRecommendFeed()) {
                    return;
                }
                NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                NearbyGeneralBubbleManager.LJIJJLI(((MFNearbyGeneralBubbleComponent) aObserverS392S0200000_23.l1).getActivity());
            }
        }
    }

    public AObserverS392S0200000_23(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
