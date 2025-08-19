package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01pA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C492501pA {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                ECLogService.INSTANCE.tag("EC.PDP").i(msg);
            } else {
                ECLogService.INSTANCE.tag("EC.PDP").d(msg);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.lyn19.pdp23", "l", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
