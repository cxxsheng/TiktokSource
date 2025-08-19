package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomepageRedDotHideMobAB;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BXW {
    public final String LIZ;
    public final InterfaceC2210681BXj LIZIZ;
    public final Map<String, BadgeTask> LIZJ;
    public final Map<String, BadgeTask> LIZLLL;
    public final Map<String, List<InterfaceC2210711BXm>> LJ;
    public final Map<String, List<C1BXL>> LJFF;
    public boolean LJI;
    public final C2210591BXa LJII;
    public final C1BXX LJIIIIZZ;

    public final void LJIIJ() {
        InterfaceC1791130wbM engine;
        Iterator it = ((LinkedHashMap) this.LIZLLL).keySet().iterator();
        while (it.hasNext()) {
            LJIIL((String) it.next(), this.LIZLLL);
        }
        Iterator it2 = ((LinkedHashMap) this.LIZJ).keySet().iterator();
        while (it2.hasNext()) {
            LJIIL((String) it2.next(), this.LIZJ);
        }
        ((LinkedHashMap) this.LJ).clear();
        ((LinkedHashMap) this.LJFF).clear();
        C1BXX c1bxx = this.LJIIIIZZ;
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.Zd(c1bxx);
        }
        this.LJI = false;
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.zM0(this.LJII, this.LIZ);
        }
    }

    public final BadgeTask LJII(InterfaceC1790950wb4 component) {
        InterfaceC1790950wb4 interfaceC1790950wb4Hd1;
        Map.Entry entry;
        C1BXY homeTabPzAbility;
        Intrinsics.checkNotNullParameter(component, "component");
        Iterator it = ((LinkedHashMap) this.LIZLLL).entrySet().iterator();
        do {
            interfaceC1790950wb4Hd1 = null;
            if (!it.hasNext()) {
                return null;
            }
            entry = (Map.Entry) it.next();
            BadgeTask badgeTask = (BadgeTask) entry.getValue();
            if (badgeTask != null && (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                interfaceC1790950wb4Hd1 = homeTabPzAbility.Hd1(badgeTask.LIZ, badgeTask.LIZLLL);
            }
        } while (!Intrinsics.areEqual(interfaceC1790950wb4Hd1, component));
        return (BadgeTask) entry.getValue();
    }

    public final void LJIIJJI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTabDestroy:");
        sb.append(tabId);
        c1buj.LJIIIIZZ("BadgeTaskManager", StringBuilderCache.release(sb));
        BadgeTask badgeTask = (BadgeTask) ((LinkedHashMap) this.LIZJ).get(tabId);
        if (badgeTask != null) {
            if (badgeTask.LJII == 1) {
                badgeTask.LIZ("cur_tab_destroy");
            }
            LJIIL(tabId, this.LIZJ);
        }
        LJIIL(tabId, this.LIZLLL);
        List list = (List) ((LinkedHashMap) this.LJ).get(tabId);
        if (list != null) {
            list.clear();
        }
        List list2 = (List) ((LinkedHashMap) this.LJFF).get(tabId);
        if (list2 != null) {
            list2.clear();
        }
    }

    public static void LJIIL(String str, Map map) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        linkedHashMap.get(str);
        linkedHashMap.put(str, null);
    }

    public final void LJ(int i, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        BadgeTask badgeTaskLJI = LJI(tabId, "");
        if (badgeTaskLJI == null) {
            return;
        }
        LJFF(badgeTaskLJI, i);
    }

    public final void LJIILIIL(String tabId, BadgeTask badgeTask) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(((LinkedHashMap) this.LIZJ).get(tabId), badgeTask)) {
            LJIIL(tabId, this.LIZJ);
        }
    }

    public final BadgeTask LJI(String tabId, String badgeType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        BadgeTask badgeTask = (BadgeTask) ((LinkedHashMap) this.LIZLLL).get(tabId);
        if (badgeTask != null) {
            if (Intrinsics.areEqual(badgeType, badgeTask.LIZLLL) || TextUtils.isEmpty(badgeType)) {
                return badgeTask;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1BXX] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0i7b, X.1BXa] */
    public C1BXW(String parentTabId, InterfaceC2210681BXj pzTabBadgesHandler) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        Intrinsics.checkNotNullParameter(pzTabBadgesHandler, "pzTabBadgesHandler");
        this.LIZ = parentTabId;
        this.LIZIZ = pzTabBadgesHandler;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        ?? r1 = new InterfaceC1234520i7b() { // from class: X.1BXa
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                C1BXY homeTabPzAbility;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                BadgeTask badgeTask = (BadgeTask) ((LinkedHashMap) this.a.LIZLLL).get(tabId);
                if (badgeTask != null && badgeTask.LIZIZ() && (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                    homeTabPzAbility.Er(badgeTask.LIZ, badgeTask.LIZLLL);
                }
            }
        };
        this.LJII = r1;
        this.LJIIIIZZ = new InterfaceC1790660wab() { // from class: X.1BXX
            @Override // X.InterfaceC1790660wab
            public final void LIZ(InterfaceC853130XSa event) {
                C1BXW c1bxw;
                BadgeTask badgeTaskLJII;
                C1BXW c1bxw2;
                BadgeTask badgeTaskLJII2;
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(event.getName(), C853170XSe.LIZ) && (event.getParams() instanceof InterfaceC1790950wb4)) {
                    InterfaceC1790950wb4 params = event.getParams();
                    if ((params instanceof InterfaceC1790950wb4) && params != null && (badgeTaskLJII2 = (c1bxw2 = this.LIZ).LJII(params)) != null) {
                        C1BUJ c1buj = C1BUJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove Badge by PzEvent.parentTabId:");
                        sb.append(c1bxw2.LIZ);
                        sb.append(" tabId:");
                        sb.append(badgeTaskLJII2.LIZ);
                        sb.append(" cid:");
                        sb.append(params.id());
                        sb.append(" badgeType:");
                        sb.append(badgeTaskLJII2.LIZLLL);
                        c1buj.LIZLLL("BadgeTaskManager", StringBuilderCache.release(sb));
                        c1bxw2.LJIIIIZZ(2, badgeTaskLJII2.LIZ, badgeTaskLJII2.LIZLLL);
                        c1bxw2.LIZIZ.LIZJ(badgeTaskLJII2.LIZ);
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(event.getName(), C853140XSb.LIZ) || !(event.getParams() instanceof InterfaceC1790950wb4)) {
                    return;
                }
                InterfaceC1790950wb4 params2 = event.getParams();
                if (!(params2 instanceof InterfaceC1790950wb4) || params2 == null || (badgeTaskLJII = (c1bxw = this.LIZ).LJII(params2)) == null) {
                    return;
                }
                boolean zLJFF = c1bxw.LJFF(badgeTaskLJII, 1);
                C1BUJ c1buj2 = C1BUJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downgrade Badge by PzEvent.parentTabId:");
                sb2.append(c1bxw.LIZ);
                sb2.append(" tabId:");
                sb2.append(badgeTaskLJII.LIZ);
                sb2.append("  cid:");
                sb2.append(params2.id());
                sb2.append(" badgeType:");
                sb2.append(badgeTaskLJII.LIZLLL);
                sb2.append(" downgradeResult ");
                sb2.append(zLJFF);
                c1buj2.LIZLLL("BadgeTaskManager", StringBuilderCache.release(sb2));
            }
        };
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != 0) {
            mPFTabChangeAbility.yV(r1, parentTabId);
        }
    }

    public final void LIZ(String tabId, C1BXL listener) {
        List list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((LinkedHashMap) this.LJFF).get(tabId) == null) {
            this.LJFF.put(tabId, new ArrayList());
        }
        List list2 = (List) ((LinkedHashMap) this.LJFF).get(tabId);
        if ((list2 != null && list2.contains(listener)) || (list = (List) ((LinkedHashMap) this.LJFF).get(tabId)) == null) {
            return;
        }
        list.add(listener);
    }

    public final void LIZIZ(String tabId, InterfaceC2210711BXm listener) {
        List list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((LinkedHashMap) this.LJ).get(tabId) == null) {
            this.LJ.put(tabId, new ArrayList());
        }
        List list2 = (List) ((LinkedHashMap) this.LJ).get(tabId);
        if ((list2 != null && list2.contains(listener)) || (list = (List) ((LinkedHashMap) this.LJ).get(tabId)) == null) {
            return;
        }
        list.add(listener);
    }

    public final boolean LJFF(BadgeTask badgeTask, int i) {
        List list = (List) ((LinkedHashMap) this.LJFF).get(badgeTask.LIZ);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C1BXL) it.next()).LIZ(i, badgeTask.LIZ, badgeTask.LIZIZ, badgeTask.LIZLLL);
            }
        }
        C0XQD c0xqdLIZJ = LIZJ(3, badgeTask.LIZ, badgeTask.LIZLLL);
        boolean zLIZ = this.LIZIZ.LIZ(badgeTask.LIZ);
        if (zLIZ) {
            if (!badgeTask.LIZIZ()) {
                C1BUJ c1buj = C1BUJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetBadgeShowTime but task is invalidate.tabid:");
                sb.append(badgeTask.LIZ);
                sb.append(" cid:");
                sb.append(badgeTask.LIZIZ);
                c1buj.LJIIIIZZ("BadgeTaskManager", StringBuilderCache.release(sb));
            } else {
                badgeTask.LJIIJ = SystemClock.elapsedRealtime();
            }
            if (c0xqdLIZJ != null) {
                c0xqdLIZJ.LIZ();
            }
            InterfaceC2210681BXj interfaceC2210681BXj = this.LIZIZ;
            String str = badgeTask.LIZ;
            String str2 = badgeTask.LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = badgeTask.LIZIZ;
            C853280XSp c853280XSp = badgeTask.LJFF;
            if (c853280XSp == null) {
                c853280XSp = new C853280XSp(null, null, null, null, 15);
            }
            interfaceC2210681BXj.LIZIZ(str, str2, 1, str3, "", "", c853280XSp, i);
        }
        return zLIZ;
    }

    public final void LJIILJJIL(String tabId, BadgeTask badgeTask) {
        C1BXX c1bxx;
        InterfaceC1791130wbM engine;
        List list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (badgeTask == null) {
            return;
        }
        if (!badgeTask.LIZIZ()) {
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showBadgeTask but task is invalidate.tabid:");
            sb.append(tabId);
            sb.append(" cid:");
            sb.append(badgeTask.LIZIZ);
            c1buj.LJIIIIZZ("BadgeTaskManager", StringBuilderCache.release(sb));
            return;
        }
        LJIIL(tabId, this.LIZLLL);
        this.LIZLLL.put(tabId, badgeTask);
        if (badgeTask.LJIIIIZZ != 1 && (list = (List) ((LinkedHashMap) this.LJ).get(tabId)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC2210711BXm) it.next()).LIZ(null, tabId, 1, badgeTask.LIZIZ, badgeTask.LIZLLL, badgeTask.LJIIIIZZ);
            }
        }
        if (!this.LJI && (c1bxx = this.LJIIIIZZ) != null) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
                engine.LJFF(c1bxx);
            }
            this.LJI = true;
        }
        if (badgeTask.LIZIZ()) {
            badgeTask.LJIIIIZZ = 1;
            badgeTask.LJIIJ = SystemClock.elapsedRealtime();
            badgeTask.LJIIJJI = System.currentTimeMillis();
            C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
            if (homeTabPzAbility != null) {
                homeTabPzAbility.bk(badgeTask.LIZ, badgeTask.LIZIZ, badgeTask.LIZLLL, badgeTask.LJ);
            }
        }
        C1BUJ c1buj2 = C1BUJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showBadgeTask: ");
        sb2.append(tabId);
        sb2.append(", cid ");
        sb2.append(badgeTask.LIZIZ);
        sb2.append(" badgeType ");
        sb2.append(badgeTask.LIZLLL);
        sb2.append(" parentTabId:");
        sb2.append(this.LIZ);
        c1buj2.LIZLLL("BadgeTaskManager", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1791600wc7 LJIILL(java.lang.String r11, com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask r12) {
        /*
            r10 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r3 = ""
            if (r12 != 0) goto Le
            X.0wc7 r0 = X.C1791610wc8.LIZJ(r3)
            return r0
        Le:
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask> r0 = r10.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r11)
            r2 = 1
            if (r0 == 0) goto L3f
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask> r0 = r10.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r11)
            com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask r0 = (com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask) r0
            if (r0 == 0) goto L3f
            int r0 = r0.LJII
            if (r0 != r2) goto L3f
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask> r0 = r10.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r11)
            com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask r1 = (com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask) r1
            if (r1 == 0) goto L3a
            java.lang.String r0 = "new_req"
            r1.LIZ(r0)
        L3a:
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask> r0 = r10.LIZJ
            LJIIL(r11, r0)
        L3f:
            r12.LJII = r2
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.1BXY r4 = r0.getHomeTabPzAbility()
            if (r4 == 0) goto L59
            java.lang.String r5 = r12.LIZ
            java.lang.String r6 = r12.LIZIZ
            java.util.List<java.lang.String> r8 = r12.LJ
            java.lang.String r7 = r12.LIZLLL
            java.util.List<X.0waJ> r9 = r12.LJI
            X.0wc7 r1 = r4.wv0(r5, r6, r7, r8, r9)
            if (r1 != 0) goto L5d
        L59:
            X.0wc7 r1 = X.C1791610wc8.LIZJ(r3)
        L5d:
            boolean r0 = r12.LIZIZ()
            if (r0 != 0) goto L95
            X.1BUJ r2 = X.C1BUJ.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onVerifyBadge, task invalidate. type:"
            r1.append(r0)
            java.lang.String r0 = r12.LIZLLL
            r1.append(r0)
            java.lang.String r0 = " tabId:"
            r1.append(r0)
            java.lang.String r0 = r12.LIZ
            r1.append(r0)
            java.lang.String r0 = "  componentId: "
            r1.append(r0)
            java.lang.String r0 = r12.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BadgeTask"
            r2.LJIIIIZZ(r0, r1)
            X.0wc7 r1 = X.C1791610wc8.LIZ(r3)
            return r1
        L95:
            r0 = 2
            r12.LJII = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BXW.LJIILL(java.lang.String, com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask):X.0wc7");
    }

    public final void LJIIIZ(int i, String tabId, String badgeType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        C0XQD c0xqdLIZJ = LIZJ(i, tabId, badgeType);
        if (c0xqdLIZJ != null) {
            c0xqdLIZJ.LIZ();
        }
    }

    public final C0XQD LIZJ(int i, String tabId, String badgeType) {
        long jElapsedRealtime;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!((Boolean) HomepageRedDotHideMobAB.LIZ.getValue()).booleanValue()) {
            return null;
        }
        BadgeTask badgeTaskLJI = LJI(tabId, badgeType);
        if (badgeTaskLJI == null) {
            C1BNP c1bnp = C1BNP.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("badgeTask null. tabId ");
            sb.append(tabId);
            sb.append(" badgeType ");
            sb.append(badgeType);
            sb.append(" cause ");
            sb.append(i);
            c1bnp.LIZLLL("MobHideBadge", StringBuilderCache.release(sb));
            return null;
        }
        InterfaceC2386531INs interfaceC2386531INs = C2386521INr.LIZ;
        String strLJIIJ = C2386521INr.LJIIJ(tabId, this.LIZ);
        String strLIZ = C0XQ2.LIZ(i);
        int iLJFF = C2386521INr.LJFF(tabId, this.LIZ);
        String str = badgeTaskLJI.LIZJ;
        String str2 = badgeTaskLJI.LIZIZ;
        if (badgeTaskLJI.LJIIJ > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - badgeTaskLJI.LJIIJ;
        } else {
            jElapsedRealtime = 0;
        }
        return new C0XQD(jElapsedRealtime, tabId, iLJFF, str, strLJIIJ, str2, strLIZ);
    }

    public final void LJIILLIIL(String tabId, BadgeTask badgeTask, Function1<? super C1791600wc7, Unit> callback) {
        BadgeTask badgeTask2;
        BadgeTask badgeTask3;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (badgeTask == null) {
            callback.invoke(C1791610wc8.LIZJ(""));
            return;
        }
        if (((LinkedHashMap) this.LIZJ).get(tabId) != null && (badgeTask2 = (BadgeTask) ((LinkedHashMap) this.LIZJ).get(tabId)) != null && badgeTask2.LJII == 1 && (badgeTask3 = (BadgeTask) ((LinkedHashMap) this.LIZJ).get(tabId)) != null) {
            badgeTask3.LIZ("new_req");
        }
        LJIIL(tabId, this.LIZJ);
        this.LIZJ.put(tabId, badgeTask);
        badgeTask.LIZJ(callback);
    }

    public final void LJIIIIZZ(int i, String tabId, String badgeType) {
        String strValueOf;
        List list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        BadgeTask badgeTask = (BadgeTask) ((LinkedHashMap) this.LIZJ).get(tabId);
        if (badgeTask != null && (TextUtils.isEmpty(badgeType) || Intrinsics.areEqual(badgeType, badgeTask.LIZLLL))) {
            if (badgeTask.LJII == 1) {
                badgeTask.LIZ("hide");
            }
            LJIIL(tabId, this.LIZJ);
        }
        BadgeTask badgeTaskLJI = LJI(tabId, badgeType);
        if (badgeTaskLJI != null) {
            if (badgeTaskLJI.LJIIIIZZ == 1 && (list = (List) ((LinkedHashMap) this.LJ).get(tabId)) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2210711BXm) it.next()).LIZ(Integer.valueOf(i), tabId, 2, badgeTaskLJI.LIZIZ, badgeTaskLJI.LIZLLL, badgeTaskLJI.LJIIIIZZ);
                }
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        strValueOf = String.valueOf(i);
                    } else {
                        strValueOf = "ViewDegrade";
                    }
                } else {
                    strValueOf = "StrategyRemoved";
                }
                C2210611BXc.LIZJ.LJIIIIZZ(tabId, badgeTaskLJI.LIZIZ, badgeType, strValueOf, null);
            }
            LJIIIZ(i, tabId, badgeType);
            if (badgeTaskLJI.LIZIZ()) {
                badgeTaskLJI.LJIIIIZZ = 2;
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility != null) {
                    homeTabPzAbility.AG(badgeTaskLJI.LIZ, badgeTaskLJI.LIZLLL);
                }
            }
            LJIIL(tabId, this.LIZLLL);
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideTabBadge: ");
            sb.append(tabId);
            sb.append(", cid ");
            sb.append(badgeTaskLJI.LIZIZ);
            sb.append(" badgeType ");
            sb.append(badgeType);
            sb.append(" cause:");
            sb.append(i);
            sb.append(" parentTabId:");
            sb.append(this.LIZ);
            c1buj.LIZLLL("BadgeTaskManager", StringBuilderCache.release(sb));
        }
    }

    public static BadgeTask LIZLLL(String tabId, String componentId, String str, String badgeType, List locs, C853280XSp c853280XSp, List list) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(locs, "locs");
        return new BadgeTask(tabId, componentId, str, badgeType, locs, c853280XSp, list);
    }
}
