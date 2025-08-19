package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1465370o7w implements LifecycleEventObserver {
    public final /* synthetic */ C639570Ow4 $$delegate_0;
    public final OpenPlatformContext openPlatformContext;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public final OpenPlatformContext getOpenPlatformContext() {
        return this.openPlatformContext;
    }

    public void onDestroy() {
        dispose();
    }

    public final void init$liveopenplatform_impl_release() {
        this.openPlatformContext.getLifecycleCompat().addObserver(this);
    }

    public AbstractC1465370o7w(OpenPlatformContext openPlatformContext) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.$$delegate_0 = new C639570Ow4();
        this.openPlatformContext = openPlatformContext;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
            source.getLifecycle().removeObserver(this);
        }
    }
}
