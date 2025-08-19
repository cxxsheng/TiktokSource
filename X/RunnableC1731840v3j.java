package X;

import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.ChatMediaFragment;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.BaseHistoryMediaViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0v3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1731840v3j implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ChatMediaFragment a;

    public RunnableC1731840v3j(ChatMediaFragment chatMediaFragment) {
        this.a = chatMediaFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IMLog.i("start initData");
        BaseHistoryMediaViewModel baseHistoryMediaViewModelXV = this.a.xV();
        if (baseHistoryMediaViewModelXV != null) {
            baseHistoryMediaViewModelXV.init();
        }
    }
}
