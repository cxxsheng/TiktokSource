package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.keva.Keva;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.homepage.api.abtest.TeenEyeRemindInterval;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeLockServiceImpl;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.HashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311970k8W implements InterfaceC1277160jEN, CountDownTimer.CountDownTimerListener, InterfaceC1314900kDF {
    public static final C1311970k8W a;
    public static CountDownTimer b;
    public static final ITeenTimeLockService c;
    public static boolean d;
    public static boolean e;
    public static final HashSet<String> f;
    public static Aweme g;
    public static boolean h;
    public static C637230OsI i;
    public static C1308740k3J j;
    public static String k;

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        e = true;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onTick(long j2) {
    }

    @Override // X.InterfaceC1314900kDF
    public final void onTimeLockStart(int i2) {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        if (!LIZJ()) {
            return;
        }
        d = false;
        LJIIIIZZ();
    }

    public final void LIZIZ() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2 = b;
        if ((countDownTimer2 == null || !countDownTimer2.isCancelled()) && (countDownTimer = b) != null) {
            countDownTimer.cancel();
        }
    }

    public final boolean LIZJ() {
        boolean z = Keva.getRepo("EyeProtectionRepo").getBoolean("is_eye_remind_open", false);
        if (!z) {
            LIZIZ();
            e = false;
        }
        return z;
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        if (!LIZJ()) {
            return;
        }
        d = true;
        LIZIZ();
        e = false;
    }

    static {
        C1311970k8W c1311970k8W = new C1311970k8W();
        a = c1311970k8W;
        ITeenTimeLockService iTeenTimeLockServiceLJII = TeenTimeLockServiceImpl.LJII();
        c = iTeenTimeLockServiceLJII;
        f = new HashSet<>();
        k = "";
        ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), new TeenModeStatusListener() { // from class: X.0k8X
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
                if (!z) {
                    C1311970k8W c1311970k8W2 = C1311970k8W.a;
                    c1311970k8W2.LIZIZ();
                    C1311970k8W.e = false;
                    ITeenTimeLockService iTeenTimeLockService = C1311970k8W.c;
                    if (iTeenTimeLockService != null) {
                        iTeenTimeLockService.LIZLLL(c1311970k8W2);
                    }
                    C1314760kD1.LIZIZ.LIZ(c1311970k8W2);
                    return;
                }
                C1311970k8W c1311970k8W3 = C1311970k8W.a;
                if (!c1311970k8W3.LIZJ()) {
                    return;
                }
                ITeenTimeLockService iTeenTimeLockService2 = C1311970k8W.c;
                if (iTeenTimeLockService2 != null) {
                    iTeenTimeLockService2.LIZJ(c1311970k8W3);
                }
                C1314760kD1.LIZIZ.LJFF(c1311970k8W3);
            }
        }, false, 2, null);
        if (c1311970k8W.LIZJ()) {
            if (iTeenTimeLockServiceLJII != null) {
                iTeenTimeLockServiceLJII.LIZJ(c1311970k8W);
            }
            C1314760kD1.LIZIZ.LJFF(c1311970k8W);
        }
    }

    public final void LJIIIIZZ() {
        CountDownTimer countDownTimer;
        CountDownTimer countDownTimer2 = b;
        if (countDownTimer2 == null || countDownTimer2.isFinished() || ((countDownTimer = b) != null && countDownTimer.isCancelled())) {
            CountDownTimer countDownTimer3 = b;
            if (countDownTimer3 != null) {
                countDownTimer3.setCountDownTimerListener(null);
            }
            b = null;
            Pair pair = new Pair(Long.valueOf(TeenEyeRemindInterval.getValue()), 5000L);
            b = new CountDownTimer(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue(), this);
        }
        CountDownTimer countDownTimer4 = b;
        if (countDownTimer4 != null && ComplianceServiceProvider.teenModeService().isTeenModeON() && !d) {
            if (countDownTimer4.isRunning() && !countDownTimer4.isPaused()) {
                return;
            }
            if (countDownTimer4.isPaused()) {
                countDownTimer4.resume();
            } else {
                countDownTimer4.start();
            }
        }
    }

    public static void LIZ(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        f.add(action);
    }

    public static void LJI(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        f.remove(action);
    }

    @Override // X.InterfaceC1314900kDF
    public final void onTimeLockStop(int i2) {
        e = false;
        LIZIZ();
        LJIIIIZZ();
    }

    public static void LIZLLL(String clickType) {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1308740k3J c1308740k3J = j;
        String str2 = null;
        if (c1308740k3J != null) {
            str = c1308740k3J.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        C1308740k3J c1308740k3J2 = j;
        if (c1308740k3J2 != null) {
            numValueOf = Integer.valueOf(c1308740k3J2.LIZIZ);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_in_album", numValueOf);
        C1308740k3J c1308740k3J3 = j;
        if (c1308740k3J3 != null) {
            numValueOf2 = Integer.valueOf(c1308740k3J3.LIZJ);
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape", numValueOf2);
        C1308740k3J c1308740k3J4 = j;
        if (c1308740k3J4 != null) {
            str2 = c1308740k3J4.LIZLLL;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("start_method", k);
        eventMapBuilderNewBuilder.appendParam("end_method", "time_out");
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_eye_break_reminder_page_click", mapBuilder);
    }

    public static void LJFF(String startMethod) {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(startMethod, "startMethod");
        k = startMethod;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1308740k3J c1308740k3J = j;
        String str2 = null;
        if (c1308740k3J != null) {
            str = c1308740k3J.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        C1308740k3J c1308740k3J2 = j;
        if (c1308740k3J2 != null) {
            numValueOf = Integer.valueOf(c1308740k3J2.LIZIZ);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_in_album", numValueOf);
        C1308740k3J c1308740k3J3 = j;
        if (c1308740k3J3 != null) {
            numValueOf2 = Integer.valueOf(c1308740k3J3.LIZJ);
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape", numValueOf2);
        C1308740k3J c1308740k3J4 = j;
        if (c1308740k3J4 != null) {
            str2 = c1308740k3J4.LIZLLL;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("start_method", startMethod);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_eye_break_reminder_start", mapBuilder);
    }

    public static void LJ(int i2, String endMethod) {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(endMethod, "endMethod");
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1308740k3J c1308740k3J = j;
        String str2 = null;
        if (c1308740k3J != null) {
            str = c1308740k3J.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        C1308740k3J c1308740k3J2 = j;
        if (c1308740k3J2 != null) {
            numValueOf = Integer.valueOf(c1308740k3J2.LIZIZ);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_in_album", numValueOf);
        C1308740k3J c1308740k3J3 = j;
        if (c1308740k3J3 != null) {
            numValueOf2 = Integer.valueOf(c1308740k3J3.LIZJ);
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape", numValueOf2);
        C1308740k3J c1308740k3J4 = j;
        if (c1308740k3J4 != null) {
            str2 = c1308740k3J4.LIZLLL;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("start_method", k);
        eventMapBuilderNewBuilder.appendParam("end_method", endMethod);
        eventMapBuilderNewBuilder.appendParam("break_duration", i2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_eye_break_reminder_end", mapBuilder);
    }

    public static void LJII(int i2, int i3, Bitmap bitmap) {
        String str;
        if (bitmap == null) {
            return;
        }
        i = new C637230OsI(bitmap, i2, i3);
        Context contextLJI = UiExtKt.LJI();
        if (h) {
            str = "//teen_mode_only/teen_eye_remind_land";
        } else {
            str = "//teen_mode_only/teen_eye_remind";
        }
        SmartRouter.buildRoute(contextLJI, str).open();
    }
}
