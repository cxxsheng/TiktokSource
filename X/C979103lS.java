package X;

import Y.AObjectS63S0200000_1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.03lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C979103lS {
    public static final <T> void LIZ(LiveData<T> liveData, LifecycleOwner lifecycleOwner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        liveData.observe(lifecycleOwner, new AObjectS63S0200000_1(liveData, observer, 5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.03lR] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.03lQ, java.lang.Runnable] */
    public static final void LIZIZ(final NextLiveData nextLiveData, LifecycleOwner lifecycleOwner, long j, final Observer observer) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ObserveOnceExtensionKt_observeOnceWithTimeout_handler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ?? r5 = new Runnable() { // from class: X.03lQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (!booleanRef2.element) {
                    booleanRef2.element = true;
                    observer.onChanged(null);
                    Observer<Object> observer2 = objectRef.element;
                    if (observer2 != null) {
                        nextLiveData.removeObserver(observer2);
                    }
                }
            }
        };
        objectRef.element = new Observer<Object>() { // from class: X.03lR
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (!booleanRef2.element) {
                    booleanRef2.element = true;
                    observer.onChanged(obj);
                    QmiHandler.removeCallbacks2(transmitHandler2, r5);
                    nextLiveData.removeObserver(this);
                }
            }
        };
        transmitHandler2.postDelayed(r5, j);
        nextLiveData.observe(lifecycleOwner, (androidx.lifecycle.Observer) objectRef.element);
    }
}
