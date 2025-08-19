package com.bytedance.android.ec.core.utils;

import X.C323940Cg9;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LoginUtil {
    public static final LoginUtil INSTANCE = new LoginUtil();
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("action_buy", "product_detail_buynow"), TuplesKt.to("action_sku", "product_detail_sku"), TuplesKt.to("action_add_to_cart", "product_detail_addcart"), TuplesKt.to("action_enter_cart", "product_detail_clickcart"), TuplesKt.to("action_im", "product_detail_services"), TuplesKt.to("logistics_and_coupon_coupon_event_id", "product_detail_discount"));

    public final void checkLogin(Context context, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Activity activityLIZ = C323940Cg9.LIZ(context);
        if (activityLIZ != null) {
            INSTANCE.checkLogin(activityLIZ, "", "", callBack);
        }
    }

    public final void checkLogin(Context context, String source, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Activity activityLIZ = C323940Cg9.LIZ(context);
        if (activityLIZ != null) {
            INSTANCE.getClass();
            LIZ(activityLIZ, "", "", source, callBack, null);
        }
    }

    public final void checkLogin(Activity activity, String enterFrom, String enterMethod, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZ(activity, enterFrom, enterMethod, "", callBack, null);
    }

    public final void checkLogin(Activity activity, String enterFrom, String enterMethod, String source, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LIZ(activity, enterFrom, enterMethod, source, callBack, null);
    }

    public final void checkLogin(Activity activity, String enterFrom, String enterMethod, Function0<Unit> callBack, Function0<Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        LIZ(activity, enterFrom, enterMethod, "", callBack, errorCallback);
    }

    public static void LIZ(Activity activity, String enterFrom, String enterMethod, String source, Function0 callBack, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ECUserService eCUserService = ECUserService.INSTANCE;
        if (eCUserService.isLogin()) {
            callBack.invoke();
        } else {
            eCUserService.showLogin(activity, enterFrom, enterMethod, source, new ALambdaS838S0100000_7(callBack, 44), new ALambdaS838S0100000_7(function0, 45));
        }
    }

    public static void LIZIZ(Activity activity, String enterFrom, String enterMethod, Bundle bundle, String ecSceneID, Function0 callBack, Function0 errorCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(ecSceneID, "ecSceneID");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        try {
            boolean zCurrentUserEnableAuthOpt = ECUserService.INSTANCE.currentUserEnableAuthOpt(ecSceneID, "goods_detail");
            boolean zAreEqual = Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdturing.reflect.VersionUtils").getDeclaredMethod("loginVerifyAvailable", new Class[0]), Unit.INSTANCE, new Object[0]), Boolean.TRUE);
            if (ECAppInfoService.INSTANCE.isSaas() && zAreEqual && zCurrentUserEnableAuthOpt) {
                callBack.invoke();
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.log53", "neepochlog", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
        if (ECAppInfoService.INSTANCE.isSaas()) {
            enterMethod = "livesdk_click_product";
        }
        ECUserService eCUserService = ECUserService.INSTANCE;
        if (eCUserService.isLogin()) {
            callBack.invoke();
        } else {
            eCUserService.showLogin(activity, enterFrom, enterMethod, bundle, new ALambdaS838S0100000_7(callBack, 46), new ALambdaS838S0100000_7(errorCallback, 47));
        }
    }
}
