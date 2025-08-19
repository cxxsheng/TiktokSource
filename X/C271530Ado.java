package X;

import android.animation.ValueAnimator;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0Ado, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271530Ado {
    public static boolean LIZ;

    public static void LIZ(final C1161304Zk c1161304Zk, final C272780Afp c272780Afp, final FrameLayout frameLayout) {
        C1439705dY c1439705dY = c272780Afp.LIZLLL;
        if (c1439705dY != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(500L);
            c1439705dY.startAnimation(alphaAnimation);
            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0Aeu
                @Override // java.lang.Runnable
                public final void run() {
                    C1439705dY c1439705dY2;
                    C1161304Zk c1161304Zk2 = c1161304Zk;
                    C272780Afp c272780Afp2 = c272780Afp;
                    FrameLayout frameLayout2 = frameLayout;
                    if (((InterfaceC272730Afk) c1161304Zk2.LIZ(InterfaceC272730Afk.class)).Ga1() && (c1439705dY2 = c272780Afp2.LIZLLL) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout2, c1439705dY2);
                        ValueAnimator valueAnimator = c272780Afp2.LIZLLL.b;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        c272780Afp2.LIZLLL = null;
                    }
                }
            }, 500L);
        }
    }

    public static void LIZIZ(final C1161304Zk c1161304Zk, final C272780Afp c272780Afp, final FrameLayout frameLayout) {
        C1638706Na c1638706Na = c272780Afp.LIZJ;
        if (c1638706Na != null) {
            c1638706Na.LJ();
            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0Aev
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1638706Na c1638706Na2;
                    if (((InterfaceC272730Afk) c1161304Zk.LIZ(InterfaceC272730Afk.class)).Ga1() && (c1638706Na2 = c272780Afp.LIZJ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c1638706Na2);
                        c272780Afp.LIZJ.LIZIZ();
                        c272780Afp.LIZJ = null;
                    }
                }
            }, 320L);
        }
        C1774606qT.LIZIZ().LIZLLL();
        C271970AeW.LIZIZ = 0;
        C274600Ail.LJIIIZ();
        C276610Am0.LIZJ = false;
        C276610Am0.LIZLLL = null;
        ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).V41(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final X.C1161304Zk r4, final X.C272780Afp r5, com.bytedance.android.livesdk.widget.LiveVerticalViewPager r6, final android.widget.FrameLayout r7, com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource r8) {
        /*
            X.06XA r0 = X.C06XA.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lf
            return
        Lf:
            if (r5 != 0) goto L12
            return
        L12:
            X.06Na r0 = r5.LIZJ
            if (r0 == 0) goto L19
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r7, r0)
        L19:
            android.app.Activity r0 = r4.LJIIJJI
            if (r0 == 0) goto Lc4
            boolean r0 = X.C274600Ail.LJ()
            if (r0 == 0) goto Le3
            X.06Nd r2 = new X.06Nd
            android.app.Activity r0 = r4.LJIIJJI
            r2.<init>(r0, r6)
            android.content.Context r1 = X.C1621630sBy.LJI()
            r0 = 1096810496(0x41600000, float:14.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r2.LJFF(r0)
            r0 = -1
            r2.setRepeatCount(r0)
            X.0AiE r0 = new X.0AiE
            r0.<init>()
            r2.setAnimatorListener(r0)
            r5.LIZJ = r2
        L46:
            boolean r0 = X.C274600Ail.LJ()
            java.lang.String r2 = "images/"
            if (r0 == 0) goto Lda
            X.06Na r1 = r5.LIZJ
            java.lang.String r0 = "Gesture_SlideUp_Op_No_Fade_Out.json"
            r1.LIZJ(r0, r2)
        L55:
            X.06Na r1 = r5.LIZJ
            r0 = 2131865454(0x7f11af6e, float:1.9364894E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setDestText(r0)
            java.lang.String r0 = "RoomSessionTaskConst_live_room_inner_feed_data"
            com.bytedance.android.livesdk.room.data.LiveContext r0 = r4.LIZIZ(r0)
            X.0Ae2 r0 = (X.C271670Ae2) r0
            com.bytedance.android.livesdk.live.LiveInnerCommonController r0 = r0.LJJII
            com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy r3 = r0.LIZ()
            com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource r0 = com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource.STRATEGY_TRIGGER
            if (r8 != r0) goto Lc7
            X.09mk r0 = r3.LJIILJJIL
            r2 = 0
            if (r0 == 0) goto Lc5
            java.lang.String r0 = r0.d
        L7a:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lc7
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C274600Ail.LJII
            if (r0 == 0) goto L89
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r0, r2)
            X.C274600Ail.LJII = r2
        L89:
            X.06Na r1 = r5.LIZJ
            X.09mk r0 = r3.LJIILJJIL
            if (r0 == 0) goto L91
            java.lang.String r2 = r0.d
        L91:
            r1.setDestText(r2)
        L94:
            X.06Na r0 = r5.LIZJ
            r0.LIZLLL()
            X.06Na r1 = r5.LIZJ
            X.0AfK r0 = new X.0AfK
            r0.<init>()
            r1.setClickListener(r0)
            X.06Na r0 = r5.LIZJ
            r7.addView(r0)
            X.06qT r0 = X.C1774606qT.LIZIZ()
            r0.LIZ()
            java.lang.String r1 = r4.LJ
            java.lang.String r0 = r4.LJFF
            X.C274600Ail.LJII(r1, r0, r8)
            r1 = 1
            X.C271530Ado.LIZ = r1
            java.lang.Class<X.0AfN> r0 = X.InterfaceC272500AfN.class
            X.0nb7 r0 = r4.LIZ(r0)
            X.0AfN r0 = (X.InterfaceC272500AfN) r0
            r0.V41(r1)
        Lc4:
            return
        Lc5:
            r0 = r2
            goto L7a
        Lc7:
            boolean r0 = X.C274600Ail.LJ()
            if (r0 == 0) goto L94
            X.06Na r1 = r5.LIZJ
            r0 = 2131865456(0x7f11af70, float:1.9364898E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setDestText(r0)
            goto L94
        Lda:
            X.06Na r1 = r5.LIZJ
            java.lang.String r0 = "Gesture_SlideUp.json"
            r1.LIZJ(r0, r2)
            goto L55
        Le3:
            X.06Na r1 = new X.06Na
            android.app.Activity r0 = r4.LJIIJJI
            r1.<init>(r0)
            r5.LIZJ = r1
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271530Ado.LIZJ(X.04Zk, X.0Afp, com.bytedance.android.livesdk.widget.LiveVerticalViewPager, android.widget.FrameLayout, com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource):void");
    }
}
