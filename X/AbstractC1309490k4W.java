package X;

import Y.ACListenerS16S0200000_2;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview.TeenGeckoLottieModel;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1309490k4W implements InterfaceC1309500k4X, InterfaceC1309520k4Z {
    public final AbstractC1309480k4V LIZ;
    public C1309470k4U LIZIZ;
    public Disposable LIZJ;

    public abstract void LJIIJ(Aweme aweme, Throwable th);

    public AbstractC1309490k4W(AbstractC1309480k4V actionViewHelper) {
        Intrinsics.checkNotNullParameter(actionViewHelper, "actionViewHelper");
        this.LIZ = actionViewHelper;
    }

    public final void LJIIJJI(Aweme aweme) {
        AbstractC1309480k4V abstractC1309480k4V = this.LIZ;
        if (aweme == null) {
            return;
        }
        abstractC1309480k4V.d = aweme;
        LJIILJJIL(aweme);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ.LJIIJJI(), new ACListenerS16S0200000_2(this, aweme, 1124));
    }

    public final void LJIILJJIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJIILIIL(LIZ(aweme));
        LJIIL(LJIIIIZZ(aweme), aweme);
    }

    public final void LJIILIIL(boolean z) {
        TeenGeckoLottieModel teenGeckoLottieModel;
        C1309510k4Y c1309510k4YLIZLLL = LIZLLL();
        if (c1309510k4YLIZLLL != null) {
            if (z) {
                teenGeckoLottieModel = c1309510k4YLIZLLL.LIZ;
            } else {
                teenGeckoLottieModel = c1309510k4YLIZLLL.LIZIZ;
            }
            if (teenGeckoLottieModel != null) {
                int i = teenGeckoLottieModel.LIZJ;
                AbstractC1309480k4V abstractC1309480k4V = this.LIZ;
                LottieAnimationView lottieAnimationViewLJIIJ = abstractC1309480k4V.LJIIJ();
                if (lottieAnimationViewLJIIJ != null && lottieAnimationViewLJIIJ.isAnimating()) {
                    return;
                }
                LottieAnimationView lottieAnimationViewLJIIJ2 = abstractC1309480k4V.LJIIJ();
                if (lottieAnimationViewLJIIJ2 != null) {
                    UiExtKt.LJIILLIIL(lottieAnimationViewLJIIJ2);
                }
                ImageView imageViewLJIIIZ = abstractC1309480k4V.LJIIIZ();
                if (imageViewLJIIIZ != null) {
                    UiExtKt.LJJIFFI(imageViewLJIIIZ, true);
                }
                ImageView imageViewLJIIIZ2 = abstractC1309480k4V.LJIIIZ();
                if (imageViewLJIIIZ2 == null) {
                    return;
                }
                imageViewLJIIIZ2.setImageResource(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0127  */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0k4U, android.animation.Animator$AnimatorListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1309490k4W.LJIIIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJIIL(long j, Aweme aweme) {
        String strLJIILJJIL;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int iLJI = LJI();
        if (!C1308570k32.LIZIZ(aweme) && j > 0) {
            strLJIILJJIL = C874400YBv.LIZ(j);
        } else {
            strLJIILJJIL = UiExtKt.LJIILJJIL(iLJI);
        }
        TextView textViewLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (textViewLJIIIIZZ != null) {
            textViewLJIIIIZZ.setText(strLJIILJJIL);
        }
    }
}
