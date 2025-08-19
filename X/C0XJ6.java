package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJ6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XJ6 implements InterfaceC454260Hkr {
    public static boolean LIZLLL;
    public static final C0XJ6 LIZ = new C0XJ6();
    public static final Map<String, C0XJ9> LIZIZ = new LinkedHashMap();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final List<Function1<Boolean, Unit>> LJ = new ArrayList();

    public static void LJFF() {
        C1BQX.LIZIZ.LIZLLL("SideBarSettingManager", "onDestroy");
        Map<String, C0XJ9> map = LIZIZ;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(map);
        ((LinkedHashMap) map).clear();
        Iterator it = mutableMap.values().iterator();
        while (it.hasNext()) {
            ((C0XJ9) it.next()).onDestroy();
        }
        ((LinkedHashMap) LIZIZ).clear();
        LIZJ.clear();
        ((ArrayList) LJ).clear();
        LIZLLL = false;
    }

    public static void LIZLLL(boolean z) {
        Iterator it = ((ArrayList) LJ).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(z));
        }
    }

    @Override // X.InterfaceC454260Hkr
    public final void LIZJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterBusiness businessId:");
        sb.append(businessId);
        c1bqx.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb));
        LIZIZ.remove(businessId);
    }

    public static void LJ(String showPage) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick， showPage:");
        sb.append(showPage);
        c1bqx.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb));
        LIZLLL(false);
        Set<String> set = LIZJ;
        Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(set);
        set.clear();
        for (String businessId : mutableSet) {
            Keva keva = C0XJ7.LIZ;
            Intrinsics.checkNotNullParameter(businessId, "businessId");
            C0XJ7.LIZIZ.remove(businessId);
            C0XJ7.LIZJ.remove(businessId);
            Keva keva2 = C0XJ7.LIZ;
            keva2.erase(C0XJ7.LIZLLL(businessId));
            keva2.erase(C0XJ7.LIZJ(businessId));
            C0XJ9 c0xj9 = (C0XJ9) ((LinkedHashMap) LIZIZ).get(businessId);
            if (c0xj9 != null) {
                c0xj9.LIZ(2);
            }
        }
    }

    public static void LJII(String showPage) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSideBarOpen showPage:");
        sb.append(showPage);
        c1bqx.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb));
        Iterator it = MapsKt__MapsKt.toMutableMap(LIZIZ).values().iterator();
        while (it.hasNext()) {
            ((C0XJ9) it.next()).LIZIZ(showPage);
        }
        for (String str : CollectionsKt___CollectionsKt.toMutableSet(LIZJ)) {
            C0XJ7.LJFF(str);
            C0XJ9 c0xj9 = (C0XJ9) ((LinkedHashMap) LIZIZ).get(str);
            if (c0xj9 != null) {
                c0xj9.LIZLLL(showPage);
            }
        }
        LIZLLL = true;
    }

    public static void LJI(String showPage) {
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSideBarClose showPage:");
        sb.append(showPage);
        c1bqx.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb));
        LIZLLL = false;
        Iterator it = MapsKt__MapsKt.toMutableMap(LIZIZ).values().iterator();
        while (it.hasNext()) {
            ((C0XJ9) it.next()).LIZJ(showPage);
        }
        Iterator<String> it2 = LIZJ.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (!C0XJ7.LIZ(next)) {
                it2.remove();
                C1BQX c1bqx2 = C1BQX.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("businessId:");
                sb2.append(next);
                sb2.append(" dismiss by frequency control");
                c1bqx2.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb2));
                C0XJ9 c0xj9 = (C0XJ9) ((LinkedHashMap) LIZIZ).get(next);
                if (c0xj9 != null) {
                    c0xj9.LIZ(1);
                }
            }
        }
        if (LIZJ.isEmpty()) {
            C1BQX.LIZIZ.LIZLLL("SideBarSettingManager", "showingDots is empty, hide dot");
            LIZLLL(false);
        }
    }

    @Override // X.InterfaceC454260Hkr
    public final void LIZ(String businessId, C0XJ9 component) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(component, "component");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerBusiness businessId:");
        sb.append(businessId);
        c1bqx.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb));
        LIZIZ.put(businessId, component);
    }

    @Override // X.InterfaceC454260Hkr
    public final void LIZIZ(String businessId, boolean z, final C0XJB c0xjb) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRedDot businessId:");
        sb.append(businessId);
        sb.append(", show:");
        sb.append(z);
        c1bqx.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb));
        C0XJB c0xjb2 = new C0XJB() { // from class: X.0XJ8
            @Override // X.C0XJB
            public final void onResult(int i) {
                C1BQX c1bqx2 = C1BQX.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResult res:");
                sb2.append(i);
                c1bqx2.LIZLLL("SideBarSettingManager", StringBuilderCache.release(sb2));
                C0XJB c0xjb3 = c0xjb;
                if (c0xjb3 != null) {
                    c0xjb3.onResult(i);
                }
            }
        };
        if (z) {
            Set<String> set = LIZJ;
            if (set.contains(businessId)) {
                c0xjb2.onResult(0);
                return;
            }
            if (C0XJ7.LIZ(businessId)) {
                set.add(businessId);
                LIZLLL(true);
                c0xjb2.onResult(0);
                if (LIZLLL) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                        strCurrentShowTab = "";
                    }
                    C0XJ7.LJFF(businessId);
                    C0XJ9 c0xj9 = (C0XJ9) ((LinkedHashMap) LIZIZ).get(businessId);
                    if (c0xj9 != null) {
                        c0xj9.LIZLLL(strCurrentShowTab);
                        return;
                    }
                    return;
                }
                return;
            }
            c0xjb2.onResult(1);
            return;
        }
        Set<String> set2 = LIZJ;
        set2.remove(businessId);
        c0xjb2.onResult(0);
        if (set2.isEmpty()) {
            LIZLLL(false);
        }
        C0XJ9 c0xj92 = (C0XJ9) ((LinkedHashMap) LIZIZ).get(businessId);
        if (c0xj92 != null) {
            c0xj92.LIZ(3);
        }
    }
}
