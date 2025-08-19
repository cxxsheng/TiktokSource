package X;

import O.O;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.slice.ectag.ECTagViewWrapper;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896680zLb implements LifecycleEventObserver {
    public static final C1896690zLc c = new C1896690zLc();
    public static final ConcurrentHashMap<LifecycleOwner, C1896680zLb> d = new ConcurrentHashMap<>();
    public final LifecycleOwner a;
    public final LinkedBlockingQueue<ECTagViewWrapper> b;

    public final ECTagViewWrapper LIZ() {
        try {
            if (this.b.isEmpty()) {
                return null;
            }
            return this.b.remove();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.sl.ect4.ect5", "acq", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.ensureNotReachHere(th, O.C("ECTagViewCache#acquire happened throwable,msg is ", th.getMessage()));
            return null;
        }
    }

    public C1896680zLb(LifecycleOwner lifecycleOwner) {
        this.a = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
        this.b = new LinkedBlockingQueue<>();
    }

    public final void LIZIZ(ECTagViewWrapper ectagView) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(ectagView, "ectagView");
        try {
            if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                return;
            }
            ViewParent parent = ectagView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, ectagView);
            }
            this.b.add(ectagView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.sl.ect4.ect5", "rec14", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.ensureNotReachHere(th, O.C("ECTagViewCache#recycle happened throwable,msg is ", th.getMessage()));
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.b.clear();
        }
    }
}
