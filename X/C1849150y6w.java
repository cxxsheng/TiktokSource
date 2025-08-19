package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleContentMaxLength;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import t.TimonTransmit;

/* renamed from: X.0y6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849150y6w implements InterfaceC1066480dkZ {
    public static final int LJIILL;
    public final C1849180y6z LIZ;
    public LinearLayout LIZIZ;
    public FrameLayout LIZJ;
    public ImageView LIZLLL;
    public ViewGroup LJ;
    public View LJFF;
    public IEmojiChoosePanel LJI;
    public C1074880dy7 LJII;
    public final EditText LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public final int LJIILIIL;
    public ViewTreeObserverOnGlobalLayoutListenerC2283031EHq LJIILJJIL;

    @Override // X.InterfaceC1066480dkZ
    public final void LIZIZ(int i) {
    }

    @Override // X.InterfaceC1066480dkZ
    public final Emoji LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1066480dkZ
    public final boolean LIZ() {
        if (!this.LJIIIZ && !this.LJIIJ) {
            return false;
        }
        LIZJ(false);
        return true;
    }

    static {
        Lazy lazy = IMTickleContentMaxLength.LIZ;
        LJIILL = ((Number) IMTickleContentMaxLength.LIZ.getValue()).intValue();
    }

    @Override // X.InterfaceC1066480dkZ
    public final int LJ() {
        int iDp2px;
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null) {
            iDp2px = viewGroup.getMeasuredHeight();
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(80);
        }
        return iDp2px + this.LJIIL;
    }

    @Override // X.InterfaceC1066480dkZ
    public final void onDestroy() {
        IEmojiChoosePanel iEmojiChoosePanel = this.LJI;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onDestroy();
        }
        this.LJI = null;
        ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq = this.LJIILJJIL;
        if (viewTreeObserverOnGlobalLayoutListenerC2283031EHq != null) {
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZIZ();
        }
        this.LJIILJJIL = null;
    }

    public final void LJFF() {
        KeyboardUtils.dismissKeyboard(this.LJIIIIZZ);
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissKeyboard fadeOutKeyboardOrEmoji isEmojiPanelShow: ");
        sb.append(this.LJIIIZ);
        sb.append(" isKeyBoardShow: ");
        sb.append(this.LJIIJ);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LJIIJ = false;
        this.LJIIIZ = false;
        LJII(false);
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), 0);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 104));
            valueAnimatorOfInt.setDuration(100L);
            valueAnimatorOfInt.start();
        }
        this.LJIIJJI = false;
        InterfaceC1739370vFs interfaceC1739370vFs = this.LIZ.LJFF;
        if (interfaceC1739370vFs != null) {
            interfaceC1739370vFs.LIZIZ(0, false);
        }
        ViewGroup viewGroup = this.LJ;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public final void LJI(boolean z) {
        int i;
        ImageView imageView = this.LIZLLL;
        if (imageView != null) {
            if (z) {
                i = R.drawable.im_ic_panel_keyboard;
            } else {
                i = R.drawable.im_ic_panel_sticker;
            }
            imageView.setImageResource(i);
        }
    }

    public final void LJII(boolean z) {
        if (z) {
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null) {
                TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.07mR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate;
                        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
                        ViewPropertyAnimator viewPropertyAnimatorAlpha;
                        ViewPropertyAnimator duration;
                        FrameLayout frameLayout2 = this.a.LIZJ;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(0);
                        }
                        FrameLayout frameLayout3 = this.a.LIZJ;
                        if (frameLayout3 != null) {
                            frameLayout3.setTranslationY(frameLayout3.getHeight());
                        }
                        FrameLayout frameLayout4 = this.a.LIZJ;
                        if (frameLayout4 != null) {
                            frameLayout4.setAlpha(0.0f);
                        }
                        FrameLayout frameLayout5 = this.a.LIZJ;
                        if (frameLayout5 != null && (viewPropertyAnimatorAnimate = frameLayout5.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationY.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                            duration.start();
                        }
                    }
                }, 50L);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout2, new Runnable() { // from class: X.07mS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                float height;
                ViewPropertyAnimator viewPropertyAnimatorAlpha;
                ViewPropertyAnimator duration;
                FrameLayout frameLayout3 = this.a.LIZJ;
                if (frameLayout3 != null) {
                    frameLayout3.setTranslationY(0.0f);
                }
                FrameLayout frameLayout4 = this.a.LIZJ;
                if (frameLayout4 != null) {
                    frameLayout4.setAlpha(1.0f);
                }
                FrameLayout frameLayout5 = this.a.LIZJ;
                if (frameLayout5 != null && (viewPropertyAnimatorAnimate = frameLayout5.animate()) != null) {
                    FrameLayout frameLayout6 = this.a.LIZJ;
                    if (frameLayout6 != null) {
                        height = frameLayout6.getHeight();
                    } else {
                        height = 0.0f;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(height);
                    if (viewPropertyAnimatorTranslationY != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationY.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                        duration.start();
                    }
                }
            }
        }, 50L);
    }

    @Override // X.InterfaceC1066480dkZ
    public final void LIZJ(boolean z) {
        if (this.LJIIIZ || this.LJIIJ) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dismissKeyboard hideEmojiOrKeyboardPanel isEmojiPanelShow: ");
            sb.append(this.LJIIIZ);
            sb.append(" isKeyBoardShow: ");
            sb.append(this.LJIIJ);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            LJFF();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e3 A[PHI: r0
      0x00e3: PHI (r0v45 com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig) = 
      (r0v44 com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig)
      (r0v58 com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig)
     binds: [B:17:0x00cb, B:19:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1849150y6w(X.C1849180y6z r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1849150y6w.<init>(X.0y6z):void");
    }
}
