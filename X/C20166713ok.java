package X;

import O.O;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.ab.TabDotCheckDelayTimeAB;
import com.ss.android.ugc.aweme.homepage.tab.dotcheck.TabDotCheckFetcherManager;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20166713ok implements C03VG, Handler.Callback {
    public final String a;
    public final boolean b;
    public final InterfaceC893003Uf c;
    public String d;
    public long e;
    public final Lazy f;
    public final AtomicInteger g;
    public final C20166813ol h;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    @Override // X.C03VG
    public final void kg() {
        LJI("notifyIMSessionListUnreadChange");
    }

    @Override // X.C03VG
    public final void clear() {
        if (this.b) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.removeBadgeStateListener(this.a, this.h);
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null) {
            return;
        }
        bottomTabAbility.removeBadgeStateListener(this.a, this.h);
    }

    public final int LIZJ() {
        Integer numValueOf;
        if (this.b) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                numValueOf = Integer.valueOf(topTabAbility.getBadgeStyle(this.a));
            } else {
                return 0;
            }
        } else {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                numValueOf = Integer.valueOf(bottomTabAbility.getBadgeStyle(this.a));
            } else {
                return 0;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final boolean LIZLLL() {
        String strRQ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity instanceof AppMonitor.IHomeActivity)) {
            C1AS6 c1as6 = C1AS6.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryCheckTabDot isNotInMain. currentActivity:");
            sb.append(currentActivity);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1as6.getClass();
                PLog.LJFF("TabDotCheckManager", strRelease);
            }
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strRQ = bottomTabAbility.rQ();
        } else {
            strRQ = null;
        }
        if (!Intrinsics.areEqual(strRQ, this.a)) {
            C1AS6 c1as62 = C1AS6.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryCheckTabDot isNotInTab. currentTabId:");
            sb2.append(strRQ);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1as62.getClass();
                PLog.LJFF("TabDotCheckManager", strRelease2);
            }
            return false;
        }
        return true;
    }

    @Override // X.C03VG
    public final void lg(String fromTabId) {
        Intrinsics.checkNotNullParameter(fromTabId, "fromTabId");
        this.d = fromTabId;
        this.e = System.currentTimeMillis();
        this.g.set(1);
        LJI("home_enter_tab");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(int r3) {
        /*
            r2 = this;
            r1 = 1
            if (r3 == r1) goto La
            r0 = 2
            if (r3 == r0) goto Lb
            r0 = 3
            if (r3 == r0) goto La
        L9:
            r1 = 0
        La:
            return r1
        Lb:
            boolean r0 = r2.b
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L9
            java.lang.String r0 = r2.a
            int r0 = r1.getBadgeCount(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L1f:
            if (r0 == 0) goto L9
            int r1 = r0.intValue()
            return r1
        L26:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto L9
            java.lang.String r0 = r2.a
            int r0 = r1.getBadgeCount(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20166713ok.LIZIZ(int):int");
    }

    public final boolean LIZ(Message msg) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1) {
            boolean z = msg.getData().getBoolean("is_in_tab");
            String string = msg.getData().getString("check_from", "default");
            try {
                Intrinsics.checkNotNull(string);
                LJ(string, z);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dotcheck.TabDotCheckManager", "com_ss_android_ugc_aweme_homepage_tab_dotcheck_TabDotCheckManager_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                C1AS6.LIZIZ.LIZ("TabDotCheckManager", "realCheckTabDot error." + this.a + " e:" + thM1869exceptionOrNullimpl);
            }
            return true;
        }
        C1AS6.LIZIZ.LIZLLL("TabDotCheckManager", this.a + " handleMessage default.what " + msg.what);
        return false;
    }

    public final void LJI(String str) {
        if (this.g.get() != 1) {
            C1AS6 c1as6 = C1AS6.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryCheckTabDot return. state:");
            sb.append(this.g.get());
            sb.append(" from:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1as6.getClass();
                PLog.LJFF("TabDotCheckManager", strRelease);
                return;
            }
            return;
        }
        QmiHandler.removeMessages2((Handler) this.f.getValue(), 1);
        boolean zLIZLLL = LIZLLL();
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_in_tab", zLIZLLL);
        bundle.putString("check_from", str);
        messageObtain.setData(bundle);
        ((Handler) this.f.getValue()).sendMessageDelayed(messageObtain, ((Number) TabDotCheckDelayTimeAB.LIZ.getValue()).intValue());
        C1AS6 c1as62 = C1AS6.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryCheckTabDot from:");
        sb2.append(str);
        sb2.append(" isInTab:");
        sb2.append(zLIZLLL);
        c1as62.LIZLLL("TabDotCheckManager", StringBuilderCache.release(sb2));
    }

    public final void LJ(String str, boolean z) {
        int i;
        boolean z2;
        int i2;
        int i3;
        boolean z3;
        AbstractC19912112om abstractC19912112omLIZ = this.c.LIZ(this.a);
        if (abstractC19912112omLIZ == null) {
            C1AS6 c1as6 = C1AS6.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realCheckTabDot error.");
            sb.append(this.a);
            sb.append(" do not register ITabDotCheckFetcher");
            c1as6.LIZ("TabDotCheckManager", StringBuilderCache.release(sb));
            return;
        }
        if (abstractC19912112omLIZ instanceof C19912212on) {
            C1AS6 c1as62 = C1AS6.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("realCheckTabDot ");
            sb2.append(this.a);
            sb2.append(" not init. from:");
            sb2.append(str);
            sb2.append(" inTabWhenTryCheck:");
            sb2.append(z);
            c1as62.LIZLLL("TabDotCheckManager", StringBuilderCache.release(sb2));
            return;
        }
        if (abstractC19912112omLIZ instanceof C19912012ol) {
            int iLIZJ = LIZJ();
            int iLIZIZ = LIZIZ(iLIZJ);
            if (iLIZJ != 2 ? !(iLIZIZ > 0 || ((C19912012ol) abstractC19912112omLIZ).LIZ <= 0) : !(iLIZIZ >= 99 || ((C19912012ol) abstractC19912112omLIZ).LIZ <= iLIZIZ)) {
                z3 = true;
                i3 = iLIZIZ;
                LJFF(i3, ((C19912012ol) abstractC19912112omLIZ).LIZ, iLIZJ, z, false);
            } else {
                i3 = iLIZIZ;
                z3 = false;
            }
            C1AS6 c1as63 = C1AS6.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("realCheckTabDot ");
            sb3.append(this.a);
            sb3.append(" not load all.hasError:");
            sb3.append(z3);
            sb3.append(" from:");
            sb3.append(str);
            sb3.append(" inTabWhenTryCheck:");
            sb3.append(z);
            sb3.append(" unreadMessage:");
            sb3.append(((C19912012ol) abstractC19912112omLIZ).LIZ);
            sb3.append(" tabDotType:");
            sb3.append(iLIZJ);
            sb3.append(" tabDotNum:");
            sb3.append(i3);
            c1as63.LIZLLL("TabDotCheckManager", StringBuilderCache.release(sb3));
            return;
        }
        if (abstractC19912112omLIZ instanceof C19911912ok) {
            int iLIZJ2 = LIZJ();
            int iLIZIZ2 = LIZIZ(iLIZJ2);
            if (iLIZJ2 != 2 ? !(iLIZIZ2 <= 0 ? ((C19911912ok) abstractC19912112omLIZ).LIZ <= 0 : ((C19911912ok) abstractC19912112omLIZ).LIZ > 0) : !((i2 = ((C19911912ok) abstractC19912112omLIZ).LIZ) >= 99 ? iLIZIZ2 >= 99 : i2 == iLIZIZ2)) {
                z2 = true;
                i = iLIZIZ2;
                LJFF(i, ((C19911912ok) abstractC19912112omLIZ).LIZ, iLIZJ2, z, true);
            } else {
                i = iLIZIZ2;
                z2 = false;
            }
            C1AS6 c1as64 = C1AS6.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("realCheckTabDot ");
            sb4.append(this.a);
            sb4.append(" has load all. hasError:");
            sb4.append(z2);
            sb4.append(" from:");
            sb4.append(str);
            sb4.append(" inTabWhenTryCheck:");
            sb4.append(z);
            sb4.append(" unreadMessage:");
            sb4.append(((C19911912ok) abstractC19912112omLIZ).LIZ);
            sb4.append(" tabDotType:");
            sb4.append(iLIZJ2);
            sb4.append(" tabDotNum:");
            sb4.append(i);
            c1as64.LIZLLL("TabDotCheckManager", StringBuilderCache.release(sb4));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.13ol, X.1BXm] */
    public C20166713ok(String tabId, boolean z, TabDotCheckFetcherManager fetcherManager) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(fetcherManager, "fetcherManager");
        this.a = tabId;
        this.b = z;
        this.c = fetcherManager;
        this.d = "";
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS842S0100000_11(this, 475));
        this.g = new AtomicInteger(0);
        ?? r1 = new InterfaceC2210711BXm() { // from class: X.13ol
            @Override // X.InterfaceC2210711BXm
            public final void LIZ(Integer num, String tabId2, int i, String componentId, String type, int i2) {
                Intrinsics.checkNotNullParameter(tabId2, "tabId");
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(type, "type");
                C1AS6 c1as6 = C1AS6.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("classTab:");
                sb.append(this.LIZ.a);
                sb.append(" dotTab:");
                sb.append(tabId2);
                sb.append(" componentId:");
                sb.append(componentId);
                sb.append(" type:");
                sb.append(type);
                sb.append(" curState:");
                sb.append(i);
                sb.append(" beforeState:");
                sb.append(i2);
                sb.append(" cause:");
                sb.append(num);
                c1as6.LIZLLL("TabDotCheckManager", StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(tabId2, this.LIZ.a)) {
                    return;
                }
                this.LIZ.LJI("tab_dot_changed");
            }
        };
        this.h = r1;
        if (z) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != 0) {
                topTabAbility.observeBadgeStateChange(tabId, r1);
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == 0) {
            return;
        }
        bottomTabAbility.observeBadgeStateChange(tabId, r1);
    }

    public final void LJFF(int i, int i2, int i3, boolean z, boolean z2) {
        String str;
        int i4;
        int i5;
        int i6 = 1;
        if (!this.g.compareAndSet(1, 2)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
        boolean zLIZLLL = LIZLLL();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", this.a);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.d);
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    str = "badge_none";
                } else {
                    str = "badge_text";
                }
            } else {
                str = "badge_number";
            }
        } else {
            str = "badge_dot_default";
        }
        eventMapBuilderNewBuilder.appendParam("dot_type", str);
        eventMapBuilderNewBuilder.appendParam("time_from_enter_tab", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("dot_num", i);
        eventMapBuilderNewBuilder.appendParam("tab_inner_unread_num", i2);
        if (i2 > i) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("unread_error_type", i4);
        if (z2) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("tab_inner_load_all", i5);
        eventMapBuilderNewBuilder.appendParam("is_background", AppMonitor.INSTANCE.isAppBackground() ? 1 : 0);
        if (zLIZLLL) {
            i6 = 0;
        } else if (!z) {
            i6 = 2;
        }
        eventMapBuilderNewBuilder.appendParam("tab_state", i6);
        for (Map.Entry<String, String> entry : this.c.LIZIZ(this.a).entrySet()) {
            String key = entry.getKey();
            eventMapBuilderNewBuilder.appendParam(O.C("hp_", key), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_red_dot_mismatch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.dotcheck.TabDotCheckManager", "com.ss.android.ugc.aweme.homepage.tab.dotcheck.TabDotCheckManager", "reportError", "(ZZIII)V", "0");
    }
}
