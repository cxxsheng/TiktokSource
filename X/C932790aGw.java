package X;

import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabTimeRefreshViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceLancet;
import com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceTask;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveKmpPerformanceSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.NewLiveChannelRefreshSetting;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932790aGw {
    public LiveTabSkylightEnvironment LIZ;
    public C932730aGq LIZIZ;
    public C932840aH1 LIZJ;
    public final HashSet<InterfaceC932830aH0> LIZLLL = new HashSet<>();
    public final C932860aH3 LJ = (C932860aH3) LiveKmpPerformanceSetting.LIZIZ.getValue();
    public boolean LJFF;
    public int LJI;

    public final LiveTabSkylightEnvironment LIZIZ() {
        LiveTabSkylightEnvironment liveTabSkylightEnvironmentLIZ = this.LIZ;
        if (liveTabSkylightEnvironmentLIZ == null) {
            synchronized (this) {
                liveTabSkylightEnvironmentLIZ = this.LIZ;
                if (liveTabSkylightEnvironmentLIZ == null) {
                    liveTabSkylightEnvironmentLIZ = LIZ();
                    this.LIZ = liveTabSkylightEnvironmentLIZ;
                }
            }
        }
        return liveTabSkylightEnvironmentLIZ;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0EvZ] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0EvP, X.0aGx] */
    public final synchronized LiveTabSkylightEnvironment LIZ() {
        LiveTabSkylightEnvironment liveTabSkylightEnvironment;
        liveTabSkylightEnvironment = new LiveTabSkylightEnvironment();
        liveTabSkylightEnvironment.LJFF = "00000000";
        liveTabSkylightEnvironment.LJI = ((C932780aGv) NewLiveChannelRefreshSetting.LIZIZ.getValue()).LIZIZ() * 1000;
        liveTabSkylightEnvironment.LJIIIZ = this.LJ.LIZLLL();
        if (this.LJ.LIZJ()) {
            liveTabSkylightEnvironment.LJII = true;
        }
        liveTabSkylightEnvironment.LIZJ = new InterfaceC384440EvX() { // from class: X.0aGz
            @Override // X.InterfaceC384440EvX
            public final void LJI(List tabs) {
                Intrinsics.checkNotNullParameter(tabs, "tabs");
            }

            @Override // X.InterfaceC384440EvX
            public final void LIZ() {
                Iterator<InterfaceC932830aH0> it = this.LIZ.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }

            @Override // X.InterfaceC384440EvX
            public final void LJFF() {
                Iterator<InterfaceC932830aH0> it = this.LIZ.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
            }

            @Override // X.InterfaceC384440EvX
            public final void LIZIZ(KMPTabUIInfo tabInfo) {
                Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
                Iterator<InterfaceC932830aH0> it = this.LIZ.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(tabInfo);
                }
            }

            @Override // X.InterfaceC384440EvX
            public final void LIZJ(int i) {
                Iterator<InterfaceC932830aH0> it = this.LIZ.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(i);
                }
            }

            @Override // X.InterfaceC384440EvX
            public final void LJ(int i) {
                Iterator<InterfaceC932830aH0> it = this.LIZ.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LJ(i);
                }
            }
        };
        ?? r2 = new InterfaceC384360EvP() { // from class: X.0aGx
            @Override // X.InterfaceC384360EvP
            public final int LJFF() {
                String str = C932210aG0.LIZ;
                return C932210aG0.LJIIIZ.LIZ;
            }

            @Override // X.InterfaceC384360EvP
            public final boolean LIZIZ() {
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 != null) {
                    return c932840aH1.LJFF();
                }
                return false;
            }

            @Override // X.InterfaceC384360EvP
            public final boolean LIZJ() {
                C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                if (c855730Xaq == null || c855730Xaq.LIZ(0, "key_view_live_history_permission") != 1) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC384360EvP
            public final Map<String, String> getRequestParams() {
                Map<String, String> mapLIZIZ;
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 == null || (mapLIZIZ = c932840aH1.LIZIZ()) == null) {
                    return new LinkedHashMap();
                }
                return mapLIZIZ;
            }

            @Override // X.InterfaceC384360EvP
            public final void LIZ(boolean z) {
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 != null) {
                    c932840aH1.LJII(z);
                }
            }

            @Override // X.InterfaceC384360EvP
            public final void LIZLLL(C928820aAX enterParams) {
                Intrinsics.checkNotNullParameter(enterParams, "enterParams");
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 != null) {
                    c932840aH1.LIZ(enterParams);
                }
            }

            @Override // X.InterfaceC384360EvP
            public final void LJ(boolean z) {
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 != null) {
                    c932840aH1.LJI(z);
                }
            }

            public final void LJI(C384460EvZ listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.LIZIZ = listener;
            }
        };
        liveTabSkylightEnvironment.LIZIZ = r2;
        ISkylightViewModel iSkylightViewModel = liveTabSkylightEnvironment.LJIIJ;
        Intrinsics.checkNotNull(iSkylightViewModel, "null cannot be cast to non-null type com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel");
        final LiveTabSkylightViewModel liveTabSkylightViewModel = (LiveTabSkylightViewModel) iSkylightViewModel;
        liveTabSkylightViewModel.getClass();
        r2.LJI(new C932730aGq() { // from class: X.0EvZ
            public Boolean LIZ = Boolean.FALSE;
            public Boolean LIZIZ;

            @Override // X.C932730aGq
            public final void LIZJ() {
                LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel = liveTabSkylightViewModel.LJII;
                liveTabTimeRefreshViewModel.a.getClass();
                LiveTabSkylightViewModel.LJIILL("restart timer refresh");
                liveTabTimeRefreshViewModel.Yk1();
                liveTabTimeRefreshViewModel.al1();
            }

            @Override // X.C932730aGq
            public final void LIZ() {
                InterfaceC384360EvP interfaceC384360EvP;
                LiveTabSkylightViewModel liveTabSkylightViewModel2 = liveTabSkylightViewModel;
                C384210EvA c384210EvA = liveTabSkylightViewModel2.LJIILJJIL;
                if (c384210EvA != null) {
                    liveTabSkylightViewModel2.LJIILJJIL(c384210EvA.LIZ, c384210EvA.LIZIZ);
                    C370440EXn.LIZJ("LiveTabRevisitLoadStrategyManager", "首帧完成，分发复访区数据");
                }
                LiveTabSkylightViewModel liveTabSkylightViewModel3 = liveTabSkylightViewModel;
                liveTabSkylightViewModel3.LJIILJJIL = null;
                LiveTabSkylightEnvironment liveTabSkylightEnvironment2 = liveTabSkylightViewModel3.LIZIZ.LIZIZ;
                if (liveTabSkylightEnvironment2 != null && (interfaceC384360EvP = liveTabSkylightEnvironment2.LIZIZ) != null) {
                    interfaceC384360EvP.LIZ(false);
                }
            }

            @Override // X.C932730aGq
            public final void LJFF() {
                Iterator it = ((ArrayList) liveTabSkylightViewModel.LJIILIIL).iterator();
                while (it.hasNext()) {
                    ((AbstractC384490Evc) it.next()).LIZLLL();
                }
                LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel = liveTabSkylightViewModel.LJII;
                if (liveTabTimeRefreshViewModel.g) {
                    liveTabTimeRefreshViewModel.g = false;
                    return;
                }
                liveTabTimeRefreshViewModel.Zk1();
                liveTabSkylightViewModel.getClass();
                C370440EXn.LIZJ("kmp_skylight", "onResume, onPageInvisible");
            }

            @Override // X.C932730aGq
            public final void LJI() {
                Iterator it = ((ArrayList) liveTabSkylightViewModel.LJIILIIL).iterator();
                while (it.hasNext()) {
                    ((AbstractC384490Evc) it.next()).LJFF();
                }
                LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel = liveTabSkylightViewModel.LJII;
                liveTabTimeRefreshViewModel.h = false;
                liveTabTimeRefreshViewModel.e = C1F8P.LIZ().LIZIZ();
                liveTabTimeRefreshViewModel.Yk1();
                liveTabSkylightViewModel.getClass();
                C370440EXn.LIZJ("kmp_skylight", "activity stop, onPageInvisible");
            }

            @Override // X.C932730aGq
            public final void LJII() {
                C384140Ev3 c384140Ev3 = C384140Ev3.LIZIZ;
                c384140Ev3.getClass();
                c384140Ev3.LIZ.clear();
                Iterator it = ((ArrayList) liveTabSkylightViewModel.LJIILIIL).iterator();
                while (it.hasNext()) {
                    ((AbstractC384490Evc) it.next()).LIZJ();
                }
            }

            @Override // X.C932730aGq
            public final void LIZIZ(boolean z) {
                if (Intrinsics.areEqual(Boolean.valueOf(z), this.LIZIZ)) {
                    return;
                }
                this.LIZIZ = Boolean.valueOf(z);
                C384470Eva c384470Eva = liveTabSkylightViewModel.LIZIZ;
                boolean z2 = !z;
                if (z2 != c384470Eva.LIZJ.getValue().booleanValue() && c384470Eva.LJFF) {
                    c384470Eva.LIZJ.setValue(Boolean.valueOf(z2));
                }
                String str = c384470Eva.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set fold value: ");
                sb.append(z);
                C370440EXn.LIZ(str, StringBuilderCache.release(sb));
                c384470Eva.LJ.setValue(Boolean.valueOf(z));
                LiveTabSkylightViewModel liveTabSkylightViewModel2 = liveTabSkylightViewModel;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("listener fold change: ");
                sb2.append(z);
                String strRelease = StringBuilderCache.release(sb2);
                liveTabSkylightViewModel2.getClass();
                LiveTabSkylightViewModel.LJIILL(strRelease);
            }

            @Override // X.C932730aGq
            public final void LIZLLL(C384480Evb params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String enterMethod = params.LIZ;
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                KMPLiveTabMobHelper.LIZ = enterMethod;
                String guideScene = params.LIZIZ;
                Intrinsics.checkNotNullParameter(guideScene, "guideScene");
                KMPLiveTabMobHelper.LIZIZ = guideScene;
                String guideType = params.LIZJ;
                Intrinsics.checkNotNullParameter(guideType, "guideType");
                KMPLiveTabMobHelper.LIZJ = guideType;
                String guideContent = params.LIZLLL;
                Intrinsics.checkNotNullParameter(guideContent, "guideContent");
                KMPLiveTabMobHelper.LIZLLL = guideContent;
                String preEnterFrom = params.LJ;
                Intrinsics.checkNotNullParameter(preEnterFrom, "preEnterFrom");
                KMPLiveTabMobHelper.LJ = preEnterFrom;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SkyLightMobCoreParams: ");
                sb.append(params);
                C370440EXn.LIZ("onMobParamsReady", StringBuilderCache.release(sb));
            }

            @Override // X.C932730aGq
            public final void LJ(boolean z) {
                if (Intrinsics.areEqual(Boolean.valueOf(z), this.LIZ)) {
                    return;
                }
                LiveTabSkylightViewModel liveTabSkylightViewModel2 = liveTabSkylightViewModel;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("listener page visible change: ");
                sb.append(z);
                String strRelease = StringBuilderCache.release(sb);
                liveTabSkylightViewModel2.getClass();
                LiveTabSkylightViewModel.LJIILL(strRelease);
                this.LIZ = Boolean.valueOf(z);
                if (z) {
                    liveTabSkylightViewModel.LJII.Zk1();
                } else {
                    LiveTabTimeRefreshViewModel liveTabTimeRefreshViewModel = liveTabSkylightViewModel.LJII;
                    liveTabTimeRefreshViewModel.h = false;
                    liveTabTimeRefreshViewModel.e = C1F8P.LIZ().LIZIZ();
                    liveTabTimeRefreshViewModel.Yk1();
                }
                liveTabSkylightViewModel.LIZIZ.LIZ(z);
                Iterator it = ((ArrayList) liveTabSkylightViewModel.LJIILIIL).iterator();
                while (it.hasNext()) {
                    ((AbstractC384490Evc) it.next()).LJ(z);
                }
            }
        });
        liveTabSkylightEnvironment.LIZLLL = new InterfaceC384220EvB() { // from class: X.0aGy
            @Override // X.InterfaceC384220EvB
            public final void onRefresh() {
                C932790aGw c932790aGw = this.LIZ;
                if (!c932790aGw.LJFF && c932790aGw.LJ.LIZ()) {
                    ByteKmpPerformanceLancet.enableFetchMeasureData = new ByteKmpPerformanceTask(false, new ByteKmpPerformanceTask.OnEventListener() { // from class: X.0aH4
                        @Override // com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceTask.OnEventListener
                        public final void onEvent(long j) {
                            C933550aIA.LIZ.getClass();
                            if (C933550aIA.LJJIZ <= 0) {
                                C933550aIA.LJJIZ = j;
                            }
                        }
                    });
                    ByteKmpPerformanceLancet.enableRecomposeCost = new ByteKmpPerformanceTask(false, new ByteKmpPerformanceTask.OnEventListener() { // from class: X.0aH5
                        @Override // com.ss.android.ugc.aweme.lancet.ByteKmpPerformanceTask.OnEventListener
                        public final void onEvent(long j) {
                            C933550aIA.LIZ.getClass();
                            if (C933550aIA.LJJJ <= 0) {
                                C933550aIA.LJJJ = j;
                            }
                        }
                    });
                    this.LIZ.LJFF = true;
                }
            }

            @Override // X.InterfaceC384220EvB
            public final void LIZLLL(C2005307ma info) {
                Intrinsics.checkNotNullParameter(info, "info");
                Iterator<InterfaceC932830aH0> it = this.LIZ.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(info);
                }
            }

            @Override // X.InterfaceC384220EvB
            public final void onFailed(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                Iterator<InterfaceC932830aH0> it = this.LIZ.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LJI(message);
                }
            }

            @Override // X.InterfaceC384220EvB
            public final void LJ(C384240EvD skylightData) {
                Intrinsics.checkNotNullParameter(skylightData, "skylightData");
                C932790aGw c932790aGw = this.LIZ;
                c932790aGw.LJI = skylightData.LIZ;
                Iterator<InterfaceC932830aH0> it = c932790aGw.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LJII(skylightData);
                }
            }
        };
        liveTabSkylightEnvironment.LJ = new InterfaceC384890EwG() { // from class: X.0aH2
            @Override // X.InterfaceC384890EwG
            public final void LIZ(long j) {
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 != null) {
                    c932840aH1.LIZJ();
                }
            }

            @Override // X.InterfaceC384890EwG
            public final void LIZIZ(long j) {
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 != null) {
                    c932840aH1.LIZLLL();
                }
            }

            @Override // X.InterfaceC384890EwG
            public final void LIZJ(long j) {
                C932840aH1 c932840aH1 = this.LIZ.LIZJ;
                if (c932840aH1 != null) {
                    c932840aH1.LJ();
                }
            }
        };
        return liveTabSkylightEnvironment;
    }
}
