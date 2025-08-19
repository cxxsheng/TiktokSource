package Y;

import X.C06HS;
import X.C1621630sBy;
import X.C1623206Hb;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ARunnableS9S0310000_3 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS9S0310000_3 aRunnableS9S0310000_3) {
        int iLIZJ;
        final RoomTopRightBannerEvent roomTopRightBannerEvent = (RoomTopRightBannerEvent) aRunnableS9S0310000_3.l0;
        View view = (View) aRunnableS9S0310000_3.l1;
        boolean z = aRunnableS9S0310000_3.z3;
        final C06HS c06hs = (C06HS) aRunnableS9S0310000_3.l2;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
        int status = roomTopRightBannerEvent.getStatus();
        if (status != 0) {
            if (status != 1) {
                iLIZJ = 0;
            } else {
                iLIZJ = -C1621630sBy.LIZJ(109.0f);
            }
        } else {
            iLIZJ = C1621630sBy.LIZJ(109.0f);
        }
        Animator animatorLJFF = C1623206Hb.LJFF(view, roomTopRightBannerEvent, iLIZJ, z, roomTopRightBannerEvent.getAnimationTime());
        if (animatorLJFF != null) {
            c06hs.b2(8);
            animatorSet.play(animatorLJFF);
            animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
            animatorSet.setInterpolator(new AccelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.06Hj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator, boolean z2) {
                    if (roomTopRightBannerEvent.getStatus() == 1) {
                        c06hs.b2(8);
                    } else {
                        c06hs.b2(0);
                    }
                }
            });
            animatorSet.start();
        }
    }

    public static final void run$1(ARunnableS9S0310000_3 aRunnableS9S0310000_3) {
        int iLIZJ;
        final RoomTopRightBannerEvent roomTopRightBannerEvent = (RoomTopRightBannerEvent) aRunnableS9S0310000_3.l0;
        View view = (View) aRunnableS9S0310000_3.l1;
        boolean z = aRunnableS9S0310000_3.z3;
        final C06HS c06hs = (C06HS) aRunnableS9S0310000_3.l2;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
        int status = roomTopRightBannerEvent.getStatus();
        if (status != 0) {
            if (status != 1) {
                iLIZJ = 0;
            } else {
                iLIZJ = -C1621630sBy.LIZJ(109.0f);
            }
        } else {
            iLIZJ = C1621630sBy.LIZJ(109.0f);
        }
        Animator animatorLJFF = C1623206Hb.LJFF(view, roomTopRightBannerEvent, iLIZJ, z, roomTopRightBannerEvent.getAnimationTime());
        c06hs.b2(8);
        if (animatorLJFF != null) {
            animatorSet.play(animatorLJFF);
            animatorSet.setDuration(roomTopRightBannerEvent.getAnimationTime());
            animatorSet.setInterpolator(new AccelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.06Hk
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator, boolean z2) {
                    if (roomTopRightBannerEvent.getStatus() == 1) {
                        c06hs.b2(8);
                    } else {
                        c06hs.b2(0);
                    }
                }
            });
            animatorSet.start();
        }
    }

    public ARunnableS9S0310000_3(RoomTopRightBannerEvent roomTopRightBannerEvent, View view, boolean z, C06HS c06hs, int i) {
        this.$t = i;
        this.l0 = roomTopRightBannerEvent;
        this.l1 = view;
        this.z3 = z;
        this.l2 = c06hs;
    }
}
