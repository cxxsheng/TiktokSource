package X;

import Y.ARunnableS6S0210000_3;
import Y.ARunnableS9S0310000_3;
import Y.AUListenerS1S0102000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.06Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1623206Hb {
    public static int LIZ = 1;
    public static int LIZIZ = 1;

    public static int LIZ(boolean z) {
        if (z) {
            return LIZIZ;
        }
        return LIZ;
    }

    public static void LIZIZ(C1623306Hc c1623306Hc, C06HS c06hs, boolean z) {
        View view;
        if (!C1623506He.LIZ.getValue().booleanValue() || (view = c1623306Hc.LIZ) == null) {
            return;
        }
        UIUtils.updateLayout(view, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d62), -2);
        TimonTransmit.android_view_View_post(c1623306Hc.LIZ, new ARunnableS6S0210000_3(c1623306Hc, c06hs, z, 0));
    }

    public static void LIZJ(C1623106Ha c1623106Ha, C06HS c06hs, boolean z) {
        if (!C1623506He.LIZ.getValue().booleanValue()) {
            return;
        }
        View view = c1623106Ha.LIZIZ;
        View view2 = c1623106Ha.LIZJ;
        if (view != null && view2 != null) {
            UIUtils.updateLayoutMargin(view, -3, -3, 0, -3);
            UIUtils.updateLayout(view2, 0, 0);
            TimonTransmit.android_view_View_post(view2, new ARunnableS6S0210000_3(c1623106Ha, c06hs, z, 1));
        }
    }

    public static void LIZLLL(C1623106Ha c1623106Ha, C06HS c06hs, boolean z) {
        View view = c1623106Ha.LIZJ;
        if (view != null) {
            UIUtils.updateLayout(view, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c6c), -1);
        }
        c06hs.b2(8);
        RoomTopRightBannerEvent roomTopRightBannerEvent = new RoomTopRightBannerEvent();
        roomTopRightBannerEvent.setStatus(1);
        roomTopRightBannerEvent.setAnimationTime(250L);
        View view2 = c1623106Ha.LIZIZ;
        TimonTransmit.android_view_View_post(view2, new ARunnableS9S0310000_3(roomTopRightBannerEvent, view2, z, c06hs, 0));
    }

    public static void LJ(RoomTopRightBannerEvent roomTopRightBannerEvent, C1623306Hc c1623306Hc, C06HS c06hs, boolean z) {
        View view = c1623306Hc.LIZ;
        if (view != null && c06hs != null) {
            TimonTransmit.android_view_View_post(view, new ARunnableS9S0310000_3(roomTopRightBannerEvent, view, z, c06hs, 1));
        }
    }

    public static Animator LJFF(View view, RoomTopRightBannerEvent roomTopRightBannerEvent, int i, final boolean z, long j) {
        int width;
        if (view == null) {
            return null;
        }
        final int status = roomTopRightBannerEvent.getStatus();
        int i2 = -i;
        if (i2 > 0) {
            width = C1621630sBy.LIZJ(21.0f);
        } else {
            width = view.getLayoutParams().width;
            if (width == -2 || width == -1) {
                width = view.getWidth();
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0102000_1(i2, width, (Object) view, 0));
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.06Hf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2 = z;
                int i3 = status;
                if (z2) {
                    C1623206Hb.LIZIZ = i3;
                } else {
                    C1623206Hb.LIZ = i3;
                }
            }
        }, j);
        return valueAnimatorOfFloat;
    }
}
