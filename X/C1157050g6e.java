package X;

import android.app.Activity;
import android.webkit.WebView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0g6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157050g6e extends TransmitTimerTask {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ C1157040g6d c;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay(this);
            Activity activity = this.c.LJII;
            if (activity != null && !activity.isFinishing() && this.b != null) {
                C1160410gC4.LIZJ("ErrorViewHelper", "startTimer task run");
                TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0g6h
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        if (this.a.b.getProgress() < 100) {
                            this.a.c.LJIILJJIL = true;
                            C1157050g6e c1157050g6e = this.a;
                            c1157050g6e.c.LIZJ(c1157050g6e.b, 90071, "loading_url_time_out");
                        }
                    }
                });
            }
        } finally {
            StackCarrier.restore(this);
        }
    }

    public C1157050g6e(C1157040g6d c1157040g6d, WebView webView) {
        this.c = c1157040g6d;
        this.b = webView;
    }
}
