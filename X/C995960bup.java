package X;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.guesslike.event.ActionManager;
import com.bytedance.locallife.aweme.groupon.guesslike.event.LynxHandlerThread;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Pair;

/* renamed from: X.0bup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995960bup extends ViewModel {
    public final ActionManager a = new ActionManager(this);
    public final C996110bv4 b = new C996110bv4();
    public final LynxHandlerThread c = new LynxHandlerThread();
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<C976610bPc> f = new MutableLiveData<>();
    public final HashSet<String> g = new HashSet<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Looper looper;
        super.onCleared();
        C996110bv4 c996110bv4 = this.b;
        synchronized (c996110bv4.LIZ) {
            Iterator it = ((ArrayList) c996110bv4.LIZ).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                EventCenter.unregisterJsEventSubscriber((String) pair.getFirst(), (JsEventSubscriber) pair.getSecond());
            }
            ((ArrayList) c996110bv4.LIZ).clear();
        }
        LynxHandlerThread lynxHandlerThread = this.c;
        if (lynxHandlerThread.LIZ) {
            Handler handlerLIZ = lynxHandlerThread.LIZ();
            if (handlerLIZ != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerLIZ, null);
            }
            Handler handlerLIZ2 = lynxHandlerThread.LIZ();
            if (handlerLIZ2 != null && (looper = handlerLIZ2.getLooper()) != null) {
                ThreadMethodProxy.quit(looper);
            }
        }
    }
}
