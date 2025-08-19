package Y;

import X.C1858740yMP;
import X.C1859020yMr;
import X.C1859830yOA;
import X.C1861990yRe;
import X.InterfaceC1826820xWv;
import X.InterfaceC1854170yF2;
import android.animation.Animator;
import com.ss.android.ugc.aweme.feed.ui.FeedShareIconView;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.sticker.widget.CheckableImageView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Set;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ARunnableS372S0100000_36 implements Runnable {
    public final int $t;
    public Object l0;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        ((FeedShareIconView) aRunnableS372S0100000_36.l0).LIZ();
    }

    public static final void run$10(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        C1859020yMr c1859020yMr = (C1859020yMr) aRunnableS372S0100000_36.l0;
        if (!c1859020yMr.F) {
            EventBusWrapper.register(c1859020yMr);
        }
    }

    public static final void run$11(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        C1859020yMr c1859020yMr = (C1859020yMr) aRunnableS372S0100000_36.l0;
        c1859020yMr.getClass();
        EventBusWrapper.register(c1859020yMr);
    }

    public static final void run$12(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        C1859020yMr c1859020yMr = (C1859020yMr) aRunnableS372S0100000_36.l0;
        c1859020yMr.getClass();
        EventBusWrapper.unregister(c1859020yMr);
    }

    public static final void run$13(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) aRunnableS372S0100000_36.l0;
        imTextTitleBar.LIZIZ(true);
        imTextTitleBar.V = false;
    }

    public static final void run$2(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        FeedShareIconView feedShareIconView = (FeedShareIconView) aRunnableS372S0100000_36.l0;
        feedShareIconView.LIZLLL(false);
        feedShareIconView.d = feedShareIconView.e;
    }

    public static final void run$4(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        ((FeedShareIconView) aRunnableS372S0100000_36.l0).LIZLLL(true);
    }

    public static final void run$5(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        ((C1859830yOA) aRunnableS372S0100000_36.l0).getClass();
        C1861990yRe.LJFF().LJI(0);
    }

    public static final void run$7(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        InterfaceC1826820xWv interfaceC1826820xWv = ((CheckableImageView) aRunnableS372S0100000_36.l0).a;
        if (interfaceC1826820xWv != null) {
            interfaceC1826820xWv.onAnimationEnd();
        }
    }

    public static final void run$8(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        C1858740yMP c1858740yMP = (C1858740yMP) aRunnableS372S0100000_36.l0;
        c1858740yMP.getClass();
        EventBusWrapper.unregister(c1858740yMP);
    }

    public static final void run$9(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        C1858740yMP c1858740yMP = (C1858740yMP) aRunnableS372S0100000_36.l0;
        c1858740yMP.getClass();
        EventBusWrapper.register(c1858740yMP);
    }

    public static final void run$0(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        InterfaceC1854170yF2 interfaceC1854170yF2;
        final FeedShareIconView feedShareIconView = (FeedShareIconView) aRunnableS372S0100000_36.l0;
        Animator animator = feedShareIconView.i;
        if ((animator != null && animator.isRunning()) || (interfaceC1854170yF2 = feedShareIconView.n) == null) {
            return;
        }
        Animator animatorLJII = interfaceC1854170yF2.LJII(feedShareIconView.a, feedShareIconView.b, feedShareIconView.c);
        feedShareIconView.i = animatorLJII;
        if (animatorLJII == null) {
            return;
        }
        TimonTransmit.android_animation_Animator_addListener(animatorLJII, new Animator.AnimatorListener() { // from class: X.0yF4
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                FeedShareIconView feedShareIconView2 = feedShareIconView;
                feedShareIconView2.e = false;
                if (feedShareIconView2.f) {
                    C1232170i3o.LIZ.getClass();
                    C1232170i3o.LIZIZ--;
                    feedShareIconView.f = false;
                }
            }
        });
        feedShareIconView.i.start();
    }

    public static final void run$1(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        final InterfaceC1854170yF2 interfaceC1854170yF2;
        final FeedShareIconView feedShareIconView = (FeedShareIconView) aRunnableS372S0100000_36.l0;
        Animator animator = feedShareIconView.h;
        if ((animator != null && animator.isRunning()) || (interfaceC1854170yF2 = feedShareIconView.n) == null) {
            return;
        }
        Animator animatorLJFF = interfaceC1854170yF2.LJFF(feedShareIconView.a, feedShareIconView.b, feedShareIconView.c);
        feedShareIconView.h = animatorLJFF;
        if (animatorLJFF == null) {
            return;
        }
        TimonTransmit.android_animation_Animator_addListener(animatorLJFF, new Animator.AnimatorListener() { // from class: X.0yF5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                feedShareIconView.e = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                feedShareIconView.h = null;
                interfaceC1854170yF2.LIZJ();
            }
        });
        feedShareIconView.h.start();
    }

    public static final void run$6(ARunnableS372S0100000_36 aRunnableS372S0100000_36) {
        ((C1859830yOA) aRunnableS372S0100000_36.l0).getClass();
        NormalGroupRecommendManager.LIZ.getClass();
        NormalGroupRecommendManager.LIZIZ().setValue(null);
        ((Set) NormalGroupRecommendManager.LIZJ.getValue()).clear();
        NormalGroupRecommendManager.LIZLLL = false;
        C1861990yRe.LJFF().LJI(0);
    }

    public ARunnableS372S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
