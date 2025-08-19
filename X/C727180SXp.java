package X;

import Y.AObjectS22S0210000_17;
import Y.AUListenerS202S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ScaleGestureDetector;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.creative.FilterModel;
import t.TimonTransmit;

/* renamed from: X.0SXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727180SXp extends C0SY8 {
    public final ViewGroup LIZ;
    public final Context LIZIZ;
    public C732580Shh LIZJ;
    public GestureDetectorOnGestureListenerC2312791FYc LIZLLL;
    public InterfaceC727140SXl LJ;
    public FilterBean LJFF;
    public FilterBean LJI;
    public final LifecycleOwner LJII;
    public final C727190SXq LJIIIIZZ;
    public boolean LJIIIZ;
    public final C727210SXs LJIIJ = new AnimatorListenerAdapter() { // from class: X.0SXs
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            C732580Shh c732580Shh = this.a.LIZJ;
            if (c732580Shh != null) {
                c732580Shh.e = true;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z;
            AppCompatActivity appCompatActivity;
            C727180SXp c727180SXp = this.a;
            FilterBean filterBean = c727180SXp.LJI;
            if (filterBean != null) {
                c727180SXp.LJFF = filterBean;
                c727180SXp.LIZJ.d = 0.0f;
                InterfaceC727140SXl interfaceC727140SXl = c727180SXp.LJ;
                if (interfaceC727140SXl != null) {
                    C0SXI c0sxi = (C0SXI) interfaceC727140SXl;
                    C719100S2n c719100S2n = c0sxi.LIZJ;
                    c719100S2n.Yk1();
                    c719100S2n.c.setValue(new C0S24(false, filterBean, false, (String) null, 16));
                    C727250SXw c727250SXw = c0sxi.LIZIZ;
                    c727250SXw.LIZ = filterBean;
                    C727230SXu c727230SXu = c727250SXw.LJ;
                    if (c727230SXu != null && (appCompatActivity = c727230SXu.c) != null) {
                        C505910Jly.Zk1(appCompatActivity, filterBean);
                    }
                    FilterModel filterModel = new FilterModel();
                    if (CreationModelRefactor.LIZ()) {
                        filterModel = new FilterModel(String.valueOf(filterBean.getId()), Boolean.TRUE, Float.valueOf(C0S6L.LIZJ(filterBean, c0sxi.LJIJJLI)), null, C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJJJJL().LJI().LJIIL()), filterBean.getResId(), filterBean.getEnName(), null, null);
                    } else {
                        filterModel.setFilter(C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJJJJL().LJI().LJIIL()));
                        filterModel.setEditFilterId(String.valueOf(filterBean.getId()));
                        filterModel.setEditFilterLabel(filterBean.getEnName());
                        filterModel.setSelectedFilterResId(filterBean.getResId());
                        filterModel.setFilterIntensity(Float.valueOf(C0S6L.LIZJ(filterBean, c0sxi.LJIJJLI)));
                        if (filterModel.getEditFilterId() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
                    }
                    c0sxi.LIZLLL.setFilterModel(filterModel);
                    CreativeMonitorExperiment.LJII("select_filter", new AObjectS22S0210000_17(c0sxi, filterBean, 2));
                }
                C727180SXp c727180SXp2 = this.a;
                C727190SXq c727190SXq = c727180SXp2.LJIIIIZZ;
                if (c727190SXq != null) {
                    c727190SXq.LIZ(c727180SXp2.LJFF);
                }
            }
            this.a.LIZJ.e = false;
        }
    };
    public final AUListenerS202S0100000_17 LJIIJJI = new AUListenerS202S0100000_17(this, 23);

    @Override // X.InterfaceC707600RiV
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC707600RiV
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return false;
    }

    @Override // X.InterfaceC707600RiV
    public final boolean setExposureSeekBarProgress(float f) {
        return false;
    }

    @Override // X.InterfaceC707600RiV
    public final boolean LJI(float f) {
        if (!this.LJIIIZ) {
            return false;
        }
        LIZ(f);
        return true;
    }

    public final void LIZ(float f) {
        char c;
        int size;
        int i = 0;
        if (f == 0.0f) {
            c = 0;
        } else if (f < 0.0f) {
            c = 65535;
        } else {
            c = 1;
        }
        C0SY2 c0sy2LJFF = C2268221DjV.LIZ().LJJZZI().LJFF();
        int iLJII = C0SYF.LJII(this.LJFF, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
        if (c == 0) {
            size = iLJII;
        } else if (c == 65535) {
            int i2 = iLJII - 1;
            if (i2 >= 0) {
                i = i2;
            }
            size = iLJII;
            iLJII = i;
        } else {
            size = iLJII + 1;
            if (size >= c0sy2LJFF.LIZ().size()) {
                size = c0sy2LJFF.LIZ().size() - 1;
            }
        }
        c0sy2LJFF.getFilter(iLJII);
        c0sy2LJFF.getFilter(size);
        if (f < 0.0f) {
            Math.abs(f);
        }
        InterfaceC727140SXl interfaceC727140SXl = this.LJ;
        if (interfaceC727140SXl != null) {
            interfaceC727140SXl.getClass();
        }
    }

    @Override // X.InterfaceC707600RiV
    public final boolean S0(float f, float f2) {
        ValueAnimator valueAnimatorOfFloat;
        float fAbs;
        float fAbs2;
        if (!this.LJIIIZ) {
            return false;
        }
        int width = this.LIZ.getWidth();
        C0SY2 c0sy2LJFF = C2268221DjV.LIZ().LJJZZI().LJFF();
        C0R7Z c0r7zLJIIL = C2268221DjV.LIZ().LJJZZI().LJI().LJIIL();
        if (Math.signum(f2) == Math.signum(f)) {
            this.LJI = this.LJFF;
            valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, 0.0f);
            fAbs = (long) (width * Math.abs(f2));
            fAbs2 = Math.abs(f);
        } else {
            if (f >= 1.0E-5f) {
                this.LJI = c0sy2LJFF.getFilter(Math.max(0, C0SYF.LJII(this.LJFF, c0r7zLJIIL) - 1));
                valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, -1.0f);
            } else {
                this.LJI = c0sy2LJFF.getFilter(Math.min(c0sy2LJFF.LIZ().size() - 1, C0SYF.LJII(this.LJFF, c0r7zLJIIL) + 1));
                valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, 1.0f);
            }
            fAbs = (long) (width * (1.0f - Math.abs(f2)));
            fAbs2 = Math.abs(f);
        }
        long jMin = Math.min((long) (fAbs / ((fAbs2 / 1000.0f) / 2.0f)), 400L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(jMin);
        valueAnimatorOfFloat.addUpdateListener(this.LJIIJJI);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, this.LJIIJ);
        valueAnimatorOfFloat.start();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0SXs] */
    public C727180SXp(ViewGroup viewGroup, AppCompatActivity appCompatActivity, AppCompatActivity appCompatActivity2, FilterBean filterBean) {
        this.LIZ = viewGroup;
        this.LIZIZ = appCompatActivity;
        this.LJII = appCompatActivity2;
        this.LJFF = filterBean;
        this.LJIIIIZZ = new C727190SXq(appCompatActivity, viewGroup, filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
    }
}
