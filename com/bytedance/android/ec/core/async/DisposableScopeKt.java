package com.bytedance.android.ec.core.async;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DisposableScopeKt {
    public static final void globalScope(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
    }

    public static final Disposable addTo(Disposable disposable, IDisposableScope disposableScope) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        return disposableScope.add(disposable);
    }

    public static final void removeFrom(Disposable disposable, IDisposableScope disposableScope) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        disposableScope.remove(disposable);
    }
}
