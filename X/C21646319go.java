package X;

import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;

/* renamed from: X.19go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21646319go extends C21646019gl {
    public final Window LIZ;
    public final C21646519gq LIZIZ;

    @Override // X.C21646019gl
    public final int LIZ() {
        return 0;
    }

    public final void LJII(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i | GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
    }

    public final void LJIIIIZZ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, (~i) & GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView));
    }

    @Override // X.C21646019gl
    public final void LJFF(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    LJIIIIZZ(2048);
                    LJII(4096);
                    return;
                }
                return;
            }
            LJIIIIZZ(4096);
            LJII(2048);
            return;
        }
        LJIIIIZZ(IMPicInlineSdkPayload.DEFAULT);
    }

    @Override // X.C21646019gl
    public final void LIZIZ(int i) {
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 8) {
                            this.LIZIZ.LIZ.LIZ();
                        }
                    } else {
                        LJII(2);
                    }
                } else {
                    LJII(4);
                }
            }
            i2 <<= 1;
        } while (i2 <= 256);
    }

    @Override // X.C21646019gl
    public final void LJI(int i) {
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 8) {
                            this.LIZIZ.LIZ.LIZIZ();
                        }
                    } else {
                        LJIIIIZZ(2);
                    }
                } else {
                    LJIIIIZZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.LIZ, 1024);
                }
            }
            i2 <<= 1;
        } while (i2 <= 256);
    }

    public C21646319go(Window window, C21646519gq c21646519gq) {
        this.LIZ = window;
        this.LIZIZ = c21646519gq;
    }
}
