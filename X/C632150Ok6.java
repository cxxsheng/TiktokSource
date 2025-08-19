package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ok6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C632150Ok6 {
    public static final void LIZ(Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lazy component ");
        sb.append(clazz.getName());
        sb.append(" is created by following stack trace: \n");
        StringBuilderCache.release(sb);
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        int length = stackTrace.length;
        boolean z = false;
        int i = 5;
        for (int i2 = 3; i2 < length; i2++) {
            StackTraceElement stackTraceElement = stackTrace[i2];
            if (Intrinsics.areEqual(stackTraceElement.getClassName(), AbstractC680330Qfc.class.getName())) {
                z = true;
            } else if (z && i > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\tat ");
                sb2.append(stackTraceElement.getClassName());
                sb2.append('.');
                sb2.append(stackTraceElement.getMethodName());
                sb2.append('(');
                sb2.append(stackTraceElement.getFileName());
                sb2.append(':');
                sb2.append(stackTraceElement.getLineNumber());
                sb2.append(")\n");
                StringBuilderCache.release(sb2);
                i--;
                if (i == 0) {
                    return;
                }
            }
        }
    }
}
