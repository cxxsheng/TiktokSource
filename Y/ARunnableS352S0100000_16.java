package Y;

import X.AbstractC673860QOn;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0QLV;
import X.C0QYY;
import X.C0QZD;
import X.C0R84;
import X.C0RIW;
import X.C13384055n;
import X.C2268221DjV;
import X.C673850QOm;
import X.C678910QdK;
import X.C702270RZu;
import X.C702340Ra1;
import X.C703670RcA;
import X.C703680RcB;
import X.C703870RcU;
import X.C703880RcV;
import X.C703930Rca;
import X.C704000Rch;
import X.C705560RfD;
import X.C707560RiR;
import X.InterfaceC1017790cU2;
import X.InterfaceC1761460vpV;
import X.ViewTreeObserverOnDrawListenerC703990Rcg;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class ARunnableS352S0100000_16 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$25(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        C705560RfD.LJIILIIL((C705560RfD) aRunnableS352S0100000_16.l0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((C707560RiR) aRunnableS352S0100000_16.l0).i = true;
    }

    public static final void run$13(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((C704000Rch) aRunnableS352S0100000_16.l0).LIZIZ();
    }

    public static final void run$15(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((C703880RcV) aRunnableS352S0100000_16.l0).k4 = false;
    }

    public static final void run$19(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((VideoRecordPermissionActivity) aRunnableS352S0100000_16.l0).k4();
    }

    public static final void run$23(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((AbstractViewOnClickListenerC693200R0x) aRunnableS352S0100000_16.l0).b = true;
    }

    public static final void run$14(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((C703870RcU) aRunnableS352S0100000_16.l0).b.LJFF(Boolean.TRUE);
    }

    public static final void run$18(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        MutableLiveData<Boolean> mutableLiveData = ((C703670RcA) aRunnableS352S0100000_16.l0).J4;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public static final void run$2(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((DmtTextView) aRunnableS352S0100000_16.l0).setText("canceled");
    }

    public static final void run$20(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        MutableLiveData<Boolean> mutableLiveData = ((C703680RcB) aRunnableS352S0100000_16.l0).A4;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public static final void run$21(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((C0RIW) aRunnableS352S0100000_16.l0).b.a.sendAccessibilityEvent(32768);
    }

    public static final void run$22(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((C678910QdK) aRunnableS352S0100000_16.l0).LIZ.i = false;
    }

    public static final void run$24(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        final C0R84 c0r84 = (C0R84) aRunnableS352S0100000_16.l0;
        c0r84.a.LJIILL(new InterfaceC1761460vpV() { // from class: X.0R8B
            @Override // X.InterfaceC1761460vpV
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1761460vpV
            public final void onContentResult(String[] strArr) {
                if (strArr != null && strArr.length > 0) {
                    c0r84.h = new ArrayList();
                    for (String str : strArr) {
                        if (str != null && str.length() > 0) {
                            ((ArrayList) c0r84.h).add(str);
                        }
                    }
                    return;
                }
                c0r84.h = null;
            }
        });
    }

    public static final void run$4(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((DmtTextView) aRunnableS352S0100000_16.l0).setText("allFinished");
    }

    public static final void run$5(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((DmtTextView) aRunnableS352S0100000_16.l0).setText("canceled");
    }

    public static final void run$6(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ((DmtTextView) aRunnableS352S0100000_16.l0).setText("allFinished");
    }

    public static final void run$8(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        C0QYY c0qyy = (C0QYY) aRunnableS352S0100000_16.l0;
        c0qyy.setViewPositions(c0qyy.LIZJ(c0qyy.f));
    }

    public static final void run$9(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        C0QZD c0qzd = (C0QZD) aRunnableS352S0100000_16.l0;
        c0qzd.setViewPositions(c0qzd.LIZIZ(c0qzd.f));
    }

    public static final void run$1(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        Runnable runnable;
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aRunnableS352S0100000_16.l0;
        if (!C13384055n.LIZIZ(mvImageChooseAdapter.x, 300L) && (runnable = mvImageChooseAdapter.N) != null) {
            runnable.run();
        }
    }

    public static final void run$11(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        InterfaceC1017790cU2 inflater = ((C0QLV) aRunnableS352S0100000_16.l0).getInflater();
        if (inflater instanceof AbstractC673860QOn) {
            C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2ff3, 1);
            c673850QOmLJ.LIZIZ();
        }
    }

    public static final void run$16(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        C703870RcU c703870RcU = (C703870RcU) aRunnableS352S0100000_16.l0;
        c703870RcU.l0().getMediaController().LJIIJJI(c703870RcU.u0().getSurface(), Build.DEVICE, new AObjectS103S0000000_6(0));
    }

    public static final void run$17(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        ViewTreeObserverOnDrawListenerC703990Rcg viewTreeObserverOnDrawListenerC703990Rcg = (ViewTreeObserverOnDrawListenerC703990Rcg) aRunnableS352S0100000_16.l0;
        C703930Rca c703930Rca = viewTreeObserverOnDrawListenerC703990Rcg.a.P;
        if (c703930Rca != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(c703930Rca.getCkCameraViewLikeFunction().getView().getViewTreeObserver(), viewTreeObserverOnDrawListenerC703990Rcg);
        }
    }

    public static final void run$26(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        final C702270RZu c702270RZu = (C702270RZu) aRunnableS352S0100000_16.l0;
        c702270RZu.getClass();
        Animation animationLIZ = C702340Ra1.LIZ(1.0f, 0.0f, 300L);
        animationLIZ.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Ra2
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                c702270RZu.hide(true);
            }
        });
        c702270RZu.c.startAnimation(animationLIZ);
    }

    public static final void run$3(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aRunnableS352S0100000_16.l0;
        if (mvImageChooseAdapter.getItemCount() != 0) {
            mvImageChooseAdapter.x.smoothScrollToPosition(mvImageChooseAdapter.getItemCount() - 1);
        }
    }

    public static final void run$12(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        InterfaceC1017790cU2 inflater = ((C0QLV) aRunnableS352S0100000_16.l0).getInflater();
        if (inflater instanceof AbstractC673860QOn) {
            C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d3094, 10);
            c673850QOmLJ.LIZ(R.layout.__res_0x7f0d309a, 10);
            c673850QOmLJ.LIZIZ();
        }
    }

    public static final void run$10(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        final C0QZD c0qzd = (C0QZD) aRunnableS352S0100000_16.l0;
        c0qzd.p = true;
        c0qzd.i = c0qzd.h.animate().translationX(UIUtils.dip2Px(c0qzd.getContext(), 20.0f)).alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0QZJ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                c0qzd.LIZLLL();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                c0qzd.LIZLLL();
            }
        });
        if (c0qzd.w) {
            ViewPropertyAnimator viewPropertyAnimator = c0qzd.j;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ValueAnimator valueAnimator = c0qzd.k;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        if (C0QZD.LIZJ(c0qzd.g) && c0qzd.k == null) {
            c0qzd.w = false;
            ViewPropertyAnimator listener = c0qzd.g.animate().translationX(UIUtils.dip2Px(c0qzd.getContext(), 20.0f)).alpha(0.0f).setDuration(150L).setListener(new AnimatorListenerAdapter() { // from class: X.0QZG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    c0qzd.g.setVisibility(4);
                    c0qzd.j = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    c0qzd.g.setVisibility(4);
                    c0qzd.j = null;
                }
            });
            c0qzd.j = listener;
            listener.start();
        }
    }

    public static final void run$7(ARunnableS352S0100000_16 aRunnableS352S0100000_16) {
        final C0QYY c0qyy = (C0QYY) aRunnableS352S0100000_16.l0;
        c0qyy.p = true;
        c0qyy.i = c0qyy.h.animate().translationX(UIUtils.dip2Px(C2268221DjV.LIZIZ(), 20.0f)).alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.0QYd
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                c0qyy.LJ();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                c0qyy.LJ();
            }
        });
        if (c0qyy.w) {
            ViewPropertyAnimator viewPropertyAnimator = c0qyy.j;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ValueAnimator valueAnimator = c0qyy.k;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        if (C0QYY.LIZLLL(c0qyy.g) && c0qyy.k == null) {
            c0qyy.w = false;
            ViewPropertyAnimator listener = c0qyy.g.animate().translationX(UIUtils.dip2Px(C2268221DjV.LIZIZ(), 20.0f)).alpha(0.0f).setDuration(150L).setListener(new AnimatorListenerAdapter() { // from class: X.0QYZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    c0qyy.g.setVisibility(4);
                    c0qyy.j = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    c0qyy.g.setVisibility(4);
                    c0qyy.j = null;
                }
            });
            c0qyy.j = listener;
            listener.start();
        }
    }

    public ARunnableS352S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
