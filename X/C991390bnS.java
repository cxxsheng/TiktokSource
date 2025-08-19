package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991390bnS {
    public static final C991400bnT LIZ = new Lifecycle() { // from class: X.0bnT
        @Override // androidx.lifecycle.Lifecycle
        public final void addObserver(LifecycleObserver observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
        }

        @Override // androidx.lifecycle.Lifecycle
        public final void removeObserver(LifecycleObserver observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
        }

        @Override // androidx.lifecycle.Lifecycle
        public final Lifecycle.State getCurrentState() {
            return Lifecycle.State.RESUMED;
        }
    };
}
