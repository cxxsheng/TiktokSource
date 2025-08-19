package X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1541590q6s implements IBulletActivityWrapper {
    public final WeakReference<Activity> a;
    public final List<IBulletActivityDelegate> b;

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final List<IBulletActivityDelegate> LIZIZ() {
        return CollectionsKt___CollectionsKt.toList(this.b);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public void LIZJ() {
        Activity activity = this.a.get();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final void finish() {
        Activity activity = this.a.get();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final Activity getActivity() {
        return this.a.get();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final void LIZLLL(BaseBulletActivityDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        ((ArrayList) this.b).add(0, delegate);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final void LJ(IBulletActivityDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        ((ArrayList) this.b).remove(delegate);
    }

    public C1541590q6s(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = new WeakReference<>(activity);
        this.b = new ArrayList();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final void LJFF(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        final WeakReference weakReference = new WeakReference(this);
        final WeakReference weakReference2 = new WeakReference(lifecycleOwner);
        lifecycle.addObserver(new ByteXGenericLifecycleObserver(weakReference, weakReference2) { // from class: X.0q6w
            public final WeakReference<C1541590q6s> a;
            public final WeakReference<LifecycleOwner> b;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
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
                C1541590q6s c1541590q6s;
                Activity activity;
                if (this.a.get() != null && (c1541590q6s = this.a.get()) != null && (activity = c1541590q6s.getActivity()) != null) {
                    c1541590q6s.onCreate(activity, null);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                C1541590q6s c1541590q6s;
                Activity activity;
                if (this.a.get() != null && (c1541590q6s = this.a.get()) != null && (activity = c1541590q6s.getActivity()) != null) {
                    c1541590q6s.onPause(activity);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                C1541590q6s c1541590q6s;
                Activity activity;
                if (this.a.get() != null && (c1541590q6s = this.a.get()) != null && (activity = c1541590q6s.getActivity()) != null) {
                    c1541590q6s.onResume(activity);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                C1541590q6s c1541590q6s;
                Activity activity;
                if (this.a.get() != null && (c1541590q6s = this.a.get()) != null && (activity = c1541590q6s.getActivity()) != null) {
                    c1541590q6s.onStart(activity);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                C1541590q6s c1541590q6s;
                Activity activity;
                if (this.a.get() != null && (c1541590q6s = this.a.get()) != null && (activity = c1541590q6s.getActivity()) != null) {
                    c1541590q6s.onStop(activity);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C1541590q6s c1541590q6s;
                Activity activity;
                Lifecycle lifecycle2;
                if (this.a.get() != null && (c1541590q6s = this.a.get()) != null && (activity = c1541590q6s.getActivity()) != null) {
                    c1541590q6s.onDestroy(activity);
                    LifecycleOwner lifecycleOwner2 = this.b.get();
                    if (lifecycleOwner2 != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                        lifecycle2.removeObserver(this);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "hostRef");
                Intrinsics.checkNotNullParameter(weakReference2, "lifecycleOwnerRef");
                this.a = weakReference;
                this.b = weakReference2;
            }
        });
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final void LJI(IBulletActivityDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        if (!((ArrayList) this.b).contains(delegate)) {
            ((ArrayList) this.b).add(delegate);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public void onDestroy(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onDestroy(activity);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "odes", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onPause(activity);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "opau", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onResume(activity);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "ores3", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStart(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onStart(activity);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "ost", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStop(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onStop(activity);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "osto", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final boolean shouldInterceptBackPressedEvent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                return ((IBulletActivityDelegate) it.next()).shouldInterceptBackPressedEvent(activity);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "shointbacpre6e", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityWrapper
    public final void LIZ(int i, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Activity activity = this.a.get();
        if (activity != null) {
            activity.setResult(50000, data);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onConfigurationChanged(Activity activity, Configuration configuration) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onConfigurationChanged(activity, configuration);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "ocon22cha1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onCreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onCreate(activity, bundle);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "oc", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onRestoreInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onRestoreInstanceState(activity, bundle);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "ores7ins1sta1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onSaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onSaveInstanceState(activity, bundle);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "osains1sta1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onWindowFocusChanged(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onWindowFocusChanged(activity, z);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "owifoccha1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onActivityResult(activity, i, i2, intent);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "oacres", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onRequestPermissionsResult(Activity activity, int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Iterator<T> it = LIZIZ().iterator();
        while (it.hasNext()) {
            try {
                ((IBulletActivityDelegate) it.next()).onRequestPermissionsResult(activity, i, permissions, grantResults);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.con.bul2", "oreper4res", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
    }
}
