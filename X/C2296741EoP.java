package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieListener;

/* renamed from: X.1EoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296741EoP extends C872770Y5o {
    public LottieDrawable LJIJJLI;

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

    @Override // X.C872770Y5o
    public final void LJIILL(boolean z) {
        super.LJIILL(z);
        LJIIZILJ(z);
    }

    public final void LJIILLIIL(boolean z) {
        ImageView imageView = this.LIZ;
        if (imageView != null) {
            imageView.setImageDrawable(this.LJIJJLI);
        }
        LottieDrawable lottieDrawable = this.LJIJJLI;
        if (lottieDrawable != null) {
            lottieDrawable.endAnimation();
            if (z) {
                if (lottieDrawable.getFrame() != ((int) lottieDrawable.getMaxFrame())) {
                    lottieDrawable.setSpeed(1.0f);
                    lottieDrawable.start();
                    return;
                }
                return;
            }
            if (lottieDrawable.getFrame() == ((int) lottieDrawable.getMinFrame())) {
                return;
            }
            lottieDrawable.setSpeed(-1.0f);
            lottieDrawable.start();
        }
    }

    public final void LJIIZILJ(boolean z) {
        ImageView imageView = this.LIZ;
        if (imageView != null) {
            imageView.setImageDrawable(this.LJIJJLI);
        }
        LottieDrawable lottieDrawable = this.LJIJJLI;
        if (lottieDrawable != null) {
            if (lottieDrawable.isAnimating()) {
                if (z) {
                    if (lottieDrawable.getSpeed() == -1.0f) {
                        lottieDrawable.endAnimation();
                        lottieDrawable.setFrame((int) lottieDrawable.getMaxFrame());
                    }
                } else if (lottieDrawable.getSpeed() == 1.0f) {
                    lottieDrawable.endAnimation();
                    lottieDrawable.setFrame((int) lottieDrawable.getMinFrame());
                }
            } else if (z) {
                lottieDrawable.setFrame((int) lottieDrawable.getMaxFrame());
            } else {
                lottieDrawable.setFrame((int) lottieDrawable.getMinFrame());
            }
        }
        this.LIZ.setSelected(z);
    }

    public C2296741EoP(Context context, ImageView imageView, TextView textView, InterfaceC872790Y5q interfaceC872790Y5q, boolean z) {
        String str;
        super(context, imageView, textView, interfaceC872790Y5q, z);
        if (context != null) {
            if (C0Z8X.LIZ(context)) {
                str = "ui_quality_digg_dark.json";
            } else {
                str = "ui_quality_digg_light.json";
            }
            LottieCompositionFactory.fromAsset(context, str).addListener(new LottieListener() { // from class: X.1EoO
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
                        X.1EoP r0 = r3.LIZ
                        r0.LJIJJLI = r1
                        android.widget.ImageView r0 = r0.LIZ
                        if (r0 == 0) goto L15
                        r0.setImageDrawable(r1)
                    L15:
                        X.1EoP r2 = r3.LIZ
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LJIILL
                        if (r0 == 0) goto L26
                        int r1 = r0.getUserDigg()
                        r0 = 1
                        if (r1 != r0) goto L26
                    L22:
                        r2.LJIILL(r0)
                        return
                    L26:
                        r0 = 0
                        goto L22
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2296731EoO.onResult(java.lang.Object):void");
                }
            });
        }
    }
}
