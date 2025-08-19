package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;

/* renamed from: X.0HhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C452120HhP implements Application.ActivityLifecycleCallbacks {
    public final Object a = new Object();
    public final /* synthetic */ AbstractC20163113oA b;

    public C452120HhP(AbstractC20163113oA abstractC20163113oA) {
        this.b = abstractC20163113oA;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityDestroyed:");
        sb.append(activity.getClass().getSimpleName());
        sb.append("obj:");
        sb.append(activity);
        StringBuilderCache.release(sb);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityStarted:");
        sb.append(activity.getClass().getSimpleName());
        sb.append("obj:");
        sb.append(activity);
        StringBuilderCache.release(sb);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityStopped:");
        sb.append(activity.getClass().getSimpleName());
        sb.append("obj:");
        sb.append(activity);
        StringBuilderCache.release(sb);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResumed:");
        sb.append(activity.getClass().getSimpleName());
        sb.append("obj:");
        sb.append(activity);
        StringBuilderCache.release(sb);
        synchronized (this.a) {
            this.b.LJIIJJI = new WeakReference<>(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityPaused:");
        sb.append(activity.getClass().getSimpleName());
        sb.append("obj:");
        sb.append(activity);
        StringBuilderCache.release(sb);
        synchronized (this.a) {
            WeakReference<Activity> weakReference = this.b.LJIIJJI;
            if (weakReference != null && weakReference.get() != null && activity == this.b.LJIIJJI.get()) {
                this.b.LJIIJJI = null;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityCreated:");
        sb.append(activity.getClass().getSimpleName());
        sb.append("obj:");
        sb.append(activity);
        StringBuilderCache.release(sb);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivitySaveInstanceState:");
        sb.append(activity.getClass().getSimpleName());
        sb.append("obj:");
        sb.append(activity);
        StringBuilderCache.release(sb);
    }
}
