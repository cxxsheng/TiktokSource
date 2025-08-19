package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058670dXy {
    public static final void LIZ(final Lifecycle lifecycle, final AbstractC1038750d1q<?, ?> abstractC1038750d1q) {
        Intrinsics.checkNotNullParameter(lifecycle, "<this>");
        if (abstractC1038750d1q == null) {
            return;
        }
        lifecycle.addObserver(new ByteXGenericLifecycleObserver(lifecycle, abstractC1038750d1q) { // from class: X.0dXz
            public final Lifecycle a;
            public final AbstractC1038750d1q<?, ?> b;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                    return;
                }
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                this.b.LJFF(C1058770dY8.LIZ);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.b.LJFF(C1057440dVz.LIZ);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.b.LJFF(C1057450dW0.LIZ);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                this.b.LJFF(C1058780dY9.LIZ);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                this.b.LJFF(C1058790dYA.LIZ);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.b.LJFF(C1057430dVy.LIZ);
                this.a.removeObserver(this);
            }

            {
                Intrinsics.checkNotNullParameter(lifecycle, "lifeCycle");
                Intrinsics.checkNotNullParameter(abstractC1038750d1q, "component");
                this.a = lifecycle;
                this.b = abstractC1038750d1q;
            }
        });
    }
}
