package X;

import Y.AObjectS137S0000000_46;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.DiggAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;

/* renamed from: X.1E7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2280391E7m implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ DiggAnimationView b;

    @Override // java.lang.Runnable
    public final void run() {
        C2280431E7q.LIZ.LIZ(AppContextManager.INSTANCE.getApplicationContext(), this.a, new InterfaceC2280441E7r() { // from class: X.1E7h
            @Override // X.InterfaceC2280441E7r
            public final void LIZ(C2285481ERb c2285481ERb) {
                Drawable drawable = ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), ((Integer) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(0))).intValue());
                if (drawable != null) {
                    drawable.setBounds(0, 0, 120, 120);
                    DiggAnimationView diggAnimationView = this.LIZ.b;
                    C2280321E7f c2280321E7f = new C2280321E7f();
                    c2280321E7f.LIZ = c2285481ERb;
                    C2280361E7j c2280361E7j = c2280321E7f.LIZIZ;
                    c2280361E7j.LIZIZ(Pair.create("keyframes", Pair.create(drawable, new Matrix())));
                    diggAnimationView.a = c2280361E7j.LIZ();
                }
                DiggAnimationView diggAnimationView2 = this.LIZ.b;
                diggAnimationView2.animate().scaleX(1.0f).scaleY(1.0f).setDuration(1L).start();
                diggAnimationView2.setVisibility(0);
                diggAnimationView2.setLayerType(1, null);
                diggAnimationView2.setImageDrawable(this.LIZ.b.a);
                diggAnimationView2.setImageAlpha(0);
                this.LIZ.b.a.LIZIZ();
                DiggAnimationView diggAnimationView3 = this.LIZ.b;
                C1ERC c1erc = diggAnimationView3.a;
                c1erc.e.e = true;
                C1350450l8a c1350450l8a = diggAnimationView3.b;
                c1erc.getClass();
                c1erc.n = new WeakReference<>(c1350450l8a);
            }
        }, false);
    }

    public RunnableC2280391E7m(DiggAnimationView diggAnimationView, String str) {
        this.b = diggAnimationView;
        this.a = str;
    }
}
