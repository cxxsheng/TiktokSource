package com.bytedance.android.ec.core.address;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AddressSDKLog {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!z) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ThreadUtilKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.android.ec.core.address.AddressSDKLog$i$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Object objCreateFailure;
                    String str = msg;
                    long j = jCurrentTimeMillis;
                    try {
                        ECLogService.INSTANCE.tag("AddressSdk").i(str + " log_time=" + j);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.AddressSDKLog$i$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
