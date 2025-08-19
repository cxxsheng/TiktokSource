package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OBO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OBO {
    public static final C0OBQ LIZ = new LifecycleOwner() { // from class: X.0OBQ
        @Override // androidx.lifecycle.LifecycleOwner
        public final Lifecycle getLifecycle() {
            return C0OBO.LIZIZ;
        }
    };
    public static final C0OBP LIZIZ = new Lifecycle() { // from class: X.0OBP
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
            return Lifecycle.State.DESTROYED;
        }
    };

    public static final Activity LIZ(Context context) {
        if (context == null || !(context instanceof ContextWrapper)) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return LIZ(((ContextWrapper) context).getBaseContext());
    }

    public static final Activity LIZIZ(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return LIZIZ(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static final LifecycleOwner LIZJ(QContext qContext) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Fragment fragment = qContext.getFragment();
        if (fragment == null) {
            ComponentCallbacks2 componentCallbacks2LIZIZ = LIZIZ(qContext.context());
            if (!(componentCallbacks2LIZIZ instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) componentCallbacks2LIZIZ) == null) {
                return LIZ;
            }
            return lifecycleOwner;
        }
        return fragment;
    }
}
