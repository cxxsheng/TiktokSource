package X;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854300XWn implements InterfaceC618350O7a {
    public final Activity LIZ;
    public final String LIZIZ;
    public WeakReference<BulletContainerView> LIZJ;

    @Override // X.InterfaceC618350O7a
    public final View getHybridView() {
        WeakReference<BulletContainerView> weakReference = this.LIZJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final View LIZ() {
        BulletContainerView bulletContainerView;
        IKitViewService kitView;
        WeakReference<BulletContainerView> weakReference = this.LIZJ;
        if (weakReference != null && (bulletContainerView = weakReference.get()) != null && (kitView = bulletContainerView.getKitView()) != null) {
            return kitView.realView();
        }
        return null;
    }

    @Override // X.InterfaceC618350O7a
    public final void release() {
        Unit unit;
        BulletContainerView bulletContainerView;
        try {
            WeakReference<BulletContainerView> weakReference = this.LIZJ;
            if (weakReference != null && (bulletContainerView = weakReference.get()) != null) {
                bulletContainerView.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.hy.bul17", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZIZ() {
        ComponentActivity componentActivity;
        final Lifecycle lifecycle;
        Activity activity = this.LIZ;
        if (activity == null) {
            return;
        }
        final BulletContainerView bulletContainerView = new BulletContainerView(activity, null, 0);
        Uri uri = Uri.parse(this.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        bulletContainerView.loadUri(uri, null, null, null, new IBulletLifeCycle.Base() { // from class: X.0KsN
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri2, Throwable e) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri2, "uri");
            }
        });
        Activity activity2 = this.LIZ;
        if ((activity2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity2) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LUw
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    bulletContainerView.release();
                    lifecycle.removeObserver(this);
                }
            });
        }
        this.LIZJ = new WeakReference<>(bulletContainerView);
    }

    public final void LIZJ(String eventName, Object obj) {
        BulletContainerView bulletContainerView;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        WeakReference<BulletContainerView> weakReference = this.LIZJ;
        if (weakReference != null && (bulletContainerView = weakReference.get()) != null && (kitView = bulletContainerView.getKitView()) != null) {
            kitView.sendEvent(eventName, obj);
        }
    }

    public C854300XWn(Activity activity, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = activity;
        this.LIZIZ = url;
        try {
            LIZIZ();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.hy.bul17", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
