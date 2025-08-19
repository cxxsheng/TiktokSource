package com.bytedance.android.livesdk.floatwindow;

import X.C1458110nwE;
import X.C1621630sBy;
import X.C441000HAx;
import Y.AUListenerS214S0100000_30;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.floatwindow.IViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class LiveFloatWindow extends AbsFloatWindow {
    public final LiveFloatView LIZ;
    public final LiveFloatWindowManager.Builder LIZIZ;
    public ValueAnimator LIZJ;
    public ValueAnimator LIZLLL;
    public TimeInterpolator LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI = true;
    public boolean LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;

    public LiveFloatView getFloatView() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public boolean isShowing() {
        return this.LJIIL;
    }

    public LiveFloatWindow() {
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public int getX() {
        return this.LIZ.getX();
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public int getY() {
        return this.LIZ.getY();
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public WindowManager.LayoutParams getWindowLayoutParams() {
        LiveFloatView liveFloatView = this.LIZ;
        if (liveFloatView != null) {
            return liveFloatView.mLayoutParams;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public void dismiss() {
        ((HashMap) LiveFloatWindowManager.LIZ).remove(this.LIZIZ.LJIJJ);
        this.LIZ.dismiss();
        this.LJIIL = false;
        IViewStateListener iViewStateListener = this.LIZIZ.LJIL;
        if (iViewStateListener != null) {
            iViewStateListener.onDismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public View getView() {
        this.LJIIJ = ViewConfiguration.get(this.LIZIZ.LIZ).getScaledTouchSlop();
        return this.LIZIZ.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public void hide() {
        if (!this.LJIIJJI && this.LJIIL) {
            getView().setVisibility(4);
            this.LJIIL = false;
            IViewStateListener iViewStateListener = this.LIZIZ.LJIL;
            if (iViewStateListener != null) {
                iViewStateListener.onHide();
            }
        }
    }

    public final void LIZ() {
        if (this.LIZIZ.LJIJI == null) {
            if (this.LJ == null) {
                this.LJ = new DecelerateInterpolator();
            }
            this.LIZIZ.LJIJI = this.LJ;
        }
        this.LIZJ.setInterpolator(this.LIZIZ.LJIJI);
        TimonTransmit.android_animation_Animator_addListener(this.LIZJ, new AnimatorListenerAdapter() { // from class: X.0nwC
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.LIZJ.removeAllUpdateListeners();
                this.a.LIZJ.removeAllListeners();
                LiveFloatWindow liveFloatWindow = this.a;
                liveFloatWindow.LIZJ = null;
                IViewStateListener iViewStateListener = liveFloatWindow.LIZIZ.LJIL;
                if (iViewStateListener != null) {
                    iViewStateListener.onMoveEnd();
                }
            }
        });
        this.LIZJ.setDuration(this.LIZIZ.LJIJ).start();
        IViewStateListener iViewStateListener = this.LIZIZ.LJIL;
        if (iViewStateListener != null) {
            iViewStateListener.onMoveStart();
        }
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public void show() {
        int iLJJI;
        if (this.LJIIJJI) {
            this.LIZ.init();
            this.LJIIJJI = false;
            this.LJIIL = true;
        } else {
            if (this.LJIIL) {
                return;
            }
            getView().setVisibility(0);
            this.LJIIL = true;
        }
        IViewStateListener iViewStateListener = this.LIZIZ.LJIL;
        if (iViewStateListener != null) {
            iViewStateListener.onShow();
        }
        if (this.LIZIZ.LJJI > 0) {
            if ((this.LIZ.getX() * 2) + this.LIZIZ.LIZJ > C1621630sBy.LJJI()) {
                iLJJI = C1621630sBy.LJJI();
            } else {
                iLJJI = -this.LIZIZ.LIZJ;
            }
            ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(iLJJI, this.LIZ.getX());
            this.LIZLLL = valueAnimatorOfInt;
            valueAnimatorOfInt.addUpdateListener(new AUListenerS214S0100000_30(this, 11));
            if (this.LIZIZ.LJJIFFI == null) {
                if (this.LJ == null) {
                    this.LJ = new DecelerateInterpolator();
                }
                this.LIZIZ.LJJIFFI = this.LJ;
            }
            this.LIZLLL.setInterpolator(this.LIZIZ.LJJIFFI);
            TimonTransmit.android_animation_Animator_addListener(this.LIZLLL, new AnimatorListenerAdapter() { // from class: X.0nwD
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.a.LIZLLL.removeAllUpdateListeners();
                    this.a.LIZLLL.removeAllListeners();
                    LiveFloatWindow liveFloatWindow = this.a;
                    liveFloatWindow.LIZLLL = null;
                    IViewStateListener iViewStateListener2 = liveFloatWindow.LIZIZ.LJIL;
                    if (iViewStateListener2 != null) {
                        iViewStateListener2.onEnterEnd();
                    }
                }
            });
            this.LIZLLL.setDuration(this.LIZIZ.LJJI).start();
            IViewStateListener iViewStateListener2 = this.LIZIZ.LJIL;
            if (iViewStateListener2 != null) {
                iViewStateListener2.onEnterStart();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public void updateX(int i) {
        LiveFloatWindowManager.Builder builder = this.LIZIZ;
        if (builder.LJIIIIZZ != 0) {
            builder.LJFF = i;
            this.LIZ.updateX(i);
            return;
        }
        throw new IllegalArgumentException("Current type window can not be move!");
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public void updateY(int i) {
        LiveFloatWindowManager.Builder builder = this.LIZIZ;
        if (builder.LJIIIIZZ != 0) {
            builder.LJI = i;
            this.LIZ.updateY(i);
            return;
        }
        throw new IllegalArgumentException("Current type window can not be move!");
    }

    @Override // com.bytedance.android.livesdk.floatwindow.AbsFloatWindow
    public void onConfigurationChanged(Configuration configuration) {
        LiveFloatView liveFloatView;
        boolean z;
        if (configuration != null && getView() != null && (liveFloatView = this.LIZ) != null) {
            int x = liveFloatView.getX();
            int y = this.LIZ.getY();
            int width = getView().getWidth();
            int height = getView().getHeight();
            int screenWidth = UIUtils.getScreenWidth(this.LIZIZ.LIZ);
            int screenHeight = UIUtils.getScreenHeight(this.LIZIZ.LIZ);
            int i = this.LJIILL;
            if (x < i) {
                x = i;
                z = true;
            } else {
                z = false;
            }
            int i2 = this.LJIILLIIL;
            if (x > (screenWidth - width) - i2) {
                x = (screenWidth - i2) - width;
                z = true;
            }
            if (y < 0) {
                y = 0;
                z = true;
            }
            int i3 = screenHeight - height;
            if (y > i3) {
                y = i3;
            } else if (!z) {
                return;
            }
            this.LIZ.updatePos(x, y);
        }
    }

    public LiveFloatWindow(LiveFloatWindowManager.Builder builder) {
        int i;
        int i2;
        int i3;
        int i4;
        this.LIZIZ = builder;
        LiveFloatView liveFloatView = new LiveFloatView(builder.LIZ);
        this.LIZ = liveFloatView;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getView(), new View.OnTouchListener() { // from class: X.0nwA
            public float a;
            public float b;
            public float c;
            public float d;
            public int e;
            public int f;

            /* JADX WARN: Removed duplicated region for block: B:64:0x0206  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
                /*
                    Method dump skipped, instructions count: 615
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnTouchListenerC1458070nwA.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        liveFloatView.size(builder.LIZJ, builder.LIZLLL);
        liveFloatView.gravity(builder.LJ, builder.LJFF, builder.LJI);
        liveFloatView.contentView(builder.LIZIZ);
        if (builder.LJJII) {
            liveFloatView.mLayoutParams.flags |= 8192;
        }
        if (!builder.LJJIII.isEmpty()) {
            liveFloatView.setTitle(builder.LJJIII);
        }
        int i5 = builder.LJJIIJ;
        if (i5 != -1) {
            liveFloatView.setFlag(i5);
        }
        new C441000HAx(builder.LIZ, builder.LJII, new C1458110nwE(this));
        boolean z = builder.LJIIZILJ;
        if (z) {
            i = builder.LJIIL;
        } else {
            i = builder.LJIILLIIL;
        }
        this.LJIJ = i;
        if (z) {
            i2 = builder.LJIIJJI;
        } else {
            i2 = builder.LJIILL;
        }
        this.LJIIZILJ = i2;
        if (z) {
            i3 = builder.LJIIIZ;
        } else {
            i3 = builder.LJIILIIL;
        }
        this.LJIILL = i3;
        if (z) {
            i4 = builder.LJIIJ;
        } else {
            i4 = builder.LJIILJJIL;
        }
        this.LJIILLIIL = i4;
    }
}
