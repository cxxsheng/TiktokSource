package X;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.exview.ExView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vZS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751510vZS implements InterfaceC1751530vZU {
    public final View LIZ;
    public final ViewGroup LIZIZ;
    public final ProgressBar LIZJ;
    public final ExView LIZLLL;
    public final AutoRTLImageView LJ;
    public final DuxTextView LJFF;
    public final ExView LJI;
    public C1833610xhs LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;

    public final void LIZIZ(boolean z) {
        AnimationDrawable animationDrawable;
        AnimationDrawable animationDrawable2;
        Drawable background = null;
        if (z) {
            AutoRTLImageView autoRTLImageView = this.LJ;
            if (autoRTLImageView != null) {
                autoRTLImageView.setBackgroundResource(this.LJIIJ);
            }
            AutoRTLImageView autoRTLImageView2 = this.LJ;
            if (autoRTLImageView2 != null) {
                background = autoRTLImageView2.getBackground();
            }
            if ((background instanceof AnimationDrawable) && (animationDrawable2 = (AnimationDrawable) background) != null) {
                animationDrawable2.start();
                return;
            }
            return;
        }
        AutoRTLImageView autoRTLImageView3 = this.LJ;
        if (autoRTLImageView3 != null) {
            background = autoRTLImageView3.getBackground();
        }
        if ((background instanceof AnimationDrawable) && (animationDrawable = (AnimationDrawable) background) != null) {
            animationDrawable.stop();
        }
        AutoRTLImageView autoRTLImageView4 = this.LJ;
        if (autoRTLImageView4 == null) {
            return;
        }
        autoRTLImageView4.setBackgroundResource(this.LJIIJJI);
    }

    public C1751510vZS(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LJIIJ = R.drawable.im_sky_eye_voice_animate;
        this.LJIIJJI = R.drawable.im_ic_rvoice_play;
        this.LIZIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a80);
        this.LIZJ = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.progress_bar);
        this.LIZLLL = (ExView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._40x_res_0x7f0ac8e4);
        this.LJ = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._40b_res_0x7f0ac8ce);
        this.LJFF = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_0_res_0x7f0a2066);
        this.LJI = (ExView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vtq);
    }

    @Override // X.InterfaceC1751530vZU
    public final void LIZ(C1751290vZ6 c1751290vZ6) {
        AudioPlayStatus audioPlayStatus;
        if (c1751290vZ6 != null && (audioPlayStatus = c1751290vZ6.LIZJ) != null) {
            float f = 0.0f;
            switch (C1751220vYz.LIZ[audioPlayStatus.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    LIZIZ(true);
                    this.LJIIIIZZ = 0.0f;
                    ProgressBar progressBar = this.LIZJ;
                    if (progressBar != null) {
                        progressBar.setProgress(0);
                        break;
                    }
                    break;
                case 4:
                    C1751420vZJ c1751420vZJ = c1751290vZ6.LJ;
                    if (c1751420vZJ != null) {
                        f = c1751420vZJ.LIZLLL;
                    }
                    if (f > this.LJIIIZ) {
                        this.LJIIIZ = f;
                    }
                    this.LJIIIIZZ = f;
                    ProgressBar progressBar2 = this.LIZJ;
                    if (progressBar2 != null) {
                        progressBar2.setProgress((int) (100 * f));
                        break;
                    }
                    break;
                case 5:
                    LIZIZ(false);
                    break;
                case 6:
                case 7:
                case 8:
                    if (c1751290vZ6.LIZJ == AudioPlayStatus.PLAY_ON_COMPLETE) {
                        this.LJIIIZ = 1.0f;
                    }
                    this.LJIIIIZZ = 0.0f;
                    ProgressBar progressBar3 = this.LIZJ;
                    if (progressBar3 != null) {
                        progressBar3.setProgress(0);
                    }
                    LIZIZ(false);
                    break;
            }
        }
    }
}
