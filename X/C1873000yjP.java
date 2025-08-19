package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873000yjP {
    public static C1400280mQx LIZ(List arguments) throws Throwable {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        try {
            objCreateFailure = LIZIZ(arguments);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.v.dra3.LineaGradientDrawer$Companion", "fromLinearGradientArgs", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1871050ygG.LIZ(thM1869exceptionOrNullimpl);
            objCreateFailure = null;
        }
        return (C1400280mQx) objCreateFailure;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0188  */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.0mQx] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1400280mQx LIZIZ(java.util.List r18) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1873000yjP.LIZIZ(java.util.List):X.0mQx");
    }
}
