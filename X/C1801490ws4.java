package X;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.minigame.merge.miniapp.component.game.GameButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ws4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801490ws4 extends GameButton {
    public final RoundedImageView LIZJ;

    @Override // com.minigame.merge.miniapp.component.game.GameButton
    public final int LIZIZ() {
        return 1;
    }

    public C1801490ws4(RoundedImageView roundedImageView, C1801440wrz c1801440wrz) {
        super(roundedImageView, c1801440wrz);
        this.LIZJ = roundedImageView;
    }

    @Override // com.minigame.merge.miniapp.component.game.GameButton
    public final void LIZJ(final C1801440wrz c1801440wrz, final C1801570wsC c1801570wsC) {
        final byte bLIZIZ;
        if (c1801440wrz == null || (bLIZIZ = this.LIZIZ.LIZIZ(c1801440wrz)) == 0) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0ws6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1801490ws4 c1801490ws4 = this.d;
                final byte b = bLIZIZ;
                final C1801440wrz c1801440wrz2 = c1801440wrz;
                final C1801570wsC c1801570wsC2 = c1801570wsC;
                if ((b & 1) != 0) {
                    C1801430wry.LIZ(c1801490ws4.LIZJ, c1801440wrz2.a, c1801440wrz2.d, c1801440wrz2.e, new InterfaceC1801480ws3() { // from class: X.0wsA
                        @Override // X.InterfaceC1801480ws3
                        public final void LIZ(Drawable drawable) {
                            c1801490ws4.LJ(b, c1801440wrz2, c1801570wsC2, drawable);
                        }
                    });
                } else {
                    c1801490ws4.LJ(b, c1801440wrz2, c1801570wsC2, null);
                }
            }
        }, true);
    }

    public final void LIZLLL(byte b, C1801440wrz c1801440wrz, Drawable drawable) {
        if (drawable != null) {
            this.LIZJ.setImageDrawable(drawable);
        }
        if ((b & 4) != 0) {
            RoundedImageView roundedImageView = this.LIZJ;
            roundedImageView.setBorderWidth(c1801440wrz.j);
            roundedImageView.setBorderColor(C1801430wry.LIZLLL(c1801440wrz.g, 0));
            roundedImageView.setCornerRadius(c1801440wrz.k);
        }
        if ((b & 2) != 0) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.LIZ.getLayoutParams();
            layoutParams.width = c1801440wrz.d;
            layoutParams.height = c1801440wrz.e;
            int i = c1801440wrz.b;
            int i2 = c1801440wrz.c;
            layoutParams.leftMargin = i;
            layoutParams.topMargin = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, layoutParams);
        }
        this.LIZIZ = c1801440wrz;
    }

    public final void LJ(final byte b, final C1801440wrz c1801440wrz, C1801570wsC c1801570wsC, final Drawable drawable) {
        if (c1801570wsC != null && this.LIZ.getVisibility() == 0) {
            this.LIZ.startAnimation(c1801570wsC.LIZ);
            C0J9U.LIZJ(new Runnable() { // from class: X.0ws9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.d.LIZLLL(b, c1801440wrz, drawable);
                }
            }, 220L);
        } else {
            LIZLLL(b, c1801440wrz, drawable);
        }
    }
}
