package com.bytedance.android.live.core.utils.rxutils.autodispose;

import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class AutoDisposableHelper implements Disposable {
    public static final /* synthetic */ AutoDisposableHelper[] $VALUES;
    public static final AutoDisposableHelper DISPOSED;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return true;
    }

    static {
        AutoDisposableHelper autoDisposableHelper = new AutoDisposableHelper();
        DISPOSED = autoDisposableHelper;
        $VALUES = new AutoDisposableHelper[]{autoDisposableHelper};
    }

    public static AutoDisposableHelper[] values() {
        return (AutoDisposableHelper[]) $VALUES.clone();
    }

    public static AutoDisposableHelper valueOf(String str) {
        return (AutoDisposableHelper) Enum.valueOf(AutoDisposableHelper.class, str);
    }

    public static boolean dispose(AtomicReference<Disposable> atomicReference) {
        Disposable andSet;
        Disposable disposable = atomicReference.get();
        AutoDisposableHelper autoDisposableHelper = DISPOSED;
        if (disposable != autoDisposableHelper && (andSet = atomicReference.getAndSet(autoDisposableHelper)) != autoDisposableHelper) {
            if (andSet != null) {
                andSet.dispose();
                return true;
            }
            return true;
        }
        return false;
    }
}
