package com.bytedance.android.ec.core.async;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DisposableScope implements IDisposableScope {
    public final Lazy compositeDisposable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<CompositeDisposable>() { // from class: com.bytedance.android.ec.core.async.DisposableScope.compositeDisposable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ CompositeDisposable invoke() {
            return new CompositeDisposable();
        }
    });

    public static /* synthetic */ void getCompositeDisposable$annotations() {
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void clearDisposable() {
        getCompositeDisposable().clear();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public CompositeDisposable compositeDisposable() {
        return getCompositeDisposable();
    }

    public final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.compositeDisposable$delegate.getValue();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        getCompositeDisposable().add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        getCompositeDisposable().remove(disposable);
    }
}
