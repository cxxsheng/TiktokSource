package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M66, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M66<T> {
    public final LiveData<T> LIZ;
    public final WeakHashMap<Observer<? super T>, WeakReference<C0M65<T>>> LIZIZ;

    public C0M66(MutableLiveData originLiveData) {
        Intrinsics.checkNotNullParameter(originLiveData, "originLiveData");
        this.LIZ = originLiveData;
        this.LIZIZ = new WeakHashMap<>();
    }

    public final void LIZ(LifecycleOwner owner, final Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer<T> observer2 = new Observer<T>(observer) { // from class: X.0M65
            public final Observer<? super T> a;

            {
                Intrinsics.checkNotNullParameter(observer, "actualObserver");
                this.a = observer;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                try {
                    this.a.onChanged(t2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.cle5.CleanModeLiveData$CleanModeObserver", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "CleanModeObserver throws Exception. ");
                }
            }
        };
        this.LIZIZ.put(observer, new WeakReference<>(observer2));
        this.LIZ.observe(owner, observer2);
    }
}
