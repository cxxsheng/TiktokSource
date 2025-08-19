package X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132710fTO extends AbstractC1132730fTQ {
    public final View LIZ;
    public final TextView LIZIZ;
    public final AnimationDelegate LIZJ;
    public final AnimationDelegate LIZLLL;
    public final AnimationDelegate LJ;
    public Animator.AnimatorListener LJFF;
    public final View LJI;
    public final ViewOnClickListenerC1129930fOu LJII;
    public final SimpleRoundProgress LJIIIIZZ;
    public final ViewOnClickListenerC1129930fOu LJIIIZ;
    public final C1129560fOJ LJIIJ;
    public final C1132800fTX LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final C1132740fTR LJIILJJIL;

    @Override // X.AbstractC1132730fTQ
    public final AbstractC1132730fTQ LIZIZ() {
        return this.LJIIIZ.getCurShowingLayoutHolder();
    }

    public final boolean LJI() {
        if (!this.LIZJ.LJ() && !this.LIZLLL.LJ() && !this.LJ.LJ()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1132730fTQ
    public final void LIZJ() {
        super.LIZJ();
        if (this.LIZJ.LJ()) {
            this.LIZJ.LJFF();
            this.LIZJ.LJIIJ();
        }
        if (this.LIZLLL.LJ()) {
            this.LIZLLL.LJFF();
            this.LIZLLL.LJIIJ();
        }
        if (this.LJ.LJ()) {
            this.LJ.LJFF();
            this.LJ.LJIIJ();
        }
        UIUtils.setViewVisibility(this.LIZIZ, 8);
        this.LIZJ.LJIIJJI(8);
        this.LIZLLL.LJIIJJI(8);
        this.LJ.LJIIJJI(8);
    }

    @Override // X.AbstractC1132730fTQ
    public final void LJ(AbstractC1132730fTQ abstractC1132730fTQ) {
        this.LJIIIZ.setCurShowingLayoutHolder(abstractC1132730fTQ);
    }

    public final void LJII(C1129790fOg c1129790fOg) {
        String str;
        String str2;
        String str3;
        String str4;
        if (c1129790fOg.LJIIL) {
            if (c1129790fOg.LJIILIIL) {
                str3 = "enhance_hand_play_lottie.json";
                str4 = "enhance_hand_play_lottie_image";
            } else {
                str3 = "enhance_auto_play_lottie.json";
                str4 = "enhance_auto_play_lottie_images";
            }
            this.LJ.LJIIIIZZ(str3);
            this.LJ.LJIIIZ(str4);
            this.LIZLLL.LJIIJJI(8);
            this.LJ.LJIIJJI(0);
            this.LIZJ.LJIIJJI(8);
            this.LJ.LJI();
        } else if (c1129790fOg.LJIIJJI) {
            if (c1129790fOg.LJIIJ) {
                str = "ad_coins_ad_vv_open_red_packet.json";
                str2 = "ad_coins_ad_vv_open_red_packet";
            } else {
                str = "ad_coins_open_red_packet.json";
                str2 = "ad_coins_open_red_packet";
            }
            this.LJ.LJIIIIZZ(str);
            this.LJ.LJIIIZ(str2);
            this.LIZLLL.LJIIJJI(8);
            this.LJ.LJIIJJI(0);
            this.LIZJ.LJIIJJI(8);
            this.LJ.LJI();
        } else {
            this.LIZJ.LJIIIIZZ(this.LJIIL);
            this.LIZJ.LJIIIZ(this.LJIILIIL);
            this.LIZLLL.LJIIJJI(8);
            this.LJ.LJIIJJI(8);
            this.LIZJ.LJIIJJI(0);
            this.LIZJ.LJI();
            C1132800fTX c1132800fTX = this.LJIIJJI;
            c1132800fTX.getClass();
            c1132800fTX.LIZ.LIZ(c1129790fOg);
        }
        ALog.i("OpenRedpacketLayoutHolder", "playDefaultRedPacketLottieAnimation");
    }

    public final void LJFF(ViewGroup viewGroup, final AnimationDelegate animationDelegate, String str) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = (TextureViewSurfaceTextureListenerC2349141Gqj) viewGroup.findViewWithTag(str);
        if (textureViewSurfaceTextureListenerC2349141Gqj == null) {
            textureViewSurfaceTextureListenerC2349141Gqj = new TextureViewSurfaceTextureListenerC2349141Gqj(viewGroup.getContext());
            textureViewSurfaceTextureListenerC2349141Gqj.setTag(str);
            textureViewSurfaceTextureListenerC2349141Gqj.setMaxFrameRate(30.0d);
            viewGroup.addView(textureViewSurfaceTextureListenerC2349141Gqj, 0, new ViewGroup.LayoutParams(-1, -1));
        }
        animationDelegate.getClass();
        animationDelegate.LIZJ = textureViewSurfaceTextureListenerC2349141Gqj;
        textureViewSurfaceTextureListenerC2349141Gqj.setAutoPlay(true);
        ((CopyOnWriteArrayList) textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LIZIZ.LIZIZ).add(new C1139460feH() { // from class: X.0feD
            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZ(C1139500feL c1139500feL) {
                Iterator<InterfaceC1139450feG> it = animationDelegate.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c1139500feL);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZIZ(C1139500feL c1139500feL) {
                Iterator<InterfaceC1139450feG> it = animationDelegate.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(c1139500feL);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LIZJ(C1139470feI c1139470feI) {
                Iterator<InterfaceC1139450feG> it = animationDelegate.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(c1139470feI);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJ(C1139500feL c1139500feL) {
                Iterator<InterfaceC1139450feG> it = animationDelegate.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LJ(c1139500feL);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJFF(C1139500feL c1139500feL) {
                Iterator<InterfaceC1139450feG> it = animationDelegate.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LJFF(c1139500feL);
                }
            }

            @Override // X.C1139460feH, X.InterfaceC1139450feG
            public final void LJI(C1139500feL c1139500feL) {
                Iterator<InterfaceC1139450feG> it = animationDelegate.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().LJI(c1139500feL);
                }
            }
        });
        animationDelegate.LIZ(this.LJIILJJIL);
    }

    public C1132710fTO(View view, View view2, ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu, SimpleRoundProgress simpleRoundProgress) {
        AnimationDelegate animationDelegate = new AnimationDelegate();
        this.LIZJ = animationDelegate;
        AnimationDelegate animationDelegate2 = new AnimationDelegate();
        this.LIZLLL = animationDelegate2;
        AnimationDelegate animationDelegate3 = new AnimationDelegate();
        this.LJ = animationDelegate3;
        this.LJIIL = "home_feed_packet_open_new_UI_new_lottie.json";
        this.LJIILIIL = "new_open_red_packet_images";
        C1132740fTR c1132740fTR = new C1132740fTR(this);
        this.LJIILJJIL = c1132740fTR;
        this.LIZ = view;
        this.LJI = view2;
        this.LJII = viewOnClickListenerC1129930fOu;
        this.LJIIIZ = viewOnClickListenerC1129930fOu;
        this.LJIIIIZZ = simpleRoundProgress;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0et_res_0x7f0aac25);
        this.LIZIZ = textView;
        LottieAnimationView lottieView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.skw);
        LottieAnimationView lottieView2 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_b_res_0x7f0aab48);
        if (C01BG.LIZ() && !C1138880fdL.LIZIZ.LIZ()) {
            ALog.i("OpenRedpacketLayoutHolder", "use AnimaX engine");
            UIUtils.setViewVisibility(lottieView, 8);
            ViewGroup viewGroup = (ViewGroup) view;
            LJFF(viewGroup, animationDelegate, "open");
            UIUtils.setViewVisibility(lottieView2, 8);
            LJFF(viewGroup, animationDelegate2, "template");
        } else {
            ALog.i("OpenRedpacketLayoutHolder", "use lottie engine");
            Intrinsics.checkNotNullParameter(lottieView, "lottieView");
            animationDelegate.LIZIZ = lottieView;
            animationDelegate.LIZ(c1132740fTR);
            Intrinsics.checkNotNullParameter(lottieView2, "lottieView");
            animationDelegate2.LIZIZ = lottieView2;
            animationDelegate2.LIZ(c1132740fTR);
        }
        LottieAnimationView lottieView3 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sjz);
        Intrinsics.checkNotNullParameter(lottieView3, "lottieView");
        animationDelegate3.LIZIZ = lottieView3;
        animationDelegate3.LIZ(c1132740fTR);
        this.LJIIJ = new C1129560fOJ(simpleRoundProgress);
        this.LJIIJJI = new C1132800fTX(viewOnClickListenerC1129930fOu, textView);
    }
}
