package X;

import Y.AActionS592S0100000_32;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;

/* renamed from: X.0sL3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627260sL3 implements IWidget, Disposable {
    public Context a;
    public DataCenter b;
    public final LifecycleRegistry c = new LifecycleRegistry(this);
    public final CompositeDisposable d;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final Context getContext() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final DataCenter getDataCenter() {
        return this.b;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.c;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.dispose();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final <T> C1631560sRz<T> getAutoUnbindTransformer() {
        return new C1631560sRz<>(this.d);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    public C1627260sL3(Context context, DataCenter dataCenter) {
        this.a = context;
        this.b = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        compositeDisposable.add(Disposables.LIZ(new AActionS592S0100000_32(this, 18)));
        this.c.markState(Lifecycle.State.RESUMED);
    }
}
