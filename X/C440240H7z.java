package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0H7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440240H7z {
    public static final boolean LIZ(Throwable th) {
        String message = th.getMessage();
        if (message != null) {
            if (StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "network not available", false, 2, (Object) null)) {
                return true;
            }
            String simpleName = th.getClass().getSimpleName();
            Intrinsics.checkExpressionValueIsNotNull(simpleName, "this::class.java.simpleName");
            if (StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "Cronet", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static final String LIZIZ(Throwable th) {
        Object objCreateFailure;
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            printWriter.flush();
            objCreateFailure = stringWriter.toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.y.com.ut.YataThrowableExtKt", "yataStackTraceToString", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            return "";
        }
        return str;
    }
}
