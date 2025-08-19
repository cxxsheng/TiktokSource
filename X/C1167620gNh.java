package X;

import Y.AObjectS82S0200000_26;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167620gNh<T> extends NextLiveData<T> {
    public T d;
    public final HashMap<C1163630gHG<? super T>, Observer<? super T>> e = new HashMap<>();
    public final TransmitHandler f;

    public C1167620gNh() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NextLiveDataWithOldValue_<init>_sMainHandler");
        this.f = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData, androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(final T t2) {
        this.f.post(new Runnable(this) { // from class: X.0gNi
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1167620gNh<T> a;

            {
                this.a = this;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
            @Override // java.lang.Runnable
            public final void run() {
                C1167620gNh<T> c1167620gNh = this.a;
                c1167620gNh.d = c1167620gNh.getValue();
                this.a.setValue(t2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData, androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.d = getValue();
        super.setValue(t2);
    }

    public final void LIZ(LifecycleOwner owner, C1163630gHG<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AObjectS82S0200000_26 aObjectS82S0200000_26 = new AObjectS82S0200000_26(this, observer, 18);
        this.e.put(observer, aObjectS82S0200000_26);
        super.observe(owner, aObjectS82S0200000_26);
    }
}
