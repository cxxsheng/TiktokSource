package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.1Cva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250231Cva {
    public final WeakReference<LifecycleOwner> LIZ;
    public final WeakReference<Object> LIZIZ;
    public volatile C818430Vws LIZJ;

    public final void LIZ() {
        Object obj = this.LIZIZ.get();
        if (obj != null && EventBusWrapper.isRegistered(obj)) {
            EventBusWrapper.unregister(obj);
        }
        C537801wT.LIZIZ(new Runnable() { // from class: X.1Cvc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                C818430Vws c818430Vws = this.a.LIZJ;
                if (c818430Vws != null && (lifecycleOwner = this.a.LIZ.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.removeObserver(c818430Vws);
                }
            }
        });
    }

    public C2250231Cva(Object obj, C1025120cfr c1025120cfr) {
        this.LIZ = new WeakReference<>(c1025120cfr);
        this.LIZIZ = new WeakReference<>(obj);
    }
}
