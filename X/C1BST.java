package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BST, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BST extends C1BUP {
    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
    }

    @Override // X.C1BUP, X.C1BN7
    public final boolean isDarkMode() {
        if (C2401111IsM.LIZIZ.LJJIL()) {
            return true;
        }
        return TiktokSkinHelper.isNightMode();
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LIZ(Bundle bundle) {
        super.LIZ(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BST(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.C1BUP
    public final void LJJJJJ(C1BMZ c1bmz) {
        AbstractC21647719h2 abstractC21647719h2LIZ;
        String str;
        C1B2O c1b2o;
        InterfaceC21628319du mainPageAbility = EzHomePage.INSTANCE.getMainPageAbility();
        if (mainPageAbility != null) {
            mainPageAbility.hideSomeMainPageViewAbility();
        }
        FragmentActivity fragmentActivity = c1bmz.LJFF;
        Fragment fragmentYk1 = null;
        if (fragmentActivity != null) {
            AbstractC21647719h2.w.getClass();
            abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
        } else {
            abstractC21647719h2LIZ = null;
        }
        if (LJJIJLIJ()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.lm("NEARBY", true);
            }
            EventBusWrapper.post(new C994460bsP(false, null, null, 63));
            C2401111IsM.LIZIZ.LLLLJI().n();
            str = "refresh";
        } else {
            String str2 = c1bmz.LJ;
            if (str2 == null) {
                str2 = "bottom_tab_click";
            }
            TabRouteConfig tabRouteConfig = new TabRouteConfig(str2, "click", "MPFMallComponent_onBottomTabClick", 0);
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.qC("NEARBY", tabRouteConfig);
            }
            if (abstractC21647719h2LIZ != null) {
                fragmentYk1 = abstractC21647719h2LIZ.Yk1();
            }
            if (fragmentYk1 instanceof InterfaceC1008650cFI) {
                boolean z = !Intrinsics.areEqual(c1bmz.LIZLLL, "HOME");
                if ((fragmentYk1 instanceof C1B2O) && (c1b2o = (C1B2O) fragmentYk1) != null) {
                    c1b2o.handlePageResume(z);
                }
            }
            C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
            if (c2401111IsM.LLLLJI().isFirst()) {
                c2401111IsM.LLLLJI().n();
            }
            str = "click_bottom_icon";
        }
        C2401111IsM c2401111IsM2 = C2401111IsM.LIZIZ;
        String strLLJILJILJ = c2401111IsM2.LLJILJILJ();
        Aweme awemeT = this.b.T(c1bmz.LJFF);
        String strLLJILJILJ2 = c2401111IsM2.LLJILJILJ();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_method", str);
        eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
        eventMapBuilderNewBuilder.appendParam("display", strLLJILJILJ2);
        eventMapBuilderNewBuilder.appendParam("is_reshape", Boolean.FALSE);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_fresh_click", mapBuilder);
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("group_id", C16EO.LIZIZ(awemeT));
        eventMapBuilderNewBuilder2.appendParam("author_id", C16EO.LIZJ(awemeT));
        eventMapBuilderNewBuilder2.appendParam("enter_method", "click_bottom_icon");
        eventMapBuilderNewBuilder2.appendParam("display", strLLJILJILJ);
        eventMapBuilderNewBuilder2.appendParam("enter_from", c1bmz.LJ);
        eventMapBuilderNewBuilder2.appendParam("previous_page", c1bmz.LJ);
        int iLLIIIILZ = c2401111IsM2.LLIIIILZ();
        if (iLLIIIILZ != 0) {
            eventMapBuilderNewBuilder2.appendParam("offline_state", iLLIIIILZ);
            eventMapBuilderNewBuilder2.appendParam("offline_state_expiration", c2401111IsM2.LLFF());
        }
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        C1002310c54.LIZJ("enter_homepage_fresh", mapBuilder2);
        C20175513qA.LIZ().LIZIZ(4);
    }
}
