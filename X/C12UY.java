package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import t.TimonTransmit;

/* renamed from: X.12UY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12UY extends AbstractC19599511fS {
    public final C19804912Ua LIZ;
    public final C19615411i1 LIZIZ;
    public ValueAnimator LIZJ;
    public TimeInterpolator LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ = true;
    public boolean LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;

    @Override // X.AbstractC19599511fS
    public final boolean LIZIZ() {
        return this.LJIIJJI;
    }

    public final View LIZLLL() {
        this.LJIIIZ = ViewConfiguration.get(this.LIZIZ.LIZ).getScaledTouchSlop();
        return this.LIZIZ.LIZIZ;
    }

    @Override // X.AbstractC19599511fS
    public final void LIZ() {
        ((HashMap) C19615311i0.LIZ).remove(this.LIZIZ.LJIIJJI);
        C19804912Ua c19804912Ua = this.LIZ;
        if (!c19804912Ua.LJFF) {
            c19804912Ua.LJFF = true;
            WindowManager windowManager = c19804912Ua.LIZ;
            View view = c19804912Ua.LIZJ;
            WindowViewHook.onWindowViewRemoved(new Object[]{view});
            windowManager.removeView(view);
        }
        this.LJIIJJI = false;
        this.LIZIZ.getClass();
    }

    public final void LJ() {
        if (this.LIZIZ.LJIIJ == null) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new DecelerateInterpolator();
            }
            this.LIZIZ.LJIIJ = this.LIZLLL;
        }
        this.LIZJ.setInterpolator(this.LIZIZ.LJIIJ);
        TimonTransmit.android_animation_Animator_addListener(this.LIZJ, new AnimatorListenerAdapter() { // from class: X.12Ub
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.LIZJ.removeAllUpdateListeners();
                this.a.LIZJ.removeAllListeners();
                C12UY c12uy = this.a;
                c12uy.LIZJ = null;
                c12uy.LIZIZ.getClass();
            }
        });
        this.LIZJ.setDuration(this.LIZIZ.LJIIIZ).start();
        this.LIZIZ.getClass();
    }

    @Override // X.AbstractC19599511fS
    public final void LIZJ() {
        if (this.LJIIJ) {
            C19804912Ua c19804912Ua = this.LIZ;
            if (Build.VERSION.SDK_INT >= 26) {
                c19804912Ua.LIZIZ.type = 2038;
            } else {
                c19804912Ua.LIZIZ.type = 2003;
            }
            try {
                WindowManager windowManager = c19804912Ua.LIZ;
                View view = c19804912Ua.LIZJ;
                WindowManager.LayoutParams layoutParams = c19804912Ua.LIZIZ;
                WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
                windowManager.addView(view, layoutParams);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.fl.liv475", "in", "java/lang/IllegalStateException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null && message.contains("has already been added to the window manager")) {
                    WindowManager windowManager2 = c19804912Ua.LIZ;
                    View view2 = c19804912Ua.LIZJ;
                    WindowViewHook.onWindowViewRemoved(new Object[]{view2});
                    windowManager2.removeView(view2);
                    WindowManager windowManager3 = c19804912Ua.LIZ;
                    View view3 = c19804912Ua.LIZJ;
                    WindowManager.LayoutParams layoutParams2 = c19804912Ua.LIZIZ;
                    WindowViewHook.onWindowViewAdded(new Object[]{view3, layoutParams2});
                    windowManager3.addView(view3, layoutParams2);
                } else {
                    throw e;
                }
            }
            c19804912Ua.LJFF = false;
            this.LJIIJ = false;
            this.LJIIJJI = true;
        } else {
            if (this.LJIIJJI) {
                return;
            }
            LIZLLL().setVisibility(0);
            this.LJIIJJI = true;
        }
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
    }

    public C12UY(C19615411i1 c19615411i1) {
        this.LIZIZ = c19615411i1;
        C19804912Ua c19804912Ua = new C19804912Ua(c19615411i1.LIZ);
        this.LIZ = c19804912Ua;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZLLL(), new View.OnTouchListener() { // from class: X.12UZ
            public float a;
            public float b;
            public float c;
            public float d;
            public int e;
            public int f;

            /* JADX WARN: Removed duplicated region for block: B:54:0x01b0  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
                /*
                    Method dump skipped, instructions count: 512
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C12UZ.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        int i = c19615411i1.LIZJ;
        int i2 = c19615411i1.LIZLLL;
        WindowManager.LayoutParams layoutParams = c19804912Ua.LIZIZ;
        layoutParams.width = i;
        layoutParams.height = i2;
        int i3 = c19615411i1.LJ;
        int i4 = c19615411i1.LJFF;
        layoutParams.gravity = 8388659;
        layoutParams.x = i3;
        c19804912Ua.LIZLLL = i3;
        layoutParams.y = i4;
        c19804912Ua.LJ = i4;
        c19804912Ua.LIZJ = c19615411i1.LIZIZ;
        new C440970HAu(c19615411i1.LIZ, new C19805112Uc(this));
        this.LJIILJJIL = c19615411i1.LJII;
        this.LJIILL = c19615411i1.LJIIIIZZ;
    }
}
