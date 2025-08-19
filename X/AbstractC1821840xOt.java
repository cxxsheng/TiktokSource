package X;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1821840xOt implements InterfaceC1823720xRv {
    public View LIZ;
    public final XrSceneEnum LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public float LJI;
    public float LJII;
    public final float LJIIIIZZ;

    @Override // X.InterfaceC1823720xRv
    public void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1823720xRv
    public void LIZJ() {
    }

    @Override // X.InterfaceC1823720xRv
    public void LIZLLL(float f) {
    }

    @Override // X.InterfaceC1823720xRv
    public void LJFF(Function0<Unit> function0) {
    }

    public abstract float LJIIJJI();

    static {
        new Object() { // from class: X.0xKL
        };
    }

    public final double LJIIL() {
        return 4 + (((LJIIJJI() - 1.0d) * this.LIZ.getWidth()) / 2);
    }

    public final double LJIIJ() {
        Intrinsics.checkNotNull(this.LIZ.getParent(), "null cannot be cast to non-null type android.view.ViewGroup");
        return ((((View) r1).getHeight() - 160) - this.LIZ.getHeight()) - (((LJIIJJI() - 1.0d) * this.LIZ.getHeight()) / 2);
    }

    public final double LJIILIIL() {
        Intrinsics.checkNotNull(this.LIZ.getParent(), "null cannot be cast to non-null type android.view.ViewGroup");
        return ((((View) r1).getWidth() - 4) - this.LIZ.getWidth()) - (((LJIIJJI() - 1.0d) * this.LIZ.getWidth()) / 2);
    }

    public final double LJIILJJIL() {
        return 10 + (((LJIIJJI() - 1.0d) * this.LIZ.getHeight()) / 2) + UIUtils.getStatusBarHeight(XQContext.INSTANCE.getContextSecurity());
    }

    public final void LJII() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
        viewPropertyAnimatorAnimate.cancel();
        float height = this.LIZ.getHeight() * this.LIZ.getScaleY();
        float width = this.LIZ.getWidth() * this.LIZ.getScaleX();
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) parent;
        float fLIZ = C1811390x82.LIZ();
        viewPropertyAnimatorAnimate.translationX(((width / 2.0f) + C1822360xPj.LJII(Float.valueOf(8.0f))) - (this.LIZ.getWidth() / 2.0f));
        float f = height / 2.0f;
        float f2 = f + fLIZ;
        if (this.LIZ.getTranslationY() < f2 - (view.getHeight() / 2.0f)) {
            viewPropertyAnimatorAnimate.translationY(f2 - (view.getHeight() / 2.0f));
        } else if (this.LIZ.getTranslationY() > ((view.getHeight() / 2.0f) - fLIZ) - f) {
            viewPropertyAnimatorAnimate.translationY(((view.getHeight() / 2.0f) - fLIZ) - f);
        }
        viewPropertyAnimatorAnimate.setDuration(200L);
        viewPropertyAnimatorAnimate.start();
    }

    public final void LJIIIIZZ() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.LIZ.animate();
        viewPropertyAnimatorAnimate.cancel();
        float width = this.LIZ.getWidth() * this.LIZ.getScaleX();
        float height = this.LIZ.getHeight() * this.LIZ.getScaleY();
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) parent;
        float fLIZ = C1811390x82.LIZ();
        viewPropertyAnimatorAnimate.translationX(((view.getWidth() / 2) - (width / 2)) - C1822360xPj.LJII(Float.valueOf(8.0f)));
        float f = height / 2.0f;
        float f2 = f + fLIZ;
        if (this.LIZ.getTranslationY() < f2 - (view.getHeight() / 2.0f)) {
            viewPropertyAnimatorAnimate.translationY(f2 - (view.getHeight() / 2.0f));
        } else if (this.LIZ.getTranslationY() > ((view.getHeight() / 2.0f) - fLIZ) - f) {
            viewPropertyAnimatorAnimate.translationY(((view.getHeight() / 2.0f) - fLIZ) - f);
        }
        viewPropertyAnimatorAnimate.setDuration(200L);
        viewPropertyAnimatorAnimate.start();
    }

    @Override // X.InterfaceC1823720xRv
    public void LJ(Float f) {
        if (!this.LIZJ) {
            return;
        }
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = 0.0f;
        this.LJII = 0.0f;
        LJIIIZ(null);
    }

    public void LJIIIZ(Float f) {
        this.LIZ.animate().cancel();
        float width = this.LIZ.getWidth() * this.LIZ.getScaleX();
        Intrinsics.checkNotNull(this.LIZ.getParent(), "null cannot be cast to non-null type android.view.ViewGroup");
        if (this.LIZ.getLeft() + this.LIZ.getTranslationX() + (width / 2) > ((View) r3).getWidth() / 2) {
            LJIIIIZZ();
        } else {
            LJII();
        }
    }

    @Override // X.InterfaceC1823720xRv
    public void LJI(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        this.LIZ.animate().cancel();
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = this.LIZ.getTranslationX();
        this.LJII = this.LIZ.getTranslationY();
    }

    @Override // X.InterfaceC1823720xRv
    public void LIZIZ(int i, int i2) {
        boolean z;
        if (!this.LIZJ) {
            return;
        }
        if (this.LJFF == 0 && this.LJ == 0) {
            LJI(i, i2);
            return;
        }
        float f = (i - this.LJ) + this.LJI;
        float height = (i2 - r1) + this.LJII;
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View view = (View) parent;
        boolean z2 = false;
        if (f <= view.getWidth() / 2.0f && f >= (-view.getWidth()) / 2.0f) {
            z = false;
        } else {
            z = true;
        }
        if (height > view.getHeight() / 2.0f || height < (-view.getHeight()) / 2.0f) {
            z2 = true;
        }
        if (this.LIZIZ == XrSceneEnum.CALLING) {
            if (!z) {
                this.LIZ.setTranslationX(f);
            }
            if (!z2) {
                if (height < this.LJIIIIZZ - (view.getHeight() / 2.0f)) {
                    height = this.LJIIIIZZ - (view.getHeight() / 2.0f);
                }
                this.LIZ.setTranslationY(height);
                return;
            }
            return;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMoveDoing host.translationX = ");
        sb.append(this.LIZ.getTranslationX());
        sb.append(", host.translationY = ");
        sb.append(this.LIZ.getTranslationY());
        sb.append("transX = ");
        sb.append(i);
        sb.append(" - ");
        sb.append(this.LJ);
        sb.append(" + ");
        sb.append(this.LJI);
        sb.append(" = ");
        sb.append(f);
        sb.append(", transY = ");
        sb.append(i2);
        sb.append(" - ");
        sb.append(this.LJFF);
        sb.append(" + ");
        sb.append(this.LJII);
        sb.append(" = ");
        sb.append(height);
        String strRelease = StringBuilderCache.release(sb);
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        xrRtcLogger2.LIZLLL(C1817510xHu.LIZIZ(), "ForScaleViewListener", strRelease);
        this.LIZ.setTranslationX(f);
        this.LIZ.setTranslationY(height);
    }

    public AbstractC1821840xOt(View host, XrSceneEnum scene, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = host;
        this.LIZIZ = scene;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJIIIIZZ = C1811390x82.LIZ();
    }
}
