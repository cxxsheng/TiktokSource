package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0EgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375130EgW {
    public static final void LIZ(final CoroutineScope coroutineScope, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        if (lifecycleOwner == null) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0FEN
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
            }
        });
    }
}
