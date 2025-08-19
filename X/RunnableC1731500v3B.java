package X;

import Y.ACallableS63S0300000_34;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.NewHistoryMediaViewModel;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.OriginMsgViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0v3B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1731500v3B implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NewHistoryMediaViewModel a;

    public RunnableC1731500v3B(NewHistoryMediaViewModel newHistoryMediaViewModel) {
        this.a = newHistoryMediaViewModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getClass();
        IMLog.i("autoLoad load more run");
        NewHistoryMediaViewModel newHistoryMediaViewModel = this.a;
        newHistoryMediaViewModel.getClass();
        IMLog.i("autoLoadOlder");
        OriginMsgViewModel originMsgViewModel = (OriginMsgViewModel) newHistoryMediaViewModel.r.getValue();
        Message message = newHistoryMediaViewModel.w;
        originMsgViewModel.getClass();
        IMLog.i("start load");
        Task.call(new ACallableS63S0300000_34(originMsgViewModel, newHistoryMediaViewModel, message, 1), ImThreadManager.LJFF());
    }
}
