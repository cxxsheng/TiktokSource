package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.android.cachalot.common.async.tasks.MainThreadCheckTask;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437110GyI {
    public static void LIZ(Looper looper) {
        ThreadLocal threadLocal;
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            return;
        }
        Field field = MainThreadCheckTask.e;
        field.setAccessible(true);
        Object obj = field.get(null);
        if ((obj instanceof ThreadLocal) && (threadLocal = (ThreadLocal) obj) != null) {
            threadLocal.set(looper);
        }
    }
}
