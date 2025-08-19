package com.bytedance.android.ad.sheo;

import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sheo.dev.log.SheoHtdLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHLogger {
    public static final SHLogger INSTANCE = new SHLogger();
    public static final boolean isSheoDemo;
    public static final Lazy sheoHtdLog$delegate;

    private final SheoHtdLog getSheoHtdLog() {
        return (SheoHtdLog) sheoHtdLog$delegate.getValue();
    }

    static {
        String appName = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            appName = iAppContextDepend.getAppName();
        }
        isSheoDemo = Intrinsics.areEqual(appName, "sheo_demo");
        sheoHtdLog$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(19));
    }

    public final void logD(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.d("sheo_log_java", info);
        }
    }

    public final void logI(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.i("sheo_log_java", info);
        }
    }

    public final void logW(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.i("sheo_log_java", info);
        }
    }

    public final void alogD(String info) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.d("sheo_log_java", info);
        }
        if (!isSheoDemo && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(IALogDepend.class, null)) != null) {
            iALogDepend.d("sheo_log_java", info);
        }
    }

    public final void alogE(String info) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.e("sheo_log_java", info, null);
        }
        if (!isSheoDemo && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(IALogDepend.class, null)) != null) {
            iALogDepend.e("sheo_log_java", info, null);
        }
    }

    public final void alogI(String info) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.i("sheo_log_java", info);
        }
        if (!isSheoDemo && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(IALogDepend.class, null)) != null) {
            iALogDepend.i("sheo_log_java", info);
        }
    }

    public final void alogW(String info) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.w("sheo_log_java", info, null);
        }
        if (!isSheoDemo && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(IALogDepend.class, null)) != null) {
            iALogDepend.w("sheo_log_java", info, null);
        }
    }

    public final void printConsoleLog(String info) {
        IALogDepend iALogDepend;
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.d("sheo_log_ts", info);
        }
        if (!isSheoDemo && (iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(IALogDepend.class, null)) != null) {
            iALogDepend.d("sheo_log_ts", info);
        }
    }

    public final void logE(String info, Throwable th) {
        Intrinsics.checkNotNullParameter(info, "info");
        SheoHtdLog sheoHtdLog = getSheoHtdLog();
        if (sheoHtdLog != null) {
            sheoHtdLog.e("sheo_log_java", info, th);
        }
    }
}
