package X;

import X.AbstractC1614720s0p;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0s1A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614930s1A<T extends AbstractC1614720s0p> extends MutableLiveData<T> {
    public TransmitHandler a;

    public C1614930s1A() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveViewState_<init>_mainHandler");
        this.a = transmitHandler;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void postValue(final T t2) {
        if (this.a == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveViewState_postValue_mainHandler");
            this.a = transmitHandler;
        }
        this.a.post(new Runnable(this, t2) { // from class: X.0s1G
            public CallbackRunnable _d_p;
            public final C1614930s1A<T> a;
            public final T b;

            @Override // java.lang.Runnable
            public final void run() {
                C1614930s1A<T> c1614930s1A = this.a;
                if (c1614930s1A != null) {
                    c1614930s1A.setValue(this.b);
                }
            }

            {
                this.a = this;
                this.b = t2;
            }
        });
    }
}
