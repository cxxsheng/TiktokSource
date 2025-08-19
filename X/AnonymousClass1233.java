package X;

import com.bytedance.gamecp.cloudgame_impl.dialog.DoubleBallLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1233, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1233 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnonymousClass1231 a;

    public AnonymousClass1233(AnonymousClass1231 anonymousClass1231) {
        this.a = anonymousClass1231;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C197347123a.LIZLLL("CGMediaDownloadProvider", "隐藏双色球");
        DoubleBallLoadingDialog doubleBallLoadingDialog = this.a.c;
        if (doubleBallLoadingDialog != null) {
            C122J.LIZIZ(doubleBallLoadingDialog);
        }
        this.a.c = null;
    }
}
