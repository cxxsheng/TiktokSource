package X;

import android.os.Process;
import com.bytedance.android.tools.superkv.KVException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1GIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334241GIp {
    public static boolean LIZ;
    public static C1GJ2 LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TEST_KV@pid:");
        sb.append(Process.myPid());
        StringBuilderCache.release(sb);
        LIZ = false;
        LIZIZ = new C1GJ2() { // from class: X.1GJ1
            @Override // X.C1GJ2
            public final void LIZ(String str, Throwable th) {
            }

            @Override // X.C1GJ2
            public final void onLog(int i, String str) {
                if (i == 1) {
                    boolean z = C2334241GIp.LIZ;
                }
            }
        };
    }

    public static void LIZ(String str) {
        LIZIZ.onLog(3, LIZJ(str));
    }

    public static void LJ(Throwable th) {
        String message;
        if (!LIZ) {
            if (th.getMessage() == null) {
                message = "No message.";
            } else {
                message = th.getMessage();
            }
            LIZIZ(message, th);
            return;
        }
        throw new KVException(th);
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("@Thread: {");
        sb.append(Process.myPid());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append("}, msg: ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(String str, Throwable th) {
        LIZIZ.LIZ(LIZJ(str), th);
    }

    public static void LIZLLL(String str, Throwable th) {
        if (!LIZ) {
            LIZIZ(str, th);
            return;
        }
        throw new KVException(str, th);
    }
}
