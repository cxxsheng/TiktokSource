package X;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC996780bw9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C04EM a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ int c;

    public RunnableC996780bw9(C04EM c04em, Bitmap bitmap, int i) {
        this.a = c04em;
        this.b = bitmap;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C04EM c04em = this.a;
        Bitmap bitmap = this.b;
        int i = this.c;
        IMExtKt.LJJ(c04em);
        c04em.setImageBitmap(bitmap);
        if (i > 0) {
            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
            c04em.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c04em.getContext().getResources(), R.color.white));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c04em, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(i);
            objectAnimatorOfFloat.start();
        }
    }
}
