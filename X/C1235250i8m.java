package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0i8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235250i8m {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final String str, final String str2) {
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.08Ew
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SQSEC-");
                sb.append(str);
                ALog.i(StringBuilderCache.release(sb), str2);
            }
        });
    }

    public static void LIZJ(final String str, final Function0 function0) {
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.08Ev
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = (String) function0.invoke();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SQSEC-");
                sb.append(str);
                ALog.d(StringBuilderCache.release(sb), str2);
            }
        });
    }

    public static void LIZ(final String str, final String str2, final Throwable th) {
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.08Ex
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SQSEC-");
                sb.append(str);
                ALog.e(StringBuilderCache.release(sb), str2, th);
            }
        });
    }
}
