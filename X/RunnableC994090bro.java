package X;

import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.locallife.aweme.groupon.guesslike.biz.feedback.GuessLikeFeedbackPlugin;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC994090bro implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GuessLikeFeedbackPlugin a;
    public final /* synthetic */ String b;

    public RunnableC994090bro(GuessLikeFeedbackPlugin guessLikeFeedbackPlugin, String str) {
        this.a = guessLikeFeedbackPlugin;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.LIZLLL.containsKey(this.b)) {
            C994030bri c994030bri = this.a.LIZLLL.get(this.b);
            this.a.LIZLLL.remove(this.b);
            if (c994030bri != null) {
                c994030bri.LJ = null;
                ViewExtensionsKt.LJIIIZ(c994030bri.LIZIZ);
                c994030bri.LIZIZ.release();
                int size = this.a.LJ.size();
                GuessLikeFeedbackPlugin guessLikeFeedbackPlugin = this.a;
                if (size < guessLikeFeedbackPlugin.LJII) {
                    guessLikeFeedbackPlugin.LJ.add(c994030bri);
                }
            }
        }
    }
}
