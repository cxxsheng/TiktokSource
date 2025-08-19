package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.view.View;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import leakcanary.internal.AndroidHeapDumper;

/* renamed from: X.1EIH, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EIH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AndroidHeapDumper a;
    public final /* synthetic */ C1269470j1y b;

    public C1EIH(AndroidHeapDumper androidHeapDumper, C1269470j1y c1269470j1y) {
        this.a = androidHeapDumper;
        this.b = c1269470j1y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.a.resumedActivity;
        if (activity == null) {
            C1269470j1y c1269470j1y = this.b;
            c1269470j1y.LIZ.set(null);
            c1269470j1y.LIZIZ.countDown();
            return;
        }
        final Toast toastMakeText = Toast.makeText(activity.getApplicationContext(), "LeakDetector is dumping the heap", 1);
        toastMakeText.setGravity(16, 0, -128);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        View taostView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_Target30CompatLancet_getToastView(toastMakeText);
        Intrinsics.checkExpressionValueIsNotNull(taostView, "taostView");
        taostView.setTranslationY(-128.0f);
        taostView.animate().translationY(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.1EII
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                C1269470j1y c1269470j1y2 = this.a.b;
                c1269470j1y2.LIZ.set(toastMakeText);
                c1269470j1y2.LIZIZ.countDown();
            }
        });
    }
}
