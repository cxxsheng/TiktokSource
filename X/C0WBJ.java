package X;

import com.bytedance.bdturing.TuringVerifyWebView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0WBJ, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WBJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ TuringVerifyWebView a;

    @Override // java.lang.Runnable
    public final void run() {
        TuringVerifyWebView turingVerifyWebView = this.a;
        if (!turingVerifyWebView.f) {
            TimonTransmit.android_view_View_post(turingVerifyWebView, new Runnable() { // from class: X.0WBK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.LJFF();
                }
            });
        }
    }

    public C0WBJ(TuringVerifyWebView turingVerifyWebView) {
        this.a = turingVerifyWebView;
    }
}
