package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C895003Uz {
    public static final void LIZ(Disposable disposable, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        if (lifecycleOwner == null) {
            return;
        }
        LIZIZ(lifecycleOwner, new ALambdaS832S0100000_1(disposable, 445));
    }

    public static final void LIZIZ(final LifecycleOwner lifecycleOwner, final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (lifecycleOwner == null) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Uu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                lifecycleOwner.getLifecycle().removeObserver(this);
                action.invoke();
            }
        });
    }
}
