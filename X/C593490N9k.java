package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component.GuideComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0N9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593490N9k implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ GuideComponent a;
    public final /* synthetic */ Ref.ObjectRef<Fragment> b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ Ref.BooleanRef d;
    public final /* synthetic */ FragmentActivity e;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GuideComponent$jumpToTopTabMall$1_onResume");
        final GuideComponent guideComponent = this.a;
        final Ref.ObjectRef<Fragment> objectRef = this.b;
        final Bundle bundle = this.c;
        final Ref.BooleanRef booleanRef = this.d;
        final FragmentActivity fragmentActivity = this.e;
        transmitHandler.post(new Runnable() { // from class: X.0N9l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GuideComponent guideComponent2 = guideComponent;
                Fragment fragment = objectRef.element;
                Bundle bundle2 = bundle;
                boolean z = booleanRef.element;
                FragmentActivity fragmentActivity2 = fragmentActivity;
                guideComponent2.getClass();
                GuideComponent.LJI(fragment, bundle2, z, fragmentActivity2);
                objectRef.element.getLifecycle().removeObserver(this);
            }
        });
    }

    public C593490N9k(GuideComponent guideComponent, Ref.ObjectRef<Fragment> objectRef, Bundle bundle, Ref.BooleanRef booleanRef, FragmentActivity fragmentActivity) {
        this.a = guideComponent;
        this.b = objectRef;
        this.c = bundle;
        this.d = booleanRef;
        this.e = fragmentActivity;
    }
}
