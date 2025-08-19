package X;

import Y.AObjectS166S0100000_29;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieConfigManager;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieTask;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307581FEb implements InterfaceC415110G9i {
    public final String LIZ;
    public final ConcurrentHashMap<String, TabLottieTask> LIZIZ;
    public final ConcurrentHashMap<String, TabLottieTask> LIZJ;
    public final AbstractC21647719h2 LIZLLL;
    public final C2307591FEc LJ;
    public boolean LJFF;

    @Override // X.InterfaceC415110G9i
    public final void LIZ() {
        TabLottieScope.LIZ("onRequestFinished");
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        ConcurrentHashMap<String, TabLottieTask> concurrentHashMap = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, TabLottieTask> entry : concurrentHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().LIZ(), C18FE.LIZ)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            TabLottieTask tabLottieTask = this.LIZIZ.get(it.next());
            if (tabLottieTask != null) {
                tabLottieTask.LIZLLL(false);
            }
        }
    }

    @Override // X.InterfaceC415110G9i
    public final void LIZIZ() {
        TabLottieScope.LIZ("onLottieConfigUpdate");
        ConcurrentHashMap<String, TabLottieTask> concurrentHashMap = this.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, TabLottieTask> entry : concurrentHashMap.entrySet()) {
            C807102yo c807102yo = HomeTabLottieConfigManager.LIZ;
            if (true ^ HomeTabLottieConfigManager.LIZLLL(entry.getValue().LIZIZ, false)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            LJ(5, (String) it.next(), true);
        }
    }

    public final void LJI() {
        Set<String> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            Intrinsics.checkNotNull(str);
            LIZJ(str, "fragment_destroy");
        }
        Set<String> setKeySet2 = this.LIZJ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        for (String str2 : setKeySet2) {
            Intrinsics.checkNotNull(str2);
            LJ(7, str2, false);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.zM0(this.LJ, this.LIZ);
        }
    }

    public final void LJII() {
        ConcurrentHashMap<String, TabLottieTask> concurrentHashMap = this.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, TabLottieTask> entry : concurrentHashMap.entrySet()) {
            C807102yo c807102yo = HomeTabLottieConfigManager.LIZ;
            if (true ^ HomeTabLottieConfigManager.LIZLLL(entry.getValue().LIZIZ, true)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            LJ(5, (String) it.next(), true);
        }
    }

    public final void LJIIIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        TabLottieTask tabLottieTask = this.LIZJ.get(tabId);
        if (tabLottieTask != null && (tabLottieTask.LIZ() instanceof C18FD)) {
            tabLottieTask.LJII.set(C18FC.LIZ);
            Lazy lazy = TabLottieScope.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tabLottieTask.LIZIZ);
            sb.append(" onShow");
            TabLottieScope.LIZ(StringBuilderCache.release(sb));
            HomeTabLottieMobHelper.LIZ(tabLottieTask.LIZIZ, "harm", tabLottieTask.LIZ, tabLottieTask.LIZIZ(), HomeTabLottieMobHelper.LottieError.SUCCESS);
        }
    }

    public final void LJFF(int i, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        LIZJ(tabId, "hide");
        LJ(i, tabId, false);
    }

    public final void LIZJ(String str, String str2) {
        TabLottieTask tabLottieTask = this.LIZIZ.get(str);
        if (tabLottieTask != null) {
            tabLottieTask.LJ(str2);
        }
        this.LIZIZ.remove(str);
    }

    public final void LIZLLL(TabLottieTask tabLottieTask, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (tabLottieTask != null && !Intrinsics.areEqual(this.LIZJ.get(tabId), tabLottieTask)) {
            LJ(3, tabId, false);
            this.LIZJ.put(tabId, tabLottieTask);
        }
    }

    public final void LJIIIIZZ(TabLottieTask tabLottieTask, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(this.LIZIZ.get(tabId), tabLottieTask)) {
            this.LIZIZ.remove(tabId);
        }
    }

    public final void LJIIJ(TabLottieTask task, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(task, "task");
        TabLottieTask tabLottieTask = this.LIZIZ.get(tabId);
        if (tabLottieTask != null) {
            tabLottieTask.LJ("new_req");
        }
        this.LIZIZ.put(tabId, task);
        task.LIZLLL(!this.LJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0i7b, X.1FEc] */
    public C2307581FEb(String parentTabId, FragmentActivity context) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = parentTabId;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new ConcurrentHashMap<>();
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(context);
        this.LIZLLL = abstractC21647719h2LIZ;
        ?? r2 = new InterfaceC1234520i7b() { // from class: X.1FEc
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                C1BXY homeTabPzAbility;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                TabLottieTask tabLottieTask = this.a.LIZJ.get(tabId);
                if (tabLottieTask != null && (tabLottieTask.LIZ() instanceof C18FC)) {
                    if (tabLottieTask.LJ && (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                        homeTabPzAbility.jk0(tabLottieTask.LIZ);
                    }
                    Lazy lazy = TabLottieScope.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(tabLottieTask.LIZIZ);
                    sb.append(" onConsume");
                    TabLottieScope.LIZ(StringBuilderCache.release(sb));
                }
            }
        };
        this.LJ = r2;
        AObjectS166S0100000_29 aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 145);
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != 0) {
            mPFTabChangeAbility.yV(r2, parentTabId);
        }
        HomeTabLottieConfigManager.LIZ(this);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        abstractC21647719h2LIZ.ul1(context, aObjectS166S0100000_29);
    }

    public final void LJ(int i, String str, boolean z) {
        C1BXY homeTabPzAbility;
        Function0<Unit> function0;
        HomeTabLottieMobHelper.LottieError failedReason;
        TabLottieTask tabLottieTask = this.LIZJ.get(str);
        if (tabLottieTask != null) {
            if (i < 0) {
                if (i != -2) {
                    if (i != -1) {
                        failedReason = HomeTabLottieMobHelper.LottieError.UNKNOWN;
                    } else {
                        failedReason = HomeTabLottieMobHelper.LottieError.PLAY_FAILED;
                    }
                } else {
                    failedReason = HomeTabLottieMobHelper.LottieError.SET_URL_FAILED;
                }
                Intrinsics.checkNotNullParameter(failedReason, "failedReason");
                if ((tabLottieTask.LIZ() instanceof C18FD) || (tabLottieTask.LIZ() instanceof C18FC)) {
                    AtomicReference<C18F9> atomicReference = tabLottieTask.LJII;
                    final String errorDesc = failedReason.getErrorDesc();
                    atomicReference.set(new C18F9(errorDesc) { // from class: X.18F4
                        public final String LIZ;

                        public final int hashCode() {
                            return Objects.hash(this.LIZ);
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("TabLottieTask$State$PlayFailed:%s", this.LIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(errorDesc, "reason");
                            this.LIZ = errorDesc;
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C18F4)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C18F4) obj).LIZ}, new Object[]{this.LIZ});
                        }
                    });
                    Lazy lazy = TabLottieScope.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(tabLottieTask.LIZIZ);
                    sb.append(" playFailed: ");
                    sb.append(failedReason);
                    TabLottieScope.LIZ(StringBuilderCache.release(sb));
                    HomeTabLottieMobHelper.LIZ(tabLottieTask.LIZIZ, "harm", tabLottieTask.LIZ, tabLottieTask.LIZIZ(), failedReason);
                    tabLottieTask.LIZJ();
                }
            } else if ((tabLottieTask.LIZ() instanceof C18FD) || (tabLottieTask.LIZ() instanceof C18FC)) {
                tabLottieTask.LJII.set(new C18F9() { // from class: X.18F8
                });
                Lazy lazy2 = TabLottieScope.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(tabLottieTask.LIZIZ);
                sb2.append(" onHide");
                TabLottieScope.LIZ(StringBuilderCache.release(sb2));
                if (z && (function0 = tabLottieTask.LJI) != null) {
                    function0.invoke();
                }
                if (tabLottieTask.LJ && (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                    homeTabPzAbility.F90(tabLottieTask.LIZ);
                }
                String lottieId = tabLottieTask.LIZIZ;
                String tabId = tabLottieTask.LIZ;
                String tabPosition = tabLottieTask.LIZIZ();
                Intrinsics.checkNotNullParameter(lottieId, "lottieId");
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("hp_hide_type", i);
                eventMapBuilderNewBuilder.appendParam("hp_lottie_id", lottieId);
                eventMapBuilderNewBuilder.appendParam("hp_lottie_type", "harm");
                eventMapBuilderNewBuilder.appendParam("hp_tab_id", tabId);
                eventMapBuilderNewBuilder.appendParam("hp_tab_position", tabPosition);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_hide_tab_lottie", mapBuilder, "com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper", "com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper", "mobLottieHide", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                TabLottieScope.LIZ("mobLottieHide: params = " + mapBuilder);
                tabLottieTask.LIZJ();
            }
        }
        this.LIZJ.remove(str);
    }
}
