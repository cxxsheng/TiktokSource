package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.026H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C026H {
    public static final /* synthetic */ int LIZ = 0;

    public static StackTraceElement[] LIZ() {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        return stackTrace;
    }
}
