package com.bytedance.android.ec.core.address;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AddressSDKLog$e$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ long $logTime;
    public final /* synthetic */ String $msg;
    public final /* synthetic */ Throwable $throwable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressSDKLog$e$1(String str, long j, Throwable th) {
        super(0);
        this.$msg = str;
        this.$logTime = j;
        this.$throwable = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Object objCreateFailure;
        String str = this.$msg;
        long j = this.$logTime;
        Throwable th = this.$throwable;
        try {
            ECLogService.INSTANCE.tag("AddressSdk").e(str + " log_time=" + j, th);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.add.AddressSDKLog$e$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}
