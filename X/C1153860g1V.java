package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogTabStatusObserver;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.view.LuckyDogTabViewGroup;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0g1V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153860g1V implements ILuckyDogTabStatusObserver {
    public final CopyOnWriteArrayList<ILuckyDogTabStatusObserver> LIZ = new CopyOnWriteArrayList<>();
    public final TransmitHandler LIZIZ;
    public volatile boolean LIZJ;

    public C1153860g1V() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogTabStatusManager_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.callback.ILuckyDogTabStatusObserver
    public final synchronized void updateTabView(final LuckyDogTabViewGroup luckyDogTabViewGroup) {
        LuckyDogLogger.i("LuckyDogTabStatusManager", "updateTabView() on call;");
        this.LIZIZ.post(new Runnable() { // from class: X.0g1U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<ILuckyDogTabStatusObserver> it = this.b.LIZ.iterator();
                while (it.hasNext()) {
                    ILuckyDogTabStatusObserver next = it.next();
                    if (next != null) {
                        next.updateTabView(luckyDogTabViewGroup);
                    }
                }
                this.b.LIZJ = true;
            }
        });
        if (luckyDogTabViewGroup == null) {
            C1153880g1X c1153880g1X = C1153870g1W.LIZ;
            if (c1153880g1X.LIZ != null) {
                LuckyDogLogger.i("LuckyDogTabAdaptManager", "dismissTabIcon is called");
                c1153880g1X.LIZ.dismissTabIcon();
            }
            if (c1153880g1X.LIZ != null) {
                LuckyDogLogger.i("LuckyDogTabAdaptManager", "dismissTabLottie is called");
                c1153880g1X.LIZ.dismissTabLottie();
            }
            if (c1153880g1X.LIZ != null) {
                LuckyDogLogger.i("LuckyDogTabAdaptManager", "dismissTabTips is called");
                c1153880g1X.LIZ.dismissTabTips();
            }
        }
    }
}
