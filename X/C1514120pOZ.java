package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514120pOZ {
    public static final void LIZ(Function0<Unit> runBlock) {
        Intrinsics.checkNotNullParameter(runBlock, "runBlock");
        try {
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
                runBlock.invoke();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_base.ut.BlocksKt", "onDebug", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
