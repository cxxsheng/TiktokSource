package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630200sPn {
    public static void LIZ(Class<?> cls) {
        String name = cls.getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("It is not allowed to subscribe with a(n) ");
        sb.append(name);
        sb.append(" multiple times. Please create a fresh instance of ");
        sb.append(name);
        sb.append(" and subscribe that to the target source instead.");
        RxJavaPlugins.LIZJ(new ProtocolViolationException(StringBuilderCache.release(sb)));
    }

    public static boolean LIZIZ(AtomicReference<Disposable> atomicReference, Disposable disposable, Class<?> cls) {
        ObjectHelper.requireNonNull(disposable, "next is null");
        while (!atomicReference.compareAndSet(null, disposable)) {
            if (atomicReference.get() != null) {
                disposable.dispose();
                if (atomicReference.get() != DisposableHelper.DISPOSED) {
                    LIZ(cls);
                }
                return false;
            }
        }
        return true;
    }
}
