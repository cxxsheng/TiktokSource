package X;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import androidx.core.view.ViewCompat;
import com.edu.onetex.latex.LaTeXParam;
import com.edu.onetex.latex.icon.LaTeXIcon;
import com.edu.onetex.latex.icon.LaTeXIconBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.noties.markwon.ext.onetex.LaTexHelper;
import io.noties.markwon.ext.onetex.LatexAsyncDrawable;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.DrawableUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ErJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2298541ErJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2298521ErH a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ AsyncDrawable c;

    public RunnableC2298541ErJ(C2298521ErH c2298521ErH, boolean z, AsyncDrawable asyncDrawable) {
        this.a = c2298521ErH;
        this.b = z;
        this.c = asyncDrawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        float f;
        final LaTeXIcon laTeXIconBuild;
        try {
            if (this.b) {
                i = this.a.LIZJ.LIZ.LJ;
                this.a.LIZJ.LIZ.getClass();
            } else {
                i = this.a.LIZJ.LIZ.LJFF;
                this.a.LIZJ.LIZ.getClass();
            }
            if (this.b) {
                this.a.LIZJ.LIZ.getClass();
            } else {
                this.a.LIZJ.LIZ.getClass();
            }
            if (this.b) {
                f = this.a.LIZJ.LIZ.LIZ;
            } else {
                f = this.a.LIZJ.LIZ.LIZIZ;
            }
            Resources resources = this.a.LIZLLL.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            String destination = this.c.getDestination();
            Intrinsics.checkExpressionValueIsNotNull(destination, "drawable.destination");
            C2220051Bo0 c2220051Bo0 = new C2220051Bo0(Float.MAX_VALUE, 0);
            C2220051Bo0 c2220051Bo02 = new C2220051Bo0(f, 0);
            if (i == 0) {
                i = ViewCompat.MEASURED_STATE_MASK;
            }
            LaTeXParam laTeXParam = new LaTeXParam(destination, c2220051Bo0, c2220051Bo02, displayMetrics.density, 0, 0.0d, null, i, 0, false, false, null, false, 8048, null);
            LaTexHelper.LIZLLL.LIZ(laTeXParam.getContent());
            AsyncDrawable asyncDrawable = this.c;
            if (!(asyncDrawable instanceof LatexAsyncDrawable)) {
                asyncDrawable = null;
            }
            LatexAsyncDrawable latexAsyncDrawable = (LatexAsyncDrawable) asyncDrawable;
            if ((latexAsyncDrawable != null && (laTeXIconBuild = latexAsyncDrawable.LJII) != null) || (laTeXIconBuild = new LaTeXIconBuilder(laTeXParam).build()) != null) {
                this.a.LIZ.post(new Runnable() { // from class: X.1ErI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2298521ErH c2298521ErH = this.a.a;
                        C2220171BoC c2220171BoC = new C2220171BoC(c2298521ErH.LIZLLL, c2298521ErH.LIZJ.LIZ.LIZLLL, laTeXIconBuild);
                        if (c2220171BoC.getBounds().isEmpty()) {
                            c2220171BoC.setBounds(DrawableUtils.LIZ(c2220171BoC));
                        }
                        this.a.c.setResult(c2220171BoC);
                        RunnableC2298541ErJ runnableC2298541ErJ = this.a;
                        runnableC2298541ErJ.a.LIZIZ.remove(runnableC2298541ErJ.c);
                    }
                });
            }
        } catch (Throwable unused) {
            this.a.LIZJ.getClass();
        }
    }
}
