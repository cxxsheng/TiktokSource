package com.bytedance.android.ec.core.async;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* loaded from: classes53.dex */
public interface IDisposableScope {
    Disposable add(Disposable disposable);

    void clearDisposable();

    CompositeDisposable compositeDisposable();

    void remove(Disposable disposable);
}
