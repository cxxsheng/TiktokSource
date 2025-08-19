package X;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.1E7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2280371E7k implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ DiggAnimationView b;

    @Override // java.lang.Runnable
    public final void run() {
        C2280431E7q.LIZ.LIZ(AppContextManager.INSTANCE.getApplicationContext(), this.a, new InterfaceC2280441E7r() { // from class: X.1E7i
            @Override // X.InterfaceC2280441E7r
            public final void LIZ(C2285481ERb c2285481ERb) {
                Drawable logoDrawable = this.LIZ.b.getLogoDrawable();
                if (logoDrawable != null) {
                    logoDrawable.setBounds(0, 0, 120, 120);
                    DiggAnimationView diggAnimationView = this.LIZ.b;
                    C2280321E7f c2280321E7f = new C2280321E7f();
                    c2280321E7f.LIZ = c2285481ERb;
                    C2280361E7j c2280361E7j = c2280321E7f.LIZIZ;
                    c2280361E7j.LIZIZ(Pair.create("keyframes", Pair.create(logoDrawable, new Matrix())));
                    diggAnimationView.a = c2280361E7j.LIZ();
                }
                DiggAnimationView diggAnimationView2 = this.LIZ.b;
                Pair<Float, Float> animateScale = diggAnimationView2.getAnimateScale();
                diggAnimationView2.animate().scaleX(((Float) animateScale.first).floatValue()).scaleY(((Float) animateScale.second).floatValue()).setDuration(1L).start();
                diggAnimationView2.setVisibility(0);
                diggAnimationView2.setLayerType(1, null);
                diggAnimationView2.setImageDrawable(this.LIZ.b.a);
                diggAnimationView2.setImageAlpha(0);
                this.LIZ.b.a.LIZIZ();
                DiggAnimationView diggAnimationView3 = this.LIZ.b;
                C1ERC c1erc = diggAnimationView3.a;
                c1erc.e.e = true;
                C816030Vt0 c816030Vt0 = diggAnimationView3.c;
                c1erc.getClass();
                c1erc.n = new WeakReference<>(c816030Vt0);
            }
        }, true);
    }

    public RunnableC2280371E7k(DiggAnimationView diggAnimationView, String str) {
        this.b = diggAnimationView;
        this.a = str;
    }
}
