package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.NewHistoryMediaViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0v3A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1731490v3A implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NewHistoryMediaViewModel a;

    public RunnableC1731490v3A(NewHistoryMediaViewModel newHistoryMediaViewModel) {
        this.a = newHistoryMediaViewModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NewHistoryMediaViewModel newHistoryMediaViewModel = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorRunnable run ");
        sb.append(System.currentTimeMillis() - this.a.f10680t);
        String strRelease = StringBuilderCache.release(sb);
        newHistoryMediaViewModel.getClass();
        IMLog.i(strRelease);
        if (this.a.s.size() == 0) {
            this.a.d.postValue("error");
        } else {
            this.a.y.invoke("load_finish");
        }
    }
}
