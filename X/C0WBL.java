package X;

import com.bytedance.bdturing.VerifyWebView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0WBL, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WBL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VerifyWebView a;

    @Override // java.lang.Runnable
    public final void run() {
        VerifyWebView verifyWebView = this.a;
        if (!verifyWebView.e) {
            TimonTransmit.android_view_View_post(verifyWebView, new Runnable() { // from class: X.0WBM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.reload();
                }
            });
        }
    }

    public C0WBL(VerifyWebView verifyWebView) {
        this.a = verifyWebView;
    }
}
