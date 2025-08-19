package X;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.component.game.GameButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ws5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801500ws5 extends GameButton {
    public final TextView LIZJ;

    @Override // com.minigame.merge.miniapp.component.game.GameButton
    public final int LIZIZ() {
        return 0;
    }

    public C1801500ws5(TextView textView, C1801440wrz c1801440wrz) {
        super(textView, c1801440wrz);
        this.LIZJ = textView;
    }

    @Override // com.minigame.merge.miniapp.component.game.GameButton
    public final void LIZJ(final C1801440wrz c1801440wrz, final C1801570wsC c1801570wsC) {
        final byte bLIZIZ;
        if (c1801440wrz == null || (bLIZIZ = this.LIZIZ.LIZIZ(c1801440wrz)) == 0) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0ws8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1801500ws5 c1801500ws5 = this.d;
                final byte b = bLIZIZ;
                final C1801440wrz c1801440wrz2 = c1801440wrz;
                C1801570wsC c1801570wsC2 = c1801570wsC;
                if (c1801570wsC2 != null && c1801500ws5.LIZ.getVisibility() == 0) {
                    c1801500ws5.LIZ.startAnimation(c1801570wsC2.LIZ);
                    C0J9U.LIZJ(new Runnable() { // from class: X.0wsB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1801500ws5.LIZLLL(b, c1801440wrz2);
                        }
                    }, 220L);
                } else {
                    c1801500ws5.LIZLLL(b, c1801440wrz2);
                }
            }
        }, true);
    }

    public final void LIZLLL(byte b, C1801440wrz c1801440wrz) {
        if ((b & 4) != 0) {
            C1801430wry.LIZIZ(this.LIZJ, c1801440wrz);
        }
        if ((b & 1) != 0) {
            this.LIZJ.setText(c1801440wrz.a);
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
}
