package com.bytedance.android.ec.core.anchorv3;

import X.C0D3Z;
import X.C346450DbM;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpMessageOpt {
    public static final boolean LIZ;
    public static final C0D3Z LIZIZ;
    public static String LIZJ;
    public static BasePdpMessageOptWorker LIZLLL;

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static boolean LIZIZ() {
        return LIZIZ.LIZIZ();
    }

    public static boolean LIZJ() {
        C0D3Z c0d3z = LIZIZ;
        Boolean boolLIZLLL = c0d3z.LIZLLL();
        if (boolLIZLLL != null) {
            return boolLIZLLL.booleanValue();
        }
        return c0d3z.LJFF();
    }

    static {
        Application application;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        boolean zIsLocalTest = eCAppInfoService.isLocalTest();
        LIZ = zIsLocalTest;
        C0D3Z pdp_enter_perf_opt_message = ECSettingKeys.getPDP_ENTER_PERF_OPT_MESSAGE();
        LIZIZ = pdp_enter_perf_opt_message;
        if (zIsLocalTest) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call init isEnableOptV2=");
            sb.append(pdp_enter_perf_opt_message.LJFF());
            LIZLLL(StringBuilderCache.release(sb));
            Context applicationContext = eCAppInfoService.getApplicationContext();
            Context applicationContext2 = null;
            if (applicationContext != null) {
                applicationContext2 = applicationContext.getApplicationContext();
            }
            if ((applicationContext2 instanceof Application) && (application = (Application) applicationContext2) != null) {
                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0D3Y
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(outState, "outState");
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        boolean z = PdpMessageOpt.LIZ;
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        boolean z = PdpMessageOpt.LIZ;
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        boolean z = PdpMessageOpt.LIZ;
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        boolean z = PdpMessageOpt.LIZ;
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        boolean z = PdpMessageOpt.LIZ;
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        boolean z = PdpMessageOpt.LIZ;
                    }
                });
            }
        }
    }

    public static void LIZ(Object controller, String str) {
        BasePdpMessageOptWorker basePdpMessageOptWorker;
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (Intrinsics.areEqual(str, LIZJ) && (basePdpMessageOptWorker = LIZLLL) != null) {
            basePdpMessageOptWorker.LIZ(controller);
        }
    }

    public static void LJ(String sessionId, boolean z) {
        BasePdpMessageOptWorker c346450DbM;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C0D3Z c0d3z = LIZIZ;
        if (!c0d3z.LIZIZ()) {
            return;
        }
        if (!Intrinsics.areEqual(LIZJ, sessionId)) {
            BasePdpMessageOptWorker basePdpMessageOptWorker = LIZLLL;
            if (basePdpMessageOptWorker != null) {
                Field field = BasePdpMessageOptWorker.LJFF;
                basePdpMessageOptWorker.LJIIIIZZ();
            }
            LIZJ = sessionId;
            if (c0d3z.LJFF()) {
                c346450DbM = new PdpMessageOptWorkerV2(z);
                AFLambdaS359S0000000_7 callback = AFLambdaS359S0000000_7.get$arr$(18);
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((ArrayList) c346450DbM.LJ).add(callback);
            } else {
                c346450DbM = new C346450DbM(z);
                AFLambdaS359S0000000_7 callback2 = AFLambdaS359S0000000_7.get$arr$(19);
                Intrinsics.checkNotNullParameter(callback2, "callback");
                ((ArrayList) c346450DbM.LJ).add(callback2);
            }
            LIZLLL = c346450DbM;
        }
        BasePdpMessageOptWorker basePdpMessageOptWorker2 = LIZLLL;
        if (basePdpMessageOptWorker2 != null) {
            basePdpMessageOptWorker2.LJI();
        }
    }
}
