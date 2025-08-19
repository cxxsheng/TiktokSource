package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.pizza.HomeDotStrategyEnable;
import com.ss.android.ugc.aweme.homepage.pizza.HomeSideBarEntranceDotMigratePz;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BY3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BY3 implements InterfaceC852450XPk {
    public static final /* synthetic */ int e = 0;
    public final ConcurrentHashMap<String, C1BYE> a = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C1BYE> b = new ConcurrentHashMap<>();
    public boolean c;
    public InterfaceC1790660wab d;

    @Override // X.InterfaceC852450XPk
    public final void QT(C0XSZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final ConcurrentHashMap<String, C1BYE> LIZIZ(String str) {
        if (Intrinsics.areEqual(str, "RedDot")) {
            return this.a;
        }
        return this.b;
    }

    @Override // X.InterfaceC852450XPk
    public final void Ad1(String badgeType) {
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!HomeSideBarEntranceDotMigratePz.LIZ()) {
            return;
        }
        for (Map.Entry<String, C1BYE> entry : LIZIZ(badgeType).entrySet()) {
            JJ(entry.getKey(), entry.getValue().LIZIZ);
        }
    }

    @Override // X.InterfaceC852450XPk
    public final void Zd(InterfaceC1790660wab listener) {
        InterfaceC1790660wab interfaceC1790660wab;
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (Intrinsics.areEqual(this.d, listener) && (interfaceC1790660wab = this.d) != null) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
                engine.Zd(interfaceC1790660wab);
            }
            this.c = false;
        }
    }

    @Override // X.InterfaceC852450XPk
    public final void p61(String badgeType) {
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!HomeSideBarEntranceDotMigratePz.LIZ()) {
            return;
        }
        ConcurrentHashMap<String, C1BYE> concurrentHashMapLIZIZ = LIZIZ(badgeType);
        for (Map.Entry<String, C1BYE> entry : concurrentHashMapLIZIZ.entrySet()) {
            dT(entry.getKey(), entry.getValue().LIZIZ, false);
        }
        concurrentHashMapLIZIZ.clear();
    }

    @Override // X.InterfaceC852450XPk
    public final void WB(String badgeType) {
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!HomeSideBarEntranceDotMigratePz.LIZ()) {
            return;
        }
        for (Map.Entry<String, C1BYE> entry : LIZIZ(badgeType).entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().LIZ.state(), "show")) {
                String businessId = entry.getKey();
                String badgeType2 = entry.getValue().LIZIZ;
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                Intrinsics.checkNotNullParameter(badgeType2, "badgeType");
                if (HomeSideBarEntranceDotMigratePz.LIZ()) {
                    C1BYE c1byeLIZ = LIZ(businessId, badgeType2);
                    if (c1byeLIZ != null) {
                        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
                        if (homePizzaAbility != null) {
                            homePizzaAbility.M7(c1byeLIZ.LIZ);
                        }
                    } else {
                        C1BUJ c1buj = C1BUJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hideBadge before verify.\tbusinessId:");
                        sb.append(businessId);
                        sb.append("\tbadgeType:");
                        sb.append(badgeType2);
                        c1buj.LIZ("Dot", StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }

    public final C1BYE LIZ(String str, String str2) {
        C1BYE c1bye = LIZIZ(str2).get(str);
        if (c1bye == null || !Intrinsics.areEqual(c1bye.LIZ.id(), C0XU3.LIZ(str, str2)) || !Intrinsics.areEqual(c1bye.LIZIZ, str2)) {
            return null;
        }
        return c1bye;
    }

    @Override // X.InterfaceC852450XPk
    public final InterfaceC1790950wb4 Pa0(String businessId, String badgeType) {
        C1BYE c1bye;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!HomeSideBarEntranceDotMigratePz.LIZ() || (c1bye = LIZIZ(badgeType).get(businessId)) == null) {
            return null;
        }
        return c1bye.LIZ;
    }

    @Override // X.InterfaceC852450XPk
    public final void JJ(String businessId, String badgeType) {
        InterfaceC1790660wab interfaceC1790660wab;
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!HomeSideBarEntranceDotMigratePz.LIZ()) {
            return;
        }
        C1BYE c1byeLIZ = LIZ(businessId, badgeType);
        if (c1byeLIZ != null) {
            if (!this.c && (interfaceC1790660wab = this.d) != null) {
                IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
                if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
                    engine.LJFF(interfaceC1790660wab);
                }
                this.c = true;
            }
            IHomePizzaAbility homePizzaAbility2 = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility2 != null) {
                homePizzaAbility2.ka(c1byeLIZ.LIZ);
                return;
            }
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeTopLeftPzAbility showBadge before verify.\tbusinessId:");
        sb.append(businessId);
        sb.append("\ttype:");
        sb.append(badgeType);
        c1buj.LIZ("Dot", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC852450XPk
    public final void DZ(final String businessId, final String badgeType, final Function1 callback) {
        ExecutorService executorServiceAy0;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!HomeSideBarEntranceDotMigratePz.LIZ()) {
            callback.invoke(C1791610wc8.LIZJ(""));
            return;
        }
        if (TextUtils.isEmpty("homepage_left_sidebar")) {
            C1BUJ.LIZIZ.LIZIZ("Dot", "HomeTopLeftPzAbility verifyBadge empty tabId", new Throwable());
            callback.invoke(C1791610wc8.LIZ(""));
            return;
        }
        final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_left_sidebar", "top_bar"});
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (executorServiceAy0 = homePizzaAbility.ay0()) != null) {
            executorServiceAy0.submit(new Runnable() { // from class: X.1BY2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    Pair pair;
                    String componentId;
                    C1BYE c1byeLIZ;
                    InterfaceC1790950wb4 interfaceC1790950wb4Hd;
                    C1791600wc7 c1791600wc7LIZJ;
                    IHomePizzaAbility homePizzaAbility2;
                    C1BY3 c1by3 = this.a;
                    String str = businessId;
                    List<String> showLocs = listListOf;
                    String str2 = badgeType;
                    c1by3.getClass();
                    if (!HomeSideBarEntranceDotMigratePz.LIZ()) {
                        pair = new Pair(C1791610wc8.LIZJ(""), null);
                    } else {
                        try {
                            componentId = C0XU3.LIZ(str, str2);
                            c1byeLIZ = c1by3.LIZ(str, str2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.piz1.hom54", "rea1verbad", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (c1byeLIZ != null) {
                            pair = new Pair(C1791600wc7.LIZJ.LIZIZ(c1byeLIZ.LIZ), null);
                        } else {
                            C1791160wbP c1791160wbP = new C1791160wbP();
                            Intrinsics.checkNotNullParameter(componentId, "componentId");
                            c1791160wbP.LIZ = componentId;
                            Intrinsics.checkNotNullParameter(showLocs, "showLocs");
                            c1791160wbP.LIZIZ = showLocs;
                            Map<Object, ? extends Object> info = MapsKt__MapsKt.mapOf(TuplesKt.to("business_id", str), TuplesKt.to("badge_type", str2));
                            Intrinsics.checkNotNullParameter(info, "info");
                            c1791160wbP.LJ = info;
                            c1791160wbP.LIZJ = HomeDotStrategyEnable.LIZ();
                            c1791160wbP.LJFF = !HomeDotStrategyEnable.LIZ();
                            c1791160wbP.LIZLLL = true;
                            c1791160wbP.LJIIIZ = "badge";
                            C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
                            EzHomePage ezHomePage = EzHomePage.INSTANCE;
                            IHomePizzaAbility homePizzaAbility3 = ezHomePage.getHomePizzaAbility();
                            if (homePizzaAbility3 != null && (interfaceC1790950wb4Hd = homePizzaAbility3.hd(c1790680wadLIZ)) != null) {
                                IHomePizzaAbility homePizzaAbility4 = ezHomePage.getHomePizzaAbility();
                                if (homePizzaAbility4 == null || (c1791600wc7LIZJ = homePizzaAbility4.Zx(interfaceC1790950wb4Hd)) == null) {
                                    c1791600wc7LIZJ = C1791610wc8.LIZJ("");
                                }
                                if (c1791600wc7LIZJ.LJ() && (homePizzaAbility2 = ezHomePage.getHomePizzaAbility()) != null) {
                                    homePizzaAbility2.fd(interfaceC1790950wb4Hd);
                                }
                                C1BUJ c1buj = C1BUJ.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("HomeTopLeftPzAbility verifyBadge result:");
                                sb.append(c1791600wc7LIZJ.LJ());
                                sb.append(". componentId:");
                                sb.append(componentId);
                                sb.append(", type:");
                                sb.append(str2);
                                sb.append(" locs:");
                                sb.append(showLocs);
                                String strRelease = StringBuilderCache.release(sb);
                                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                                    c1buj.getClass();
                                    PLog.LJFF("Dot", strRelease);
                                }
                                pair = new Pair(c1791600wc7LIZJ, interfaceC1790950wb4Hd);
                            } else {
                                Result.m1866constructorimpl(null);
                                objCreateFailure = null;
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    C1BUJ c1buj2 = C1BUJ.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("HomeTopLeftPzAbility verifyBadge exception:");
                                    sb2.append(thM1869exceptionOrNullimpl);
                                    c1buj2.LIZ("Dot", StringBuilderCache.release(sb2));
                                }
                                pair = new Pair(C1791610wc8.LIZJ(""), null);
                            }
                        }
                    }
                    final C1791600wc7 c1791600wc7 = (C1791600wc7) pair.getFirst();
                    final InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) pair.getSecond();
                    final ConcurrentHashMap<String, C1BYE> concurrentHashMapLIZIZ = this.a.LIZIZ(badgeType);
                    final String str3 = businessId;
                    final String str4 = badgeType;
                    final Function1<C1791600wc7, Unit> function1 = callback;
                    final C1BY3 c1by32 = this.a;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BY5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1791600wc7.LJ() && interfaceC1790950wb4 != null) {
                                C1BYE c1bye = concurrentHashMapLIZIZ.get(str3);
                                if (c1bye != null) {
                                    c1by32.dT(str3, c1bye.LIZIZ, true);
                                }
                                concurrentHashMapLIZIZ.put(str3, new C1BYE(interfaceC1790950wb4, str4));
                            }
                            function1.invoke(c1791600wc7);
                        }
                    });
                }
            });
        }
    }

    @Override // X.InterfaceC852450XPk
    public final void dT(String businessId, String badgeType, boolean z) {
        IHomePizzaAbility homePizzaAbility;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        if (!HomeSideBarEntranceDotMigratePz.LIZ()) {
            return;
        }
        C1BYE c1byeLIZ = LIZ(businessId, badgeType);
        if (c1byeLIZ != null) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            IHomePizzaAbility homePizzaAbility2 = ezHomePage.getHomePizzaAbility();
            if (homePizzaAbility2 != null && homePizzaAbility2.z9(c1byeLIZ.LIZ) && (homePizzaAbility = ezHomePage.getHomePizzaAbility()) != null) {
                homePizzaAbility.Q4(c1byeLIZ.LIZ);
            }
            if (z) {
                LIZIZ(badgeType).remove(businessId);
                return;
            }
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideBadge before verify.\tbusinessId:");
        sb.append(businessId);
        sb.append("\tbadgeType:");
        sb.append(badgeType);
        c1buj.LIZ("Dot", StringBuilderCache.release(sb));
    }
}
