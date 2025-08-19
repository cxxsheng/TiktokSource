package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0Ai8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C274210Ai8 implements InterfaceC935240aKt {
    public final /* synthetic */ C271440Adf a;

    public C274210Ai8(C271440Adf c271440Adf) {
        this.a = c271440Adf;
    }

    @Override // X.InterfaceC935240aKt
    public final void LIZIZ(int i, int i2) {
        AbstractC272200Aet abstractC272200Aet = this.a.P2;
        if (abstractC272200Aet != null && (abstractC272200Aet instanceof DrawRoomListProvider) && i > i2 && i2 <= 2) {
            if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
                this.a.wW(LoadMoreTrigger.PAGE_END_STRATEGY_TRIGGER.getSource(), false);
            } else {
                GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Ai9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C271440Adf c271440Adf = this.a.a;
                        AbstractC272200Aet abstractC272200Aet2 = c271440Adf.P2;
                        if (abstractC272200Aet2 != null && (abstractC272200Aet2 instanceof DrawRoomListProvider) && c271440Adf.isActive()) {
                            this.a.a.wW(LoadMoreTrigger.PAGE_END_STRATEGY_TRIGGER.getSource(), false);
                        }
                    }
                });
            }
        }
    }
}
