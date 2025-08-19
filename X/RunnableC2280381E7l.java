package X;

import Y.AObjectS139S0000000_49;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;

/* renamed from: X.1E7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2280381E7l implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C872770Y5o b;

    @Override // java.lang.Runnable
    public final void run() {
        C2280431E7q.LIZ.LIZ(AppContextManager.INSTANCE.getApplicationContext(), this.a, new InterfaceC2280441E7r() { // from class: X.1E7g
            @Override // X.InterfaceC2280441E7r
            public final void LIZ(C2285481ERb c2285481ERb) {
                Drawable drawable = ContextCompat.getDrawable(this.LIZ.b.LJIILJJIL, R.drawable.__res_0x7f084217);
                if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS139S0000000_49(1))).booleanValue()) {
                    C872770Y5o c872770Y5o = this.LIZ.b;
                    if (c872770Y5o.LJIJI) {
                        drawable = ContextCompat.getDrawable(c872770Y5o.LJIILJJIL, R.drawable.__res_0x7f084218);
                    }
                }
                if (drawable != null) {
                    drawable.setBounds(0, 0, 120, 114);
                    C872770Y5o c872770Y5o2 = this.LIZ.b;
                    C2280321E7f c2280321E7f = new C2280321E7f();
                    c2280321E7f.LIZ = c2285481ERb;
                    C2280361E7j c2280361E7j = c2280321E7f.LIZIZ;
                    c2280361E7j.LIZIZ(Pair.create("keyframes", Pair.create(drawable, new Matrix())));
                    c872770Y5o2.LJI = c2280361E7j.LIZ();
                }
                ImageView imageView = this.LIZ.b.LIZ;
                imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(1L).start();
                imageView.setVisibility(0);
                imageView.setLayerType(1, null);
                imageView.setImageDrawable(this.LIZ.b.LJI);
                imageView.setImageAlpha(0);
                this.LIZ.b.LJI.LIZIZ();
                C872770Y5o c872770Y5o3 = this.LIZ.b;
                C1ERC c1erc = c872770Y5o3.LJI;
                c1erc.e.e = true;
                C872780Y5p c872780Y5p = c872770Y5o3.LJIJJ;
                c1erc.getClass();
                c1erc.n = new WeakReference<>(c872780Y5p);
            }
        }, false);
    }

    public RunnableC2280381E7l(C872770Y5o c872770Y5o, String str) {
        this.b = c872770Y5o;
        this.a = str;
    }
}
