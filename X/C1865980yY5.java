package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865980yY5 implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C1865930yY0 a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C1865980yY5(C1865930yY0 c1865930yY0) {
        this.a = c1865930yY0;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        IMLog2.LJIIJ(IMModuleTag.MSG_TAB_LIFECYCLE, "fragment onResume", null);
        C1865930yY0 c1865930yY0 = this.a;
        c1865930yY0.LJ = true;
        c1865930yY0.LIZIZ();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        IMLog2.LJIIJ(IMModuleTag.MSG_TAB_LIFECYCLE, "fragment onStop", null);
        this.a.LIZJ();
        this.a.LJ = false;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        IMLog2.LJIIJ(IMModuleTag.MSG_TAB_LIFECYCLE, "fragment onCreate", null);
        EventBusWrapper.register(this.a);
        this.a.LIZJ.a.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        EventBusWrapper.unregister(this.a);
        IMLog2.LJIIJ(IMModuleTag.MSG_TAB_LIFECYCLE, "fragment onDestroy", null);
        this.a.LIZJ.a.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        IMModuleTag iMModuleTag = IMModuleTag.MSG_TAB_LIFECYCLE;
        IMLog2.LJIIJ(iMModuleTag, "fragment onPause", null);
        C1865930yY0 c1865930yY0 = this.a;
        c1865930yY0.getClass();
        IMLog2.LJIIJ(iMModuleTag, "moveToPause ", null);
        if (c1865930yY0.LIZ()) {
            IMLog2.LJIIJ(iMModuleTag, "moveToPause start dispatchPause", null);
            c1865930yY0.LIZJ.a.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
            IMLog2.LJIIJ(iMModuleTag, "moveToPause end dispatchPause", null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        IMModuleTag iMModuleTag = IMModuleTag.MSG_TAB_LIFECYCLE;
        IMLog2.LJIIJ(iMModuleTag, "fragment onStart", null);
        C1865930yY0 c1865930yY0 = this.a;
        c1865930yY0.LJ = true;
        IMLog2.LJIIJ(iMModuleTag, "moveToStart ", null);
        if (c1865930yY0.LIZ()) {
            IMLog2.LJIIJ(iMModuleTag, "moveToStart start dispatchStart", null);
            c1865930yY0.LIZJ.a.handleLifecycleEvent(Lifecycle.Event.ON_START);
            IMLog2.LJIIJ(iMModuleTag, "moveToStart end dispatchStart", null);
        }
    }
}
