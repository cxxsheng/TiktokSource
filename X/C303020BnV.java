package X;

import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303020BnV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, final Disposable disposable) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver(disposable) { // from class: X.0BnU
                public final Disposable a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        clear();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void clear() {
                    if (!this.a.isDisposed()) {
                        this.a.dispose();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(disposable, "disposable");
                    this.a = disposable;
                }
            });
        }
    }
}
