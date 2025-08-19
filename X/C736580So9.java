package X;

import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0So9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C736580So9<T> extends C736590SoA<T> {
    public C736580So9(final T t2) {
        new LiveData<T>(t2) { // from class: X.0SoA
            @Override // androidx.lifecycle.LiveData
            public final T getValue() {
                return (T) super.getValue();
            }
        };
    }

    @Override // androidx.lifecycle.LiveData
    public void postValue(T t2) {
        super.postValue(t2);
    }

    @Override // androidx.lifecycle.LiveData
    public void setValue(T t2) {
        super.setValue(t2);
    }

    public final void LIZ(T t2) {
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            setValue(t2);
        } else {
            postValue(t2);
        }
    }
}
