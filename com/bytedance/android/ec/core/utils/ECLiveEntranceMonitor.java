package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECLiveEntranceMonitor {
    public static final ECLiveEntranceMonitor INSTANCE = new ECLiveEntranceMonitor();

    @JvmStatic
    public static final String getNullStr(Object obj) {
        return obj == null ? "null" : "non-null";
    }

    @JvmStatic
    public static final void trace(String msg, String str, boolean z) {
        String strConcat;
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            ECLogService eCLogService = ECLogService.INSTANCE;
            if (str == null || (strConcat = "ECLiveMonitor_".concat(str)) == null) {
                strConcat = "ECLiveMonitor";
            }
            eCLogService.tag(strConcat).i(msg);
            if (z) {
                ECExceptionMonitor.ensureNotReachHere(msg);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.ecl17", "tra1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
