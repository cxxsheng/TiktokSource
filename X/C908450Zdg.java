package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0Zdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908450Zdg<T> extends MutableLiveData<T> {
    public volatile Object a;
    public volatile boolean b;

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (this.a != null && this.a.equals(t2) && !this.b) {
            return;
        }
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            super.setValue(t2);
            this.a = t2;
        } else {
            super.postValue(t2);
        }
    }
}
