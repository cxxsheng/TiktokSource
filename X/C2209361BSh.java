package X;

import Y.AObserverS253S0100000_23;
import Y.AObserverS273S0100000_46;
import Y.AObserverS276S0100000_50;
import Y.AObserverS402S0200000_46;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.experiment.HpTetrisUseLifeCycleMonitor;
import com.ss.android.ugc.aweme.experiment.TetrisLogEnable;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209361BSh extends AbstractC21647719h2 {
    public final Map<Observer<Integer>, Observer<C1016980cSj>> A;
    public final C2209221BRt x;
    public boolean y;
    public int z;

    @Override // X.AbstractC21647719h2
    public final Fragment Rl1() {
        return Sl1(true);
    }

    @Override // X.AbstractC21633419ej
    public final Fragment Yk1() {
        return this.x.d.LIZ("page_feed");
    }

    @Override // X.AbstractC21633419ej
    public final Integer jl1() {
        return this.x.d.LIZIZ("HOME");
    }

    @Override // X.AbstractC21633419ej
    public final Fragment cl1() {
        return this.x.d.LJ(kl1("IFeedListType.HANGOUT"), "HOME");
    }

    @Override // X.AbstractC21633419ej
    public final int Zk1() {
        C2209401BSl c2209401BSl;
        Integer numValueOf;
        C2209391BSk c2209391BSk = this.x.d;
        c2209391BSk.getClass();
        C2209421BSn c2209421BSn = c2209391BSk.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ = c2209421BSn.LIZIZ("page_root");
        if (c2209401BSlLIZIZ != null && (c2209401BSl = c2209401BSlLIZIZ.LJIIIZ) != null && (numValueOf = Integer.valueOf(c2209401BSl.LIZIZ)) != null) {
            return numValueOf.intValue();
        }
        Integer numLIZIZ = c2209391BSk.LIZIZ("page_root");
        if (numLIZIZ != null) {
            return numLIZIZ.intValue();
        }
        return 0;
    }

    @Override // X.AbstractC21633419ej
    public final int al1() {
        C2209401BSl c2209401BSl;
        Integer numValueOf;
        C2209391BSk c2209391BSk = this.x.d;
        c2209391BSk.getClass();
        C2209421BSn c2209421BSn = c2209391BSk.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ = c2209421BSn.LIZIZ("HOME");
        if (c2209401BSlLIZIZ != null && (c2209401BSl = c2209401BSlLIZIZ.LJIIIZ) != null && (numValueOf = Integer.valueOf(c2209401BSl.LIZIZ)) != null) {
            return numValueOf.intValue();
        }
        Integer numLIZIZ = c2209391BSk.LIZIZ("HOME");
        if (numLIZIZ != null) {
            return numLIZIZ.intValue();
        }
        return 0;
    }

    @Override // X.AbstractC21633419ej
    public final String bl1() {
        C2209401BSl c2209401BSl;
        String str;
        C2209391BSk c2209391BSk = this.x.d;
        c2209391BSk.getClass();
        C2209421BSn c2209421BSn = c2209391BSk.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ = c2209421BSn.LIZIZ("HOME");
        if (c2209401BSlLIZIZ == null || (c2209401BSl = c2209401BSlLIZIZ.LJIIIZ) == null || (str = c2209401BSl.LIZ) == null) {
            String strLIZJ = this.x.d.LIZJ("HOME");
            if (strLIZJ == null) {
                return "";
            }
            return strLIZJ;
        }
        return str;
    }

    @Override // X.AbstractC21633419ej
    public final String getCurrentPagerName() {
        C2209401BSl c2209401BSl;
        String str;
        C2209391BSk c2209391BSk = this.x.d;
        c2209391BSk.getClass();
        C2209421BSn c2209421BSn = c2209391BSk.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ = c2209421BSn.LIZIZ("page_root");
        if (c2209401BSlLIZIZ == null || (c2209401BSl = c2209401BSlLIZIZ.LJIIIZ) == null || (str = c2209401BSl.LIZ) == null) {
            String strLIZJ = this.x.d.LIZJ("page_root");
            if (strLIZJ == null) {
                return "";
            }
            return strLIZJ;
        }
        return str;
    }

    @Override // X.AbstractC21633419ej
    public final CommonPageFragment gl1() {
        CommonPageFragment commonPageFragment;
        C2209391BSk c2209391BSk = this.x.d;
        Fragment fragmentLIZLLL = c2209391BSk.LIZLLL("page_root");
        if ((fragmentLIZLLL instanceof CommonPageFragment) && (commonPageFragment = (CommonPageFragment) fragmentLIZLLL) != null) {
            return commonPageFragment;
        }
        Fragment fragmentLIZ = c2209391BSk.LIZ("page_root");
        if (!(fragmentLIZ instanceof CommonPageFragment)) {
            return null;
        }
        return (CommonPageFragment) fragmentLIZ;
    }

    @Override // X.AbstractC21633419ej
    public final CommonPageFragment dl1(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return el1(kl1(pageName));
    }

    @Override // X.AbstractC21633419ej
    public final String getPagerNameByIndex(int i) {
        String strLJI = this.x.d.LJI(i);
        if (strLJI == null) {
            return "";
        }
        return strLJI;
    }

    @Override // X.AbstractC21633419ej
    public final boolean pl1(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return this.x.f.LIZIZ(pageName);
    }

    @Override // X.AbstractC21633419ej
    public final void setShowPage(String showPage) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        this.x.f.LIZ(showPage);
    }

    public C2209361BSh(C2209221BRt tetrisPage) {
        Intrinsics.checkNotNullParameter(tetrisPage, "tetrisPage");
        this.x = tetrisPage;
        this.y = true;
        this.A = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC21647719h2
    public final Fragment Sl1(boolean z) {
        C2209391BSk c2209391BSk = this.x.d;
        Fragment fragmentLIZLLL = c2209391BSk.LIZLLL("HOME");
        Fragment fragmentLIZ = fragmentLIZLLL;
        if (fragmentLIZLLL == null) {
            fragmentLIZ = c2209391BSk.LIZ("HOME");
        }
        if (z && (fragmentLIZ instanceof InterfaceC1109200erT)) {
            return ((InterfaceC1109440err) fragmentLIZ).getCurrentFragment();
        }
        return fragmentLIZ;
    }

    @Override // X.AbstractC21633419ej
    public final CommonPageFragment el1(int i) {
        Fragment fragmentLJ = this.x.d.LJ(i, "page_root");
        if (fragmentLJ instanceof CommonPageFragment) {
            return (CommonPageFragment) fragmentLJ;
        }
        return null;
    }

    @Override // X.AbstractC21633419ej
    public final Fragment fl1(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Integer numLJFF = this.x.d.LJFF(pageName);
        if (numLJFF != null) {
            return this.x.d.LJ(numLJFF.intValue(), "page_feed");
        }
        return null;
    }

    @Override // X.AbstractC21633419ej
    public final int kl1(String str) {
        Integer numLJFF;
        if (str == null || !this.x.f.LIZIZ(str) || (numLJFF = this.x.d.LJFF(str)) == null) {
            return 0;
        }
        return numLJFF.intValue();
    }

    @Override // X.AbstractC21633419ej
    public final void Kl1(TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        RouteManager routeManager = this.x.e;
        Bundle bundle = new Bundle();
        bundle.putBoolean("smoothScroll", false);
        bundle.putBoolean("forceNotSmooth", true);
        C1BQP.LJI(routeConfig, bundle);
        routeManager.LIZ(bundle, "page_feed");
    }

    @Override // X.AbstractC21633419ej
    public final void Ll1(TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        RouteManager routeManager = this.x.e;
        Bundle bundle = new Bundle();
        bundle.putBoolean("smoothScroll", false);
        bundle.putBoolean("notify", false);
        C1BQP.LJI(routeConfig, bundle);
        routeManager.LIZ(bundle, "page_feed");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // X.AbstractC21633419ej
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isCurrentPager(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "pageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.1BRt r0 = r3.x
            X.1BSi r2 = r0.f
            r2.getClass()
            X.1BSn r0 = r2.LIZIZ
            X.1BSl r0 = r0.LIZIZ(r4)
            r1 = 0
            if (r0 == 0) goto L25
            X.1BSl r0 = r0.LIZLLL
            if (r0 == 0) goto L25
            X.1BSl r0 = r0.LJIIIZ
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.LIZ
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L2b
        L25:
            boolean r0 = r2.LIZJ(r4)
            if (r0 == 0) goto L2c
        L2b:
            r1 = 1
        L2c:
            return r1
        L2d:
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2209361BSh.isCurrentPager(java.lang.String):boolean");
    }

    @Override // X.AbstractC21633419ej
    public final int El1(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        int iIntValue = -1;
        if (z) {
            CrashlyticsWrapper.log(4, "ScrollSwitchStateManagerForTetris", "originIndexOfPage, pageName is empty");
            return -1;
        }
        if (!this.x.f.LIZIZ(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("originIndexOfPage, ");
            sb.append(str);
            sb.append(" node is disable");
            CrashlyticsWrapper.log(4, "ScrollSwitchStateManagerForTetris", StringBuilderCache.release(sb));
            return -1;
        }
        Integer numLJFF = this.x.d.LJFF(str);
        if (numLJFF == null || (iIntValue = numLJFF.intValue()) < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("originIndexOfPage, not find ");
            sb2.append(str);
            CrashlyticsWrapper.log(4, "ScrollSwitchStateManagerForTetris", StringBuilderCache.release(sb2));
        }
        return iIntValue;
    }

    @Override // X.AbstractC21633419ej
    public final boolean Fl1(Observer<Integer> observer) {
        if (observer != null && ((LinkedHashMap) this.A).get(observer) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeTopPageSelectedObserver this:");
            sb.append(this);
            sb.append(", observer:");
            sb.append(observer);
            String strRelease = StringBuilderCache.release(sb);
            RuntimeException runtimeException = new RuntimeException();
            if (TetrisLogEnable.LIZ()) {
                ALog.e("ScrollSwitchStateManagerForTetris", strRelease, runtimeException);
            }
            Observer<C1016980cSj> observer2 = (Observer) ((LinkedHashMap) this.A).get(observer);
            if (observer2 != null) {
                this.x.c.LJ("HOME", observer2);
            }
            this.A.remove(observer);
            return true;
        }
        return false;
    }

    @Override // X.AbstractC21633419ej
    public final void Il1(String pageName, TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        RouteManager routeManager = this.x.e;
        Bundle bundle = new Bundle();
        C1BQP.LJI(routeConfig, bundle);
        routeManager.LIZ(bundle, pageName);
    }

    @Override // X.AbstractC21633419ej
    public final void tl1(FragmentActivity owner, AObserverS276S0100000_50 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        vl1(owner, observer, "homepage_hot_container", true);
    }

    @Override // X.AbstractC21633419ej
    public final void ul1(LifecycleOwner owner, Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.x.c.LIZJ(owner, new AObserverS402S0200000_46(observer, this, 1), "page_root");
    }

    @Override // X.AbstractC21633419ej
    public final void wl1(FragmentActivity owner, AObserverS276S0100000_50 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.x.c.LIZJ(owner, new AObserverS273S0100000_46(observer, 56), "page_root");
    }

    @Override // X.AbstractC21633419ej
    public final void Gl1(String pageName, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(config, "config");
        if (isCurrentPager(pageName)) {
            return;
        }
        RouteManager routeManager = this.x.e;
        Bundle bundle = new Bundle();
        bundle.putBoolean("smoothScroll", true);
        bundle.putBoolean("notify", false);
        bundle.putBoolean("checkShowing", true);
        C1BQP.LJI(config, bundle);
        routeManager.LIZ(bundle, pageName);
    }

    @Override // X.AbstractC21633419ej
    public final void zl1(LifecycleOwner owner, Observer<String> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        ObserveManager observeManager = this.x.c;
        AObserverS253S0100000_23 aObserverS253S0100000_23 = new AObserverS253S0100000_23(observer, 20);
        observeManager.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) observeManager.LIZIZ;
        Object obj = linkedHashMap.get("page_root");
        if (obj == null) {
            obj = new C1AK9<C1016990cSk>() { // from class: X.1BSq
                @Override // X.C1AK9
                public final boolean LIZIZ(C1016990cSk c1016990cSk, C1016990cSk c1016990cSk2) {
                    C1016990cSk old = c1016990cSk;
                    C1016990cSk c1016990cSk3 = c1016990cSk2;
                    Intrinsics.checkNotNullParameter(old, "old");
                    Intrinsics.checkNotNullParameter(c1016990cSk3, "new");
                    if (Intrinsics.areEqual(old.LIZ, c1016990cSk3.LIZ) && Intrinsics.areEqual(old.LIZIZ, c1016990cSk3.LIZIZ)) {
                        return true;
                    }
                    return false;
                }
            };
            linkedHashMap.put("page_root", obj);
        }
        ((LiveData) obj).observe(owner, aObserverS253S0100000_23);
    }

    @Override // X.AbstractC21633419ej
    public final void Cl1(LifecycleOwner owner, Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AObserverS402S0200000_46 aObserverS402S0200000_46 = new AObserverS402S0200000_46(observer, this, 2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeTopPageSelected, owner:");
        sb.append(owner);
        sb.append(" observer:");
        sb.append(observer);
        C1AKA.LIZ("ScrollSwitchStateManagerForTetris", StringBuilderCache.release(sb));
        this.x.c.LIZJ(owner, aObserverS402S0200000_46, "HOME");
        this.A.put(observer, aObserverS402S0200000_46);
        if (((Boolean) HpTetrisUseLifeCycleMonitor.LIZ.getValue()).booleanValue()) {
            owner.getLifecycle().addObserver(new C1B9O(observer, this));
        }
    }

    @Override // X.AbstractC21633419ej
    public final void Dl1(LifecycleOwner owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AObserverS402S0200000_46 aObserverS402S0200000_46 = new AObserverS402S0200000_46(observer, this, 4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeTopPageSelected withNotify:");
        sb.append(false);
        sb.append(", owner:");
        sb.append(owner);
        sb.append(" observer:");
        sb.append(observer);
        C1AKA.LIZ("ScrollSwitchStateManagerForTetris", StringBuilderCache.release(sb));
        this.x.c.LIZLLL(owner, aObserverS402S0200000_46, "HOME", false);
        this.A.put(observer, aObserverS402S0200000_46);
        if (((Boolean) HpTetrisUseLifeCycleMonitor.LIZ.getValue()).booleanValue()) {
            owner.getLifecycle().addObserver(new C1B9N(observer, this));
        }
    }

    @Override // X.AbstractC21633419ej
    public final void Hl1(TabRouteConfig routeConfig, String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        RouteManager routeManager = this.x.e;
        Bundle bundle = new Bundle();
        bundle.putBoolean("smoothScroll", z);
        C1BQP.LJI(routeConfig, bundle);
        routeManager.LIZ(bundle, pageName);
    }

    @Override // X.AbstractC21633419ej
    public final void Jl1(int i, boolean z, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        RouteManager routeManager = this.x.e;
        Bundle bundle = new Bundle();
        bundle.putBoolean("smoothScroll", z);
        C1BQP.LJI(config, bundle);
        routeManager.LIZIZ(i, bundle);
    }

    @Override // X.AbstractC21633419ej
    public final void vl1(LifecycleOwner owner, Observer observer, String parentPageName, boolean z) {
        Intrinsics.checkNotNullParameter(parentPageName, "parentPageName");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.x.c.LIZLLL(owner, new AObserverS402S0200000_46(observer, this, 3), parentPageName, z);
    }
}
