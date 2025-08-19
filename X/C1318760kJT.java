package X;

import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0kJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1318760kJT extends ViewModel {
    public static ExecutorService h;
    public final Map<String, Object> a = new HashMap();
    public final Map<String, NextLiveData<C09BC>> b = new HashMap();
    public LifecycleOwner c;
    public Thread d;
    public final TransmitHandler e;
    public boolean f;
    public final AtomicInteger g;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        ((HashMap) this.a).clear();
        ((HashMap) this.b).clear();
        this.c = null;
    }

    public C1318760kJT() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DataCenter_<init>_handler");
        this.e = transmitHandler;
        this.f = false;
        this.g = new AtomicInteger(0);
    }

    public final void dl1(Observer observer) {
        if (observer == null) {
            return;
        }
        Iterator it = ((HashMap) this.b).values().iterator();
        while (it.hasNext()) {
            ((LiveData) it.next()).removeObserver(observer);
        }
    }

    public final <T> T get(String str) {
        T t2 = (T) ((HashMap) this.a).get(str);
        if (t2 != null) {
            return t2;
        }
        return null;
    }

    public final NextLiveData<C09BC> Zk1(String str) {
        NextLiveData<C09BC> nextLiveData = (NextLiveData) ((HashMap) this.b).get(str);
        if (nextLiveData == null) {
            nextLiveData = new NextLiveData<>();
            if (((HashMap) this.a).containsKey(str)) {
                nextLiveData.setValue(new C09BC(str, ((HashMap) this.a).get(str)));
            }
            ((HashMap) this.b).put(str, nextLiveData);
        }
        return nextLiveData;
    }

    public static C1318760kJT Yk1(ViewModelProvider viewModelProvider, LifecycleOwner lifecycleOwner) {
        C1318760kJT c1318760kJT = (C1318760kJT) viewModelProvider.get(C1318760kJT.class);
        c1318760kJT.c = lifecycleOwner;
        return c1318760kJT;
    }

    public final <T> T get(String str, T t2) {
        if (!((HashMap) this.a).containsKey(str)) {
            return t2;
        }
        return (T) get(str);
    }

    public final void cl1(String str, Observer observer) {
        LiveData liveData;
        if (!TextUtils.isEmpty(str) && observer != null && (liveData = (LiveData) ((HashMap) this.b).get(str)) != null) {
            liveData.removeObserver(observer);
        }
    }

    public final void bl1(final Object obj, final String str) {
        if (this.d == null) {
            this.d = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }
        if (ThreadMethodProxy.currentThread() != this.d) {
            this.e.post(new Runnable() { // from class: X.0jkh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.bl1(obj, str);
                }
            });
            return;
        }
        while (this.g.get() > 0) {
            try {
                Thread.sleep(2L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.arc.wid.ba.DataCenter", "pu", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
        synchronized (this) {
            ((HashMap) this.a).put(str, obj);
            MutableLiveData mutableLiveData = (MutableLiveData) ((HashMap) this.b).get(str);
            if (mutableLiveData != null) {
                mutableLiveData.setValue(new C09BC(str, obj));
            }
        }
    }

    public final void al1(String str, Observer observer, boolean z) {
        if (!TextUtils.isEmpty(str) && observer != null) {
            NextLiveData<C09BC> nextLiveDataZk1 = Zk1(str);
            if (this.f && this.c == null) {
                return;
            }
            nextLiveDataZk1.observe(this.c, observer, z);
        }
    }
}
