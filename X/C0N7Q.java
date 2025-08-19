package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7Q, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public static void LIZIZ(final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        if (iOExecutor != null) {
            iOExecutor.submit(new Runnable() { // from class: X.0N97
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALog.i("MallCTPager", message);
                }
            });
        }
    }
}
