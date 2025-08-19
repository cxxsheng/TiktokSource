package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.09G5, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09G5 implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ Ref.ObjectRef<Fragment> a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ Ref.BooleanRef c;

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
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GuideComponent$jumpToBottomTabMall$1_onResume");
        final Ref.ObjectRef<Fragment> objectRef = this.a;
        final Intent intent = this.b;
        final Ref.BooleanRef booleanRef = this.c;
        transmitHandler.post(new Runnable() { // from class: X.09G6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bundle extras;
                InterfaceC2210001BUt interfaceC2210001BUt = (InterfaceC2210001BUt) objectRef.element;
                Intent intent2 = intent;
                if (intent2 != null) {
                    extras = intent2.getExtras();
                } else {
                    extras = null;
                }
                interfaceC2210001BUt.AQ(extras, booleanRef.element);
                objectRef.element.getLifecycle().removeObserver(this);
            }
        });
    }

    public C09G5(Ref.ObjectRef<Fragment> objectRef, Intent intent, Ref.BooleanRef booleanRef) {
        this.a = objectRef;
        this.b = intent;
        this.c = booleanRef;
    }
}
