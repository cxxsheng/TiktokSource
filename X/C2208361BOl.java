package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.config.TabsPage;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.HotSwitchEditCacheOpt;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208361BOl {
    public static final List<MultiTabChangeEvent> LIZ;
    public static final List<InterfaceC1095110eUk> LIZIZ;
    public static final C1360110lOA LIZJ;
    public static final C1095330eV6 LIZLLL;
    public static volatile C2208291BOe LJ;
    public static boolean LJFF;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0lOA] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eV6] */
    static {
        final ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        final ArrayList arrayList2 = new ArrayList();
        LIZIZ = arrayList2;
        LIZJ = new MultiTabChangeEvent(arrayList) { // from class: X.0lOA
            public final List<MultiTabChangeEvent> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList, "listeners");
                this.LIZ = arrayList;
            }

            @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
            public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen params) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(params, "params");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.LIZ);
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    ((MultiTabChangeEvent) it.next()).LIZ(reason, params);
                }
            }
        };
        LIZLLL = new InterfaceC1095110eUk(arrayList2) { // from class: X.0eV6
            public final List<InterfaceC1095110eUk> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList2, "listeners");
                this.LIZ = arrayList2;
            }

            @Override // X.InterfaceC1095110eUk
            public final void LIZ(List<String> oldTopTabIdList, List<String> oldBottomTabIdList) {
                Intrinsics.checkNotNullParameter(oldTopTabIdList, "oldTopTabIdList");
                Intrinsics.checkNotNullParameter(oldBottomTabIdList, "oldBottomTabIdList");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.LIZ);
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1095110eUk) it.next()).LIZ(oldTopTabIdList, oldBottomTabIdList);
                }
            }
        };
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        LJ(curUserId);
    }

    @JvmStatic
    public static final void LIZ(MultiTabChangeEvent updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        ((ArrayList) LIZ).add(updateListener);
    }

    @JvmStatic
    public static final void LJI(MultiTabChangeEvent updateListener) {
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        ((ArrayList) LIZ).remove(updateListener);
    }

    @Deprecated(message = "废弃，对新增Tab不再适用")
    public static String LIZJ(String tabId) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        TabsPage tabsPage = (TabsPage) ((LinkedHashMap) C2208421BOr.LIZ).get(tabId);
        if (tabsPage == null || (enterFrom = tabsPage.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    @Deprecated(message = "废弃，对新增Tab不再适用")
    public static String LIZLLL(String tabId) {
        String title;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        TabsPage tabsPage = (TabsPage) ((LinkedHashMap) C2208421BOr.LIZ).get(tabId);
        if (tabsPage == null || (title = tabsPage.getTitle()) == null) {
            return "";
        }
        return title;
    }

    @Deprecated(message = "废弃")
    @JvmStatic
    public static final C2208411BOq LIZIZ(String str) {
        String str2;
        String strLIZ;
        Map<String, TabsPage> map = C2208421BOr.LIZ;
        String str3 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        TabsPage tabsPage = (TabsPage) ((LinkedHashMap) map).get(str2);
        if (tabsPage != null) {
            return new C2208411BOq(tabsPage);
        }
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        C2208231BNy c2208231BNyLJIIJJI = C2208461BOv.LIZIZ().LJIIJJI(str);
        if (c2208231BNyLJIIJJI != null) {
            C20191813sn c20191813snLIZ = C2208701BPt.LIZ(str);
            String strLIZ2 = c2208231BNyLJIIJJI.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = str;
            }
            c2208231BNyLJIIJJI.LJI(strLIZ2);
            Intrinsics.checkNotNull(str);
            String strLJ = c2208231BNyLJIIJJI.LJ();
            if (strLJ != null) {
                str3 = strLJ;
            }
            C2208691BPs.LIZ.getClass();
            int iLIZIZ = C2208691BPs.LIZIZ(str);
            if (c20191813snLIZ == null || (strLIZ = c20191813snLIZ.LJ) == null) {
                strLIZ = c2208231BNyLJIIJJI.LIZ();
                Intrinsics.checkNotNull(strLIZ);
            }
            String strLIZ3 = c2208231BNyLJIIJJI.LIZ();
            Intrinsics.checkNotNull(strLIZ3);
            return new C2208411BOq(str, str3, iLIZIZ, strLIZ, strLIZ3);
        }
        return new C2208411BOq(TabsPage.HOMEPAGE_HOT);
    }

    public static void LJ(String str) {
        LuckyDogSDK.setUserId(str, AccountProxyService.userService().getCurSecUserId());
        C2208291BOe c2208291BOe = null;
        if (LJ != null) {
            C2208291BOe c2208291BOe2 = LJ;
            if (c2208291BOe2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentUserMultiConfigDataHolder");
                c2208291BOe2 = null;
            }
            c2208291BOe2.LIZ = null;
            c2208291BOe2.LIZIZ = null;
        }
        LJ = new C2208291BOe(str);
        C2208291BOe c2208291BOe3 = LJ;
        if (c2208291BOe3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentUserMultiConfigDataHolder");
            c2208291BOe3 = null;
        }
        C1360110lOA listener = LIZJ;
        c2208291BOe3.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        c2208291BOe3.LIZ = listener;
        C2208291BOe c2208291BOe4 = LJ;
        if (c2208291BOe4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentUserMultiConfigDataHolder");
        } else {
            c2208291BOe = c2208291BOe4;
        }
        C1095330eV6 listener2 = LIZLLL;
        c2208291BOe.getClass();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        c2208291BOe.LIZIZ = listener2;
        ((ArrayList) LIZ).add(new C1360100lO9() { // from class: X.1BOs
            @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
            public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen params) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(params, "params");
                C14YO.LIZ.LIZ();
            }
        });
    }

    public static void LJFF(List list, MultiTabChangeEvent.Reason reason, C781740Uen params, String str, List list2, int i) {
        boolean z;
        List listLIZ;
        String str2;
        InterfaceC1095110eUk interfaceC1095110eUk;
        List<C1BOZ> arrayList;
        boolean z2;
        boolean z3;
        Object next;
        List<C2208391BOo> list3;
        Object obj = null;
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            list2 = null;
        }
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z4 = true;
        LJFF = true;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange, list = ");
        sb.append(list);
        sb.append(", reason: ");
        sb.append(reason);
        c1btg.LIZLLL("MultiTabsConfigManager", StringBuilderCache.release(sb));
        if (str != null) {
            LJ(str);
            C14YO.LIZ.LIZ();
        }
        if (LJ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("currentUserMultiConfigDataHolder ");
            C2208291BOe c2208291BOe = LJ;
            if (c2208291BOe == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentUserMultiConfigDataHolder");
                c2208291BOe = null;
            }
            sb2.append(c2208291BOe);
            String strRelease = StringBuilderCache.release(sb2);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                PLog.LJFF("MultiTabsConfigManager", strRelease);
            }
            BootHomeStyleService.LIZ.getClass();
            if (BootHomeStyleService.Companion.LIZ().LIZLLL("bottom_tab")) {
                BootHomeStyleService.Companion.LIZ().LJII("bottom_tab", "tab_hot_switch");
            }
            if (BootHomeStyleService.Companion.LIZ().LIZLLL("top_tab")) {
                BootHomeStyleService.Companion.LIZ().LJII("top_tab", "tab_hot_switch");
            }
            C2208291BOe c2208291BOe2 = LJ;
            if (c2208291BOe2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentUserMultiConfigDataHolder");
                c2208291BOe2 = null;
            }
            c2208291BOe2.getClass();
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            c2208291BOe2.LIZJ = C2208461BOv.LIZIZ().LJFF();
            List<C1BOY> tabs = C2208291BOe.LIZ(list);
            if (list2 == null) {
                listLIZ = null;
            } else {
                listLIZ = C2208291BOe.LIZ(list2);
            }
            if (reason == MultiTabChangeEvent.Reason.MAIN_TOP_BOTTOM_REPLACE) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C2208401BOp) next).LIZ, "homepage_home")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C2208401BOp c2208401BOp = (C2208401BOp) next;
                if (c2208401BOp != null && (list3 = c2208401BOp.LIZLLL) != null) {
                    for (C2208391BOo c2208391BOo : list3) {
                        if (c2208391BOo.LJ) {
                            str2 = c2208391BOo.LIZ;
                            break;
                        }
                    }
                    str2 = null;
                } else {
                    str2 = null;
                }
            } else {
                str2 = null;
            }
            C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
            List<String> listLIZLLL = C2208461BOv.LIZIZ().LIZLLL();
            List<String> listLIZJ = C2208461BOv.LIZIZ().LIZJ();
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            C2208461BOv.LJIIIZ.incrementAndGet();
            C14YO.LIZ.LIZ();
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId == null) {
                curUserId = "0";
            }
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onChange, uid ");
            sb3.append(curUserId);
            sb3.append(", showingTabs: ");
            sb3.append(tabs);
            c806920VeJ.LIZLLL("HomeTabDataSource", StringBuilderCache.release(sb3));
            if (C1BOT.LIZLLL(reason)) {
                if (reason != MultiTabChangeEvent.Reason.MAIN_TAB_CONFIG && reason != MultiTabChangeEvent.Reason.MAIN_TAB_PIN_TOP) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (reason != MultiTabChangeEvent.Reason.MAIN_BOTTOM_TAB_CONFIG && reason != MultiTabChangeEvent.Reason.MAIN_TOP_BOTTOM_REPLACE) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                C2208331BOi.LJI(curUserId, new C2208301BOf(0L, Boolean.valueOf(z2), Boolean.valueOf(z3), str2, tabs, null, null, listLIZ, CollectionsKt__CollectionsKt.mutableListOf(reason.getReason())));
            } else if (reason == MultiTabChangeEvent.Reason.HOT_SWITCH) {
                C2208331BOi.LJI(curUserId, null);
            }
            if (((Number) HotSwitchEditCacheOpt.LIZ.getValue()).intValue() != 1) {
                z4 = false;
            }
            if (z4) {
                ArrayList arrayList2 = (ArrayList) tabs;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((C2208251BOa) next2).LIZ(), "homepage_home")) {
                        obj = next2;
                        break;
                    }
                }
                C1BOY c1boy = (C1BOY) obj;
                if (c1boy == null || (arrayList = c1boy.LIZJ()) == null) {
                    arrayList = new ArrayList<>();
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<T> it3 = arrayList.iterator();
                while (true) {
                    String str3 = "";
                    if (!it3.hasNext()) {
                        break;
                    }
                    String strLIZ = ((C2208251BOa) it3.next()).LIZ();
                    if (strLIZ != null) {
                        str3 = strLIZ;
                    }
                    arrayList3.add(str3);
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tabs, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    String strLIZ2 = ((C2208251BOa) it4.next()).LIZ();
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    arrayList4.add(strLIZ2);
                }
                if (C2208461BOv.LIZIZ() instanceof C1BOW) {
                    InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
                    Intrinsics.checkNotNull(interfaceC2208311BOgLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataSourceServer");
                    ((C1BOW) interfaceC2208311BOgLIZIZ).LJIJJLI(arrayList3, arrayList);
                    InterfaceC2208311BOg interfaceC2208311BOgLIZIZ2 = C2208461BOv.LIZIZ();
                    Intrinsics.checkNotNull(interfaceC2208311BOgLIZIZ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataSourceServer");
                    ((C1BOW) interfaceC2208311BOgLIZIZ2).LJIJJ(arrayList4, tabs);
                }
            } else if (C2208461BOv.LIZIZ() instanceof C1BOW) {
                InterfaceC2208311BOg interfaceC2208311BOgLIZIZ3 = C2208461BOv.LIZIZ();
                Intrinsics.checkNotNull(interfaceC2208311BOgLIZIZ3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataSourceServer");
                ((C1BOW) interfaceC2208311BOgLIZIZ3).LJIJJLI(null, null);
                InterfaceC2208311BOg interfaceC2208311BOgLIZIZ4 = C2208461BOv.LIZIZ();
                Intrinsics.checkNotNull(interfaceC2208311BOgLIZIZ4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.data.HomeTabDataSourceServer");
                ((C1BOW) interfaceC2208311BOgLIZIZ4).LJIJJ(null, null);
            }
            C2208461BOv.LIZIZ().LJIIJ();
            C2208461BOv.LIZIZ().LIZLLL();
            C2208461BOv.LIZIZ().LJIIIZ();
            C2208461BOv.LIZIZ().LIZJ();
            if (C1BOT.LIZLLL(reason)) {
                C1BPH.LIZJ.LJIIIIZZ(new C21293218El("edit_sync", null, null, null, null, null, null, null, null, null, 8190));
            }
            MultiTabChangeEvent multiTabChangeEvent = c2208291BOe2.LIZ;
            if (multiTabChangeEvent != null) {
                multiTabChangeEvent.LIZ(reason, params);
            }
            if (reason == MultiTabChangeEvent.Reason.MAIN_TOP_BOTTOM_REPLACE && (interfaceC1095110eUk = c2208291BOe2.LIZIZ) != null) {
                interfaceC1095110eUk.LIZ(listLIZLLL, listLIZJ);
            }
            z = false;
        } else {
            z = false;
        }
        LJFF = z;
    }
}
