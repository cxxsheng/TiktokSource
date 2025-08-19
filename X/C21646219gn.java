package X;

import android.view.Window;
import com.GlobalProxyLancet;

/* renamed from: X.19gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21646219gn extends C21646319go {
    @Override // X.C21646019gl
    public final boolean LIZJ() {
        if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ)) & 8192) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.C21646019gl
    public final void LJ(boolean z) {
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.LIZ, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.LIZ, Integer.MIN_VALUE);
            LJII(8192);
            return;
        }
        LJIIIIZZ(8192);
    }

    public C21646219gn(Window window, C21646519gq c21646519gq) {
        super(window, c21646519gq);
    }
}
