package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0fR5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131280fR5 implements ByteXGenericLifecycleObserver {
    public static volatile C1131280fR5 d;
    public WeakReference<Activity> a;
    public long b = 60;
    public RewardedAdTimer c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ComponentCallbacks2 componentCallbacks2;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        RewardedAdTimer rewardedAdTimer = this.c;
        if (rewardedAdTimer != null) {
            rewardedAdTimer.LIZLLL();
        }
        this.c = null;
        WeakReference<Activity> weakReference = this.a;
        if (weakReference != null) {
            componentCallbacks2 = (Activity) weakReference.get();
        } else {
            componentCallbacks2 = null;
        }
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        if (d != null) {
            synchronized (Reflection.getOrCreateKotlinClass(C1131280fR5.class)) {
                d = null;
            }
        }
    }
}
