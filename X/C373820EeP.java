package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373820EeP {
    public static final C373820EeP LIZ = new C373820EeP();

    public static void LIZ(C373820EeP c373820EeP, String msg) {
        c373820EeP.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            C384910EwI.LIZIZ.LJFF("KRouterLog", msg, false);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.km.krouter.KRouterLog", "d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(C373820EeP c373820EeP, String msg) {
        c373820EeP.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            C384910EwI.LIZIZ.LJI("KRouterLog", msg, true);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.km.krouter.KRouterLog", "e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
