package X;

import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC333690Cvs implements InterfaceC333860Cw9, IDisposableScope, InterfaceC325100Ci1 {
    public final /* synthetic */ DisposableScope a = new DisposableScope();
    public C333660Cvp b;

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.a.compositeDisposable();
    }

    @Override // X.InterfaceC333860Cw9
    public void onCreate() {
    }

    @Override // X.InterfaceC333860Cw9
    public void onPause() {
    }

    @Override // X.InterfaceC333860Cw9
    public void onResume() {
    }

    @Override // X.InterfaceC333860Cw9
    public final void onStart() {
    }

    @Override // X.InterfaceC333860Cw9
    public final void onStop() {
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // X.InterfaceC333860Cw9
    public void onDestroy() {
        clearDisposable();
    }

    @Override // X.InterfaceC333860Cw9
    public final void LJJIIZ(C333660Cvp componentContainer) {
        Intrinsics.checkNotNullParameter(componentContainer, "componentContainer");
        this.b = componentContainer;
    }

    public final <T> T LJJJLZIJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C333660Cvp c333660Cvp = this.b;
        if (c333660Cvp != null) {
            return (T) c333660Cvp.LIZ(clazz);
        }
        return null;
    }
}
