package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.ui.ChangeBanMusicFailedPopView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Tqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC763770Tqu implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ ChangeBanMusicFailedPopView b;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ChangeBanMusicFailedPopView changeBanMusicFailedPopView = this.b;
            if (jCurrentTimeMillis >= changeBanMusicFailedPopView.l) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(changeBanMusicFailedPopView);
            }
        }
    }

    public RunnableC763770Tqu(ChangeBanMusicFailedPopView changeBanMusicFailedPopView) {
        this.b = changeBanMusicFailedPopView;
    }
}
