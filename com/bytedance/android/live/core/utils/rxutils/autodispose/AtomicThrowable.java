package com.bytedance.android.live.core.utils.rxutils.autodispose;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    public static final long serialVersionUID = 3949248817947090603L;

    public Throwable terminate() {
        Throwable th = ExceptionHelper.LIZ;
        Throwable th2 = get();
        Throwable th3 = ExceptionHelper.LIZ;
        if (th2 != th3) {
            return getAndSet(th3);
        }
        return th2;
    }

    public boolean addThrowable(Throwable th) {
        Throwable compositeException;
        Throwable th2 = ExceptionHelper.LIZ;
        while (true) {
            Throwable th3 = get();
            if (th3 == ExceptionHelper.LIZ) {
                return false;
            }
            if (th3 == null) {
                compositeException = th;
            } else {
                compositeException = new CompositeException(th3, th);
            }
            while (!compareAndSet(th3, compositeException)) {
                if (get() != th3) {
                    break;
                }
            }
            return true;
        }
    }
}
