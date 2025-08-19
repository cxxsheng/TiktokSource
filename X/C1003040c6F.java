package X;

import android.animation.ValueAnimator;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.HomePageTopTabIndicatorType;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuStyle;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003040c6F extends LifeCommonHomeTab {
    public final NearbyPageType g;
    public boolean h;
    public boolean i;

    @Override // com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab
    public final NearbyPageType LJJLI() {
        return this.g;
    }

    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        return C1001400c3b.LIZ;
    }

    @Override // X.C1BQV
    public final void LJJJLZIJ() {
        super.LJJJLZIJ();
        LJJLIIIJ();
    }

    @Override // X.C1BQV
    public final long LJJIJL() {
        if (this.g == NearbyPageType.TAB_NEARBY) {
            return 400L;
        }
        return super.LJJIJL();
    }

    @Override // X.C1BQV
    public final HomePageTopTabIndicatorType LJJIZ() {
        if (C2401111IsM.LIZIZ.LLJLIL()) {
            return HomePageTopTabIndicatorType.C2;
        }
        return super.LJJIZ();
    }

    @Override // X.C1BQV
    public final void LJJJJZI() {
        C2401111IsM.LIZIZ.LJJJLZIJ(this.a.LIZIZ);
    }

    public final void LJJLIIIJ() {
        if (!this.h && ElseTabPreloadExp.LIZ()) {
            this.h = true;
            Nita nita = Nita.INSTANCE;
            nita.addNitaView(new C2207281BKh("nearby_container_nita_tag", new int[]{R.layout.__res_0x7f0d26b8, R.layout.__res_0x7f0d26b9, R.layout.__res_0x7f0d0888, R.layout.__res_0x7f0d0888}));
            nita.preCreateView("nearby_container_nita_tag", 1, this.a.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1003040c6F(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.g = NearbyPageType.TAB_NEARBY;
    }

    @Override // X.C1BQV
    public final void LJJJJLL(float f) {
        super.LJJJJLL(f);
        LJJLIIIJ();
        if (C1003150c6Q.LIZLLL && f > 0.0f && !this.i) {
            this.i = true;
            C2401111IsM.LIZIZ.LJJJLZIJ(this.a.LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab, X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        Integer numValueOf;
        super.LJIILL(bundle);
        String strLLJILJILJ = C2401111IsM.LIZIZ.LLJILJILJ();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (numValueOf = Integer.valueOf(topTabAbility.getTabEnterMethod())) != null) {
            if (numValueOf.intValue() == 2) {
                LJJLIIIIJ("slide_right", strLLJILJILJ);
            } else if (numValueOf.intValue() == 1) {
                LJJLIIIIJ("click", strLLJILJILJ);
            }
        }
        EventBusWrapper.post(new C1003310c6g());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // com.ss.android.ugc.aweme.notmaintenance.bottomtab.LifeCommonHomeTab, X.C1BQV, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(android.os.Bundle r4) {
        /*
            r3 = this;
            super.LJIJ(r4)
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L17
            r0 = 0
            java.lang.String r2 = r1.currentSelectTab(r0)
            if (r2 == 0) goto L17
            int r0 = r2.hashCode()
            switch(r0) {
                case -1289597002: goto L1f;
                case -1271119582: goto L28;
                case 910603205: goto L31;
                case 1691937916: goto L3c;
                default: goto L17;
            }
        L17:
            java.lang.String r1 = ""
        L19:
            X.1IsM r0 = X.C2401111IsM.LIZIZ
            r0.LJJJJLI(r1)
            return
        L1f:
            java.lang.String r1 = "homepage_familiar"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L28:
            java.lang.String r1 = "homepage_follow"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        L31:
            java.lang.String r0 = "homepage_mall"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L17
            java.lang.String r1 = "homepage_ecom"
            goto L19
        L3c:
            java.lang.String r1 = "homepage_hot"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L19
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1003040c6F.LJIJ(android.os.Bundle):void");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        Fragment fragmentPc1;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ;
        WeakReference<NearbyTabPopupMenu> weakReference;
        NearbyTabPopupMenu nearbyTabPopupMenu;
        NearbyTabPopupMenuBubbleManager nearbyTabPopupMenuBubbleManager;
        NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle;
        InterfaceC994440bsN interfaceC994440bsNLIZJ;
        NearbyFeedStyle currentFeedStyle;
        InterfaceC994440bsN interfaceC994440bsNLIZJ2;
        Integer numValueOf;
        Integer num;
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ2 = C985030bdC.LIZ(this.g);
        NearbyFeedStyle nearbyFeedStyleLJFF = null;
        if (nearbyTabPopupMenuManagerLIZ2 != null && nearbyTabPopupMenuManagerLIZ2.LIZ == NearbyPageType.TAB_NEARBY) {
            if (nearbyTabPopupMenuManagerLIZ2.LJIIZILJ) {
                num = nearbyTabPopupMenuManagerLIZ2.LJIJ;
            } else {
                if (nearbyTabPopupMenuManagerLIZ2.LIZJ().contains("nearby_is_oversea")) {
                    numValueOf = Integer.valueOf(nearbyTabPopupMenuManagerLIZ2.LIZJ().getInt("nearby_is_oversea", 0));
                } else {
                    numValueOf = null;
                }
                nearbyTabPopupMenuManagerLIZ2.LJIJ = numValueOf;
                nearbyTabPopupMenuManagerLIZ2.LJIIZILJ = true;
                num = nearbyTabPopupMenuManagerLIZ2.LJIJ;
            }
            if (num != null && num.intValue() == 1) {
                return;
            }
        }
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            fragmentPc1 = iMFPageAbility.Pc1();
        } else {
            fragmentPc1 = null;
        }
        if (C2401111IsM.LIZIZ.LLJJIJIIJIL(fragmentPc1)) {
            LJJLIIIIJ("refresh", "dual");
        }
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ3 = C985030bdC.LIZ(this.g);
        if (nearbyTabPopupMenuManagerLIZ3 != null && nearbyTabPopupMenuManagerLIZ3.LJII() && (nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.g)) != null && nearbyTabPopupMenuManagerLIZ.LJII() && (weakReference = nearbyTabPopupMenuManagerLIZ.LIZIZ) != null && (nearbyTabPopupMenu = weakReference.get()) != null) {
            if (nearbyTabPopupMenu.LJIIJJI()) {
                if (nearbyTabPopupMenu.f8732t) {
                    nearbyTabPopupMenu.LIZ(NearbyTabPopupCloseType.NEARBY_TAB_CLICK, true);
                } else {
                    C1001630c3y c1001630c3y = nearbyTabPopupMenu.g;
                    if (c1001630c3y != null) {
                        InterfaceC1002600c5X interfaceC1002600c5X = nearbyTabPopupMenu.f;
                        if (interfaceC1002600c5X == null || (interfaceC994440bsNLIZJ2 = interfaceC1002600c5X.LIZJ()) == null || (currentFeedStyle = interfaceC994440bsNLIZJ2.LJFF()) == null) {
                            currentFeedStyle = NearbyFeedStyle.FULL;
                        }
                        Intrinsics.checkNotNullParameter(currentFeedStyle, "currentFeedStyle");
                        C1007470cDO c1007470cDO = new C1007470cDO();
                        c1007470cDO.LJFF("to_type", C1001630c3y.LIZ(currentFeedStyle));
                        c1007470cDO.LJ(c1001630c3y.LIZIZ());
                        Map<String, String> map = c1007470cDO.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                        C1002310c54.LIZJ("homepage_fresh_changepanel_show", map);
                    }
                    nearbyTabPopupMenu.LJIIIZ(false);
                    InterfaceC1002600c5X interfaceC1002600c5X2 = nearbyTabPopupMenu.f;
                    if (interfaceC1002600c5X2 != null && (interfaceC994440bsNLIZJ = interfaceC1002600c5X2.LIZJ()) != null) {
                        nearbyFeedStyleLJFF = interfaceC994440bsNLIZJ.LJFF();
                    }
                    if (nearbyFeedStyleLJFF == NearbyFeedStyle.DUAL) {
                        nearbyTabPopupMenuStyle = NearbyTabPopupMenuStyle.LIGHT;
                    } else {
                        nearbyTabPopupMenuStyle = NearbyTabPopupMenuStyle.DARK;
                    }
                    if (nearbyTabPopupMenuStyle == NearbyTabPopupMenuStyle.DARK) {
                        nearbyTabPopupMenu.LJ();
                        ValueAnimator valueAnimator = nearbyTabPopupMenu.p;
                        if (valueAnimator != null) {
                            valueAnimator.start();
                        }
                    } else {
                        nearbyTabPopupMenu.LJ();
                        ValueAnimator valueAnimator2 = nearbyTabPopupMenu.n;
                        if (valueAnimator2 != null) {
                            valueAnimator2.start();
                        }
                    }
                    nearbyTabPopupMenu.f8732t = true;
                }
            }
            if (nearbyTabPopupMenuManagerLIZ.LJII() && (nearbyTabPopupMenuBubbleManager = nearbyTabPopupMenuManagerLIZ.LJ) != null) {
                nearbyTabPopupMenuBubbleManager.LIZIZ();
            }
            NearbyServiceImpl.LIZIZ().LJZ();
            return;
        }
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        iNearbyServiceLIZIZ.LLLLL(this.a.LIZIZ);
        iNearbyServiceLIZIZ.LJZ();
    }

    public static void LJJLIIIIJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_method", str);
        eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
        eventMapBuilderNewBuilder.appendParam("display", str2);
        eventMapBuilderNewBuilder.appendParam("is_reshape", Boolean.FALSE);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_fresh_click", mapBuilder);
    }
}
