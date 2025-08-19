package X;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377430lq6 extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public final TransmitHandler a;
    public final RunnableC1377420lq5 b;
    public final MutableLiveData<Object> c;
    public final MutableLiveData<View> d;
    public final MutableLiveData<View> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<List<C1377570lqK>> g;
    public final Map<String, C1377460lq9> h;
    public final Map<String, String> i;
    public C1377470lqA j;
    public InterfaceC1377440lq7 k;

    public final void Yk1() {
        String str;
        C1377470lqA c1377470lqALLLZZIL;
        InterfaceC1377440lq7 interfaceC1377440lq7 = this.k;
        String str2 = null;
        if (interfaceC1377440lq7 != null && (c1377470lqALLLZZIL = interfaceC1377440lq7.LLLZZIL()) != null) {
            str = c1377470lqALLLZZIL.LIZ;
        } else {
            str = null;
        }
        C1377470lqA c1377470lqA = this.j;
        if (c1377470lqA != null) {
            str2 = c1377470lqA.LIZ;
        }
        if (!Intrinsics.areEqual(str, str2)) {
            Ensure.ensureNotReachHere(new RuntimeException("target cid changed"), "cid验证失败可能发送对象错误");
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lq5] */
    public C1377430lq6() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QuickInteractiveViewModel_<init>_handler");
        this.a = transmitHandler;
        this.b = new Runnable() { // from class: X.0lq5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.setValue(new Object());
            }
        };
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>(Boolean.TRUE);
        this.g = new MutableLiveData<>();
        new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.j = null;
        this.k = null;
        for (C1377460lq9 c1377460lq9 : ((LinkedHashMap) this.h).values()) {
            Iterator it = ((ArrayList) c1377460lq9.LIZJ).iterator();
            while (it.hasNext()) {
                ((Disposable) it.next()).dispose();
            }
            Iterator it2 = ((LinkedHashMap) c1377460lq9.LIZIZ).values().iterator();
            while (it2.hasNext()) {
                ((PublishSubject) it2.next()).onComplete();
            }
        }
    }

    public static void Zk1(C1377430lq6 c1377430lq6) {
        QmiHandler.removeCallbacks2(c1377430lq6.a, c1377430lq6.b);
        c1377430lq6.c.setValue(new Object());
    }
}
