package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.tab.ab.LimitVisibleTabShowBadgeExp;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.settings.LimitVisibleTabShowBadgeSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVN implements C1BVT {
    public final C2207911BMs LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, Map<String, Object>> LIZJ;
    public final Map<String, Integer> LIZLLL;
    public final Map<String, Long> LJ;
    public final Map<String, C1BVR> LJFF;
    public String LJI;
    public C1BXW LJII;
    public C1BWK LJIIIIZZ;

    public static boolean LJIILJJIL() {
        Integer numLJII;
        int iIntValue;
        C1BV7 c1bv7LIZIZ;
        C2309051FJs c2309051FJsLIZJ = C2309041FJr.LIZJ();
        if (!Intrinsics.areEqual(c2309051FJsLIZJ.LIZ(), Boolean.TRUE) || (numLJII = c2309051FJsLIZJ.LJII()) == null || (iIntValue = numLJII.intValue()) <= 0 || (c1bv7LIZIZ = C1BWF.LIZIZ()) == null || c1bv7LIZIZ.LIZ() > C085A.LIZIZ(iIntValue)) {
            return false;
        }
        return true;
    }

    public final void LJIIL() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (Map.Entry entry : ((ConcurrentHashMap) this.LJ).entrySet()) {
            Object key = entry.getKey();
            ((Number) entry.getValue()).longValue();
            ((ConcurrentHashMap) this.LJ).put(key, Long.valueOf(jElapsedRealtime));
        }
    }

    @Override // X.C1BVT
    public final void LJ() {
        int i;
        C1BXC c1bxc;
        boolean zLJIILJJIL = LJIILJJIL();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1BN7 c1bn7 = ((C2207911BMs) next).LJI;
            if (c1bn7 != null) {
                String strTabId = c1bn7.tabId();
                if (zLJIILJJIL) {
                    i = 3;
                } else {
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null && topTabAbility2.isShowOnLast(strTabId)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                if (!C017T.LIZIZ(strTabId) && i > 0 && topTabAbility.getBadgeStyle(strTabId) > 1) {
                    C1BXW c1bxw = this.LJII;
                    if (c1bxw != null) {
                        c1bxw.LJ(i, strTabId);
                    }
                    if ((c1bn7 instanceof C1BXC) && (c1bxc = (C1BXC) c1bn7) != null) {
                        c1bxc.LJIILJJIL(i);
                    }
                }
            }
            i2 = i3;
        }
    }

    @Override // X.C1BVT
    public final C1BVR LIZJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return (C1BVR) ((ConcurrentHashMap) this.LJFF).get(tabId);
    }

    @Override // X.C1BVT
    public final Map<String, Object> LJIIIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return (Map) ((ConcurrentHashMap) this.LIZJ).get(tabId);
    }

    @Override // X.C1BVT
    public final long LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Long l = (Long) ((ConcurrentHashMap) this.LJ).get(tabId);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.C1BVT
    public final int LJII(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Integer num = (Integer) ((ConcurrentHashMap) this.LIZLLL).get(tabId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.C1BVT
    public final String getComponentId(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        String str = (String) ((ConcurrentHashMap) this.LIZIZ).get(tabId);
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1BVN(C2207911BMs rootNode) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        this.LIZ = rootNode;
        this.LIZIZ = new ConcurrentHashMap();
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ConcurrentHashMap();
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new ConcurrentHashMap();
    }

    @Override // X.C1BVT
    public final void LJFF(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((ConcurrentHashMap) this.LIZIZ).remove(tabId);
        ((ConcurrentHashMap) this.LJ).remove(tabId);
        ((ConcurrentHashMap) this.LIZLLL).remove(tabId);
        ((ConcurrentHashMap) this.LIZJ).remove(tabId);
    }

    @Override // X.C1BVT
    public final void LJI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVR c1bvr = (C1BVR) ((ConcurrentHashMap) this.LJFF).get(tabId);
        if (c1bvr == null) {
            return;
        }
        ((ConcurrentHashMap) this.LJFF).put(tabId, C1BVR.LIZ(c1bvr, null, true, null, null, null, null, null, null, null, false, null, null, 8189));
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBadgeInfoUsedStatus: lastBadgeInfo[");
        sb.append(tabId);
        sb.append("] = ");
        sb.append(((ConcurrentHashMap) this.LJFF).get(tabId));
        c1buj.LIZLLL("TopTabBadgeManager", StringBuilderCache.release(sb));
    }

    @Override // X.C1BVT
    public final void LJIIJ(String tabId) {
        Integer num;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVR c1bvr = (C1BVR) ((ConcurrentHashMap) this.LJFF).get(tabId);
        if (c1bvr == null) {
            return;
        }
        Long l = c1bvr.LJFF;
        if (l != null && l.longValue() != 0 && (num = c1bvr.LIZJ) != null && num.intValue() == 2) {
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordBadgeHide: oldBadgeInfo.hideTime = ");
            sb.append(c1bvr.LJFF);
            sb.append(", oldBadgeInfo.badgeState = ");
            sb.append(c1bvr.LIZJ);
            sb.append(", cancel record");
            c1buj.LIZLLL("TopTabBadgeManager", StringBuilderCache.release(sb));
            return;
        }
        ((ConcurrentHashMap) this.LJFF).put(tabId, C1BVR.LIZ(c1bvr, null, false, 2, null, Long.valueOf(SystemClock.elapsedRealtime()), null, null, null, null, false, null, null, 8155));
        C1BUJ c1buj2 = C1BUJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recordBadgeHide: lastBadgeInfo[");
        sb2.append(tabId);
        sb2.append("] = ");
        sb2.append(((ConcurrentHashMap) this.LJFF).get(tabId));
        c1buj2.LIZLLL("TopTabBadgeManager", StringBuilderCache.release(sb2));
    }

    @Override // X.C1BVT
    public final void LJIIIIZZ(Integer num, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVR c1bvr = (C1BVR) ((ConcurrentHashMap) this.LJFF).get(tabId);
        if (c1bvr != null && !Intrinsics.areEqual(c1bvr.LJIIL, num)) {
            ((ConcurrentHashMap) this.LJFF).put(tabId, C1BVR.LIZ(c1bvr, null, false, null, null, null, null, null, null, null, false, null, num, 4095));
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateBadgeBackgroundStyle: lastBadgeInfo[");
            sb.append(tabId);
            sb.append("] = ");
            sb.append(((ConcurrentHashMap) this.LJFF).get(tabId));
            c1buj.LIZLLL("TopTabBadgeManager", StringBuilderCache.release(sb));
        }
    }

    public final int LJIIJJI(String tabId, String componentId) {
        C1BWK c1bwk;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (!LimitVisibleTabShowBadgeExp.LIZ()) {
            return 0;
        }
        C891703Ts c891703Ts = LimitVisibleTabShowBadgeSetting.LIZ;
        ArrayList<String> arrayListLIZ = ((C891703Ts) LimitVisibleTabShowBadgeSetting.LIZIZ.getValue()).LIZ();
        if (arrayListLIZ == null || !arrayListLIZ.contains(tabId) || (c1bwk = this.LJIIIIZZ) == null || c1bwk.LIZIZ(tabId)) {
            return 0;
        }
        Float f = c1bwk.getTabVisiblePercentage().get(tabId);
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        HomepageGuideComponentMobHelper.LIZ.LJ(fFloatValue, componentId, tabId);
        return 3;
    }

    @Override // X.C1BVT
    public final Pair<Integer, Runnable> LIZLLL(String str, String str2, String badgeType, C1791600wc7 c1791600wc7) {
        boolean z;
        Map<String, Double> map;
        Pair pair;
        ITopTabAbility topTabAbility;
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        int i = 0;
        if (c1791600wc7.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return TuplesKt.to(1, null);
        }
        if (C017T.LIZIZ(str)) {
            return TuplesKt.to(0, null);
        }
        if (LJIILJJIL()) {
            return TuplesKt.to(3, null);
        }
        if (C017T.LIZIZ(str) || C017T.LIZJ(badgeType) || (map = C017T.LIZ) == null || map.size() <= 0 || (topTabAbility = EzHomePage.getTopTabAbility()) == null) {
            pair = TuplesKt.to(Boolean.FALSE, null);
        } else {
            double dLIZ = C017T.LIZ(str2);
            Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final C1BN7 c1bn7 = ((C2207911BMs) next).LJI;
                    if (c1bn7 != null) {
                        final String strTabId = c1bn7.tabId();
                        if (!C017T.LIZIZ(strTabId) && ((!Intrinsics.areEqual(strTabId, str) || !Intrinsics.areEqual(this.LJI, str2)) && topTabAbility.getBadgeStyle(strTabId) > 1)) {
                            if (dLIZ < C017T.LIZ(strTabId)) {
                                pair = TuplesKt.to(Boolean.FALSE, new Runnable() { // from class: X.1BW1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1BXC c1bxc;
                                        C1BXW c1bxw = this.a.LJII;
                                        if (c1bxw != null) {
                                            c1bxw.LJ(4, strTabId);
                                        }
                                        C1BN7 c1bn72 = c1bn7;
                                        if ((c1bn72 instanceof C1BXC) && (c1bxc = (C1BXC) c1bn72) != null) {
                                            c1bxc.LJIILJJIL(4);
                                        }
                                    }
                                });
                            } else {
                                pair = TuplesKt.to(Boolean.TRUE, null);
                            }
                        }
                    }
                    i = i2;
                } else {
                    pair = TuplesKt.to(Boolean.FALSE, null);
                    break;
                }
            }
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        Object second = pair.getSecond();
        if (zBooleanValue) {
            return TuplesKt.to(4, null);
        }
        return TuplesKt.to(0, second);
    }

    public final int LJIILIIL(String str, String str2, String badgeType, C1791600wc7 c1791600wc7, boolean z) {
        Map<String, Double> map;
        ITopTabAbility topTabAbility;
        C1BXC c1bxc;
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (c1791600wc7 != null && c1791600wc7.LIZ()) {
            return 1;
        }
        if (C017T.LIZIZ(str)) {
            return 0;
        }
        if (LJIILJJIL()) {
            return 3;
        }
        if (!C017T.LIZIZ(str) && !C017T.LIZJ(badgeType) && (map = C017T.LIZ) != null && map.size() > 0 && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            double dLIZ = C017T.LIZ(str2);
            Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1BN7 c1bn7 = ((C2207911BMs) next).LJI;
                if (c1bn7 != null) {
                    String strTabId = c1bn7.tabId();
                    if (!C017T.LIZIZ(strTabId) && ((!Intrinsics.areEqual(strTabId, str) || !Intrinsics.areEqual(this.LJI, str2)) && topTabAbility.getBadgeStyle(strTabId) > 1)) {
                        if (dLIZ >= C017T.LIZ(strTabId)) {
                            return 4;
                        }
                        if (!z) {
                            C1BXW c1bxw = this.LJII;
                            if (c1bxw != null) {
                                c1bxw.LJ(4, strTabId);
                            }
                            if ((c1bn7 instanceof C1BXC) && (c1bxc = (C1BXC) c1bn7) != null) {
                                c1bxc.LJIILJJIL(4);
                            }
                        }
                    }
                }
                i = i2;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01a5  */
    @Override // X.C1BVT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r35, java.lang.String r36, java.lang.Integer r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, X.C853280XSp r41, int r42, boolean r43, java.lang.Integer r44) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BVN.LIZ(java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, X.0XSp, int, boolean, java.lang.Integer):void");
    }
}
