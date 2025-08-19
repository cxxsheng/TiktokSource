package X;

import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561230qcY {
    public static final /* synthetic */ int LIZ = 0;

    public static Future LIZ(Callable callable) {
        ExecutorService iOThreadExecutor;
        Intrinsics.checkNotNullParameter(callable, "callable");
        IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
        if (iThreadPoolExecutorDepend != null && (iOThreadExecutor = iThreadPoolExecutorDepend.getIOThreadExecutor()) != null) {
            return iOThreadExecutor.submit(callable);
        }
        return null;
    }
}
