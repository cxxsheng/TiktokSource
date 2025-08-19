package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.15T1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15T1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20565715Sq a;

    public C15T1(C20565715Sq c20565715Sq) {
        this.a = c20565715Sq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height = this.a.c.getHeight();
        if (height <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.a.c.getLayoutParams();
        if (layoutParams != null) {
            C20565715Sq c20565715Sq = this.a;
            layoutParams.height = height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20565715Sq.c, layoutParams);
        }
        Function1<? super Integer, Unit> function1 = this.a.f4173m;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(height));
        }
    }
}
