package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieListener;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1EoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296751EoQ extends C872740Y5l {
    public LottieDrawable LJJIZ;

    @Override // X.C872770Y5o
    public final void LJIIL() {
        LJIILLIIL(true);
    }

    @Override // X.C872770Y5o
    public final void LJIILJJIL(boolean z) {
        LJIIZILJ(z);
    }

    @Override // X.C872770Y5o
    public final void LJIILIIL(View view) {
        LJIILLIIL(false);
    }

    @Override // X.C872740Y5l, X.C872770Y5o
    public final void LJIILL(boolean z) {
        super.LJIILL(z);
        LJIIZILJ(z);
    }

    public final void LJIILLIIL(boolean z) {
        LottieDrawable lottieDrawable = this.LJJIZ;
        if (lottieDrawable != null) {
            ImageView imageView = this.LJJ;
            if (imageView != null) {
                imageView.setImageDrawable(lottieDrawable);
            }
        } else {
            ImageView imageView2 = this.LJJ;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f082d02);
            }
        }
        LottieDrawable lottieDrawable2 = this.LJJIZ;
        if (lottieDrawable2 != null) {
            lottieDrawable2.endAnimation();
            if (z) {
                if (lottieDrawable2.getFrame() != ((int) lottieDrawable2.getMaxFrame())) {
                    lottieDrawable2.setSpeed(1.0f);
                    lottieDrawable2.start();
                    return;
                }
                return;
            }
            if (lottieDrawable2.getFrame() == ((int) lottieDrawable2.getMinFrame())) {
                return;
            }
            lottieDrawable2.setSpeed(-1.0f);
            lottieDrawable2.start();
        }
    }

    public final void LJIIZILJ(boolean z) {
        LottieDrawable lottieDrawable = this.LJJIZ;
        if (lottieDrawable != null) {
            ImageView imageView = this.LJJ;
            if (imageView != null) {
                imageView.setImageDrawable(lottieDrawable);
            }
        } else {
            ImageView imageView2 = this.LJJ;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f082d02);
            }
        }
        LottieDrawable lottieDrawable2 = this.LJJIZ;
        if (lottieDrawable2 != null) {
            if (lottieDrawable2.isAnimating()) {
                if (z) {
                    if (lottieDrawable2.getSpeed() == -1.0f) {
                        lottieDrawable2.endAnimation();
                        lottieDrawable2.setFrame((int) lottieDrawable2.getMaxFrame());
                    }
                } else if (lottieDrawable2.getSpeed() == 1.0f) {
                    lottieDrawable2.endAnimation();
                    lottieDrawable2.setFrame((int) lottieDrawable2.getMinFrame());
                }
            } else if (z) {
                lottieDrawable2.setFrame((int) lottieDrawable2.getMaxFrame());
            } else {
                lottieDrawable2.setFrame((int) lottieDrawable2.getMinFrame());
            }
        }
        ImageView imageView3 = this.LJJ;
        if (imageView3 != null) {
            imageView3.setSelected(z);
        }
    }

    public C2296751EoQ(Context context, View view, final ImageView imageView, TextView textView, C864630XpC c864630XpC, Integer num) {
        ViewGroup.LayoutParams layoutParams;
        String str;
        super(context, view, imageView, textView, c864630XpC, num);
        if (context != null) {
            if (C0Z8X.LIZ(context)) {
                str = "like_dark_highlight.json";
            } else {
                str = "like_light_highlight.json";
            }
            LottieCompositionFactory.fromAsset(context, str).addListener(new LottieListener() { // from class: X.1EoR
                /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
                @Override // com.airbnb.lottie.LottieListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onResult(java.lang.Object r4) {
                    /*
                        r3 = this;
                        com.airbnb.lottie.LottieComposition r4 = (com.airbnb.lottie.LottieComposition) r4
                        com.airbnb.lottie.LottieDrawable r1 = new com.airbnb.lottie.LottieDrawable
                        r1.<init>()
                        r1.setComposition(r4)
                        X.1EoQ r0 = r3.LIZ
                        r0.LJJIZ = r1
                        android.widget.ImageView r0 = r2
                        if (r0 == 0) goto L15
                        r0.setImageDrawable(r1)
                    L15:
                        X.1EoQ r2 = r3.LIZ
                        java.lang.Integer r0 = r2.LJJIIZ
                        if (r0 == 0) goto L26
                        int r0 = r0.intValue()
                        r1 = 1
                        if (r0 != r1) goto L26
                    L22:
                        r2.LJIILL(r1)
                        return
                    L26:
                        r1 = 0
                        goto L22
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2296761EoR.onResult(java.lang.Object):void");
                }
            });
        }
        if (num != null && (layoutParams = imageView.getLayoutParams()) != null) {
            int iDip2Px = (int) UIUtils.dip2Px(context, num.intValue());
            layoutParams.width = iDip2Px;
            layoutParams.height = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
    }
}
