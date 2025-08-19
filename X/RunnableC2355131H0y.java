package X;

import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.photodraweeview.Attacher;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1H0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class RunnableC2355131H0y implements Runnable {
    public CallbackRunnable _d_p;
    public final float a;
    public final float b;
    public final long c = System.currentTimeMillis();
    public final float d;
    public final float e;
    public final /* synthetic */ Attacher f;

    @Override // java.lang.Runnable
    public final void run() {
        DraweeView<GenericDraweeHierarchy> draweeViewLJ = this.f.LJ();
        if (draweeViewLJ == null) {
            return;
        }
        float interpolation = ((AccelerateDecelerateInterpolator) this.f.d).getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / this.f.g));
        float f = this.d;
        this.f.LIZLLL((f + ((this.e - f) * interpolation)) / this.f.LJIIIZ(), this.a, this.b);
        if (interpolation < 1.0f) {
            ViewCompat.postOnAnimation(draweeViewLJ, this);
        }
    }

    public RunnableC2355131H0y(Attacher attacher, float f, float f2, float f3, float f4) {
        this.f = attacher;
        this.a = f3;
        this.b = f4;
        this.d = f;
        this.e = f2;
    }
}
