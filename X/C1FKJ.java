package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKJ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FKJ {
    public static final Pair<Boolean, AbstractC1022140cb3> LIZ(String str, AbstractC21647719h2 abstractC21647719h2, Context context) {
        String strCurrentShowTab;
        Object second;
        Object obj;
        FragmentActivity fragmentActivity;
        boolean z;
        InterfaceC2210571BWy interfaceC2210571BWy;
        InterfaceC918303be bottomTabCoverAbility;
        String currentPagerName = null;
        if (!AppMonitor.INSTANCE.isHomeActivityTop()) {
            return new Pair<>(Boolean.FALSE, new C1FKO(null));
        }
        if (abstractC21647719h2 != null && abstractC21647719h2.isCurrentPager("page_feed")) {
            if (str == null) {
                return new Pair<>(Boolean.TRUE, null);
            }
            C2266561Dgp.LIZ.getClass();
            C20199513u2 c20199513u2LIZLLL = C2266561Dgp.LIZLLL(str);
            boolean z2 = c20199513u2LIZLLL instanceof C1BTI;
            if (z2 && (bottomTabCoverAbility = EzHomePage.INSTANCE.getBottomTabCoverAbility()) != null && bottomTabCoverAbility.KK0()) {
                return new Pair<>(Boolean.FALSE, new C1FKK() { // from class: X.1FKL
                });
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (!z2 && c20199513u2LIZLLL != null && !Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                return new Pair<>(Boolean.FALSE, new C1FKM(strCurrentShowTab));
            }
            boolean z3 = c20199513u2LIZLLL instanceof C1BTJ;
            if ((z3 || (c20199513u2LIZLLL instanceof C1BTH)) && (second = C2266561Dgp.LJ(str).getSecond()) != null) {
                if (second == FailType.TAB_IS_HIDE) {
                    if (z3) {
                        obj = C1FKV.LIZLLL;
                    } else {
                        obj = C1FKU.LIZLLL;
                    }
                    return new Pair<>(Boolean.FALSE, obj);
                }
                Boolean bool = Boolean.FALSE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("top corner ability is null, entranceId is ");
                sb.append(str);
                return new Pair<>(bool, new C1FEO(StringBuilderCache.release(sb)));
            }
            List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
            if (c20199513u2LIZLLL instanceof C1BTK) {
                C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                if (!C2208461BOv.LIZIZ().LIZLLL().contains(str)) {
                    return new Pair<>(Boolean.FALSE, new C1FEO("top tab " + str + " not find"));
                }
                if (C1BXN.LIZIZ.S7() && ((interfaceC2210571BWy = C2210121BVf.LIZIZ) == null || !interfaceC2210571BWy.LIZJ(str))) {
                    return new Pair<>(Boolean.FALSE, C1FKT.LIZLLL);
                }
                InterfaceC1057950dWo searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility();
                if (searchEntranceAbility != null && searchEntranceAbility.dU()) {
                    return new Pair<>(Boolean.FALSE, C1FKS.LIZLLL);
                }
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                AbstractC21647719h2.w.getClass();
                if (C565630M0g.LIZ(fragmentActivity).hl1() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                C0XYV c0xyvLIZ = C0XUN.LIZ(fragmentActivity);
                boolean zZk1 = c0xyvLIZ.Zk1();
                boolean zYk1 = c0xyvLIZ.Yk1();
                String str2 = c0xyvLIZ.b;
                String str3 = c0xyvLIZ.d;
                if (!z) {
                    return new Pair<>(Boolean.FALSE, C1FKR.LIZLLL);
                }
                if (zZk1 && !z2 && c20199513u2LIZLLL != null) {
                    return new Pair<>(Boolean.FALSE, new C1FKQ(str2));
                }
                if (zYk1) {
                    return new Pair<>(Boolean.FALSE, new C1FKN(str3));
                }
            }
            return new Pair<>(Boolean.TRUE, null);
        }
        Boolean bool2 = Boolean.FALSE;
        if (abstractC21647719h2 != null) {
            currentPagerName = abstractC21647719h2.getCurrentPagerName();
        }
        return new Pair<>(bool2, new C1FKP(currentPagerName));
    }
}
