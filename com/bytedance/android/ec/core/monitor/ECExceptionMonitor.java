package com.bytedance.android.ec.core.monitor;

import X.C0D43;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.local.api.ErrorType;
import com.bytedance.android.ec.local.api.IECLocalLogApi;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S1000000_48;
import kotlin.jvm.internal.ALambdaS222S1100000_48;
import kotlin.jvm.internal.ALambdaS82S2100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ECExceptionMonitor {
    public static final ECExceptionMonitor INSTANCE = new ECExceptionMonitor();

    public static void LIZ(final Function0 function0) {
        Single.fromCallable(new Callable() { // from class: X.01VU
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    function0.invoke();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.ECExceptionMonitor$asyncPostMonitor$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    return 0;
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    public final void showToast(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService, "EC_TIP", content, null, null, null, 28, null);
        }
    }

    @JvmStatic
    public static final void ensureNotReachHereDetail(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        INSTANCE.getClass();
        if (C0D43.LIZ() >= 1) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
                LIZ(new ALambdaS136S1000000_48(msg, 2));
                return;
            }
            IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[电商]发生异常： ");
            sb.append(msg);
            sb.append("，请排查一下问题，若误报或有任何问题可联系相应的电商研发同学");
            IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService, "EC_CATCH_EXCEPTION", StringBuilderCache.release(sb), null, null, ErrorType.WARING, 12, null);
        }
    }

    @JvmStatic
    public static final void ensureNotReachHere(Throwable throwable) {
        IECLocalLogApi iECLocalLogApiLocalLog;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        try {
            INSTANCE.getClass();
            if (C0D43.LIZ() >= 1) {
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
                    LIZ(new ALambdaS879S0100000_48(throwable, 5));
                    return;
                }
                ECLocalService eCLocalService = ECLocalService.INSTANCE;
                IECLocalService eCLocalService2 = eCLocalService.getInstance();
                if (eCLocalService2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[电商]catch住错误 ");
                    sb.append(throwable);
                    sb.append("，请排查一下问题，若误报或有任何问题可联系相应的电商研发同学");
                    IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService2, "EC_CATCH_EXCEPTION", StringBuilderCache.release(sb), null, throwable, ErrorType.WARING, 4, null);
                }
                IECLocalService eCLocalService3 = eCLocalService.getInstance();
                if (eCLocalService3 != null && (iECLocalLogApiLocalLog = eCLocalService3.localLog()) != null) {
                    iECLocalLogApiLocalLog.reportException(throwable);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.ece9", "ensnot1rea5her", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void ensureNotReachHere(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        INSTANCE.getClass();
        if (C0D43.LIZ() >= 1) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
                LIZ(new ALambdaS136S1000000_48(msg, 1));
                return;
            }
            IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[电商]发生异常： ");
            sb.append(msg);
            sb.append("，请排查一下问题，若误报或有任何问题可联系相应的电商研发同学");
            IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService, "EC_CATCH_EXCEPTION", StringBuilderCache.release(sb), null, null, ErrorType.WARING, 12, null);
        }
    }

    @JvmStatic
    public static final void ensureNotReachHere(Throwable throwable, String msg) {
        IECLocalLogApi iECLocalLogApiLocalLog;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        INSTANCE.getClass();
        if (C0D43.LIZ() >= 1) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
                LIZ(new ALambdaS222S1100000_48(throwable, msg, 0));
                return;
            }
            ECLocalService eCLocalService = ECLocalService.INSTANCE;
            IECLocalService eCLocalService2 = eCLocalService.getInstance();
            if (eCLocalService2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[电商]catch住错误 ");
                sb.append(msg);
                sb.append("，请排查一下问题，若误报或有任何问题可联系相应的电商研发同学");
                IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService2, "EC_CATCH_EXCEPTION", StringBuilderCache.release(sb), null, throwable, ErrorType.WARING, 4, null);
            }
            IECLocalService eCLocalService3 = eCLocalService.getInstance();
            if (eCLocalService3 != null && (iECLocalLogApiLocalLog = eCLocalService3.localLog()) != null) {
                iECLocalLogApiLocalLog.reportException(throwable);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String logType, String msg, Throwable throwable) {
        IECLocalLogApi iECLocalLogApiLocalLog;
        Intrinsics.checkNotNullParameter(logType, "logType");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        INSTANCE.getClass();
        if (C0D43.LIZ() >= 1) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (!eCAppInfoService.isDebug() && !eCAppInfoService.isLocalTest()) {
                LIZ(new ALambdaS82S2100000_48(logType, throwable, msg, 0));
                return;
            }
            ECLocalService eCLocalService = ECLocalService.INSTANCE;
            IECLocalService eCLocalService2 = eCLocalService.getInstance();
            if (eCLocalService2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[电商]catch住错误 ");
                sb.append(msg);
                sb.append("，请排查一下问题，若误报或有任何问题可联系相应的电商研发同学");
                IECLocalService.DefaultImpls.reportErrorMsg$default(eCLocalService2, "EC_CATCH_EXCEPTION", StringBuilderCache.release(sb), null, throwable, ErrorType.WARING, 4, null);
            }
            IECLocalService eCLocalService3 = eCLocalService.getInstance();
            if (eCLocalService3 == null || (iECLocalLogApiLocalLog = eCLocalService3.localLog()) == null) {
                return;
            }
            iECLocalLogApiLocalLog.reportException(throwable);
        }
    }
}
