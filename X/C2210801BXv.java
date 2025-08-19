package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210801BXv {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final Map<String, LottieTask> LIZIZ;
    public final Map<String, LottieTask> LIZJ;
    public final C2210831BXy LIZLLL;

    public final void LIZJ() {
        Iterator it = ((LinkedHashMap) this.LIZJ).keySet().iterator();
        while (it.hasNext()) {
            LJ((String) it.next(), this.LIZJ);
        }
        Iterator it2 = ((LinkedHashMap) this.LIZIZ).keySet().iterator();
        while (it2.hasNext()) {
            LJ((String) it2.next(), this.LIZIZ);
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.zM0(this.LIZLLL, this.LIZ);
        }
    }

    public final LottieTask LIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return (LottieTask) ((LinkedHashMap) this.LIZJ).get(tabId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0i7b, X.1BXy] */
    public C2210801BXv(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        this.LIZ = parentTabId;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        ?? r1 = new InterfaceC1234520i7b() { // from class: X.1BXy
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                C1BXY homeTabPzAbility;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                LottieTask lottieTask = (LottieTask) ((LinkedHashMap) this.a.LIZJ).get(tabId);
                if (lottieTask != null && lottieTask.LIZLLL != 3 && (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                    homeTabPzAbility.jk0(lottieTask.LIZ);
                }
            }
        };
        this.LIZLLL = r1;
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != 0) {
            mPFTabChangeAbility.yV(r1, parentTabId);
        }
    }

    public final void LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        LottieTask lottieTask = (LottieTask) ((LinkedHashMap) this.LIZIZ).get(tabId);
        if (lottieTask != null) {
            if (lottieTask.LIZLLL == 1) {
                lottieTask.LIZ("hide");
            }
            LJ(tabId, this.LIZIZ);
        }
        LottieTask lottieTaskLIZ = LIZ(tabId);
        if (lottieTaskLIZ != null) {
            if (lottieTaskLIZ.LIZLLL != 3) {
                lottieTaskLIZ.LJ = 2;
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility != null) {
                    homeTabPzAbility.F90(lottieTaskLIZ.LIZ);
                }
            }
            LJ(tabId, this.LIZJ);
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideLottie: ");
            sb.append(tabId);
            c1buj.LIZLLL("TabLottieTaskManager", StringBuilderCache.release(sb));
        }
    }

    public final void LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTabDestroy:");
        sb.append(tabId);
        c1buj.LJIIIIZZ("TabLottieTaskManager", StringBuilderCache.release(sb));
        LottieTask lottieTask = (LottieTask) ((LinkedHashMap) this.LIZIZ).get(tabId);
        if (lottieTask != null) {
            if (lottieTask.LIZLLL == 1) {
                lottieTask.LIZ("cur_tab_destroy");
            }
            LJ(tabId, this.LIZIZ);
        }
        LottieTask lottieTask2 = (LottieTask) ((LinkedHashMap) this.LIZJ).get(tabId);
        if (lottieTask2 != null && lottieTask2.LJ == 1 && lottieTask2.LIZLLL != 3) {
            lottieTask2.LJ = 2;
            C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
            if (homeTabPzAbility != null) {
                homeTabPzAbility.F90(lottieTask2.LIZ);
            }
        }
        LJ(tabId, this.LIZJ);
    }

    public static void LJ(String str, Map map) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        linkedHashMap.get(str);
        linkedHashMap.put(str, null);
    }

    public final void LJFF(String tabId, LottieTask lottieTask) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(((LinkedHashMap) this.LIZIZ).get(tabId), lottieTask)) {
            LJ(tabId, this.LIZIZ);
        }
    }

    public final void LJI(String tabId, LottieTask lottieTask) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (lottieTask == null) {
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLottieTask ");
        sb.append(tabId);
        sb.append(", ");
        sb.append(lottieTask.LIZIZ);
        c1buj.LIZLLL("TabLottieTaskManager", StringBuilderCache.release(sb));
        if (lottieTask.LIZLLL != 3) {
            LJ(tabId, this.LIZJ);
            this.LIZJ.put(tabId, lottieTask);
            if (lottieTask.LIZLLL != 3) {
                lottieTask.LJ = 1;
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility != null) {
                    homeTabPzAbility.M00(lottieTask.LIZ, lottieTask.LIZIZ, lottieTask.LIZJ);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showLottieTask but task is invalidate.tabid:");
        sb2.append(tabId);
        sb2.append(" cid:");
        sb2.append(lottieTask.LIZIZ);
        c1buj.LJIIIIZZ("TabLottieTaskManager", StringBuilderCache.release(sb2));
    }

    public final void LJII(String tabId, LottieTask lottieTask, InterfaceC2210841BXz callback) {
        LottieTask lottieTask2;
        LottieTask lottieTask3;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (lottieTask == null) {
            callback.onResult(true);
            return;
        }
        if (((LinkedHashMap) this.LIZIZ).get(tabId) != null && (lottieTask2 = (LottieTask) ((LinkedHashMap) this.LIZIZ).get(tabId)) != null && lottieTask2.LIZLLL == 1 && (lottieTask3 = (LottieTask) ((LinkedHashMap) this.LIZIZ).get(tabId)) != null) {
            lottieTask3.LIZ("new_req");
        }
        LJ(tabId, this.LIZIZ);
        this.LIZIZ.put(tabId, lottieTask);
        lottieTask.LIZIZ(callback);
    }
}
