package X;

import android.view.Window;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1490405lj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i) {
        final String string = C20059413Tx.LIZ.getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C20059413Tx.LJ.post(new Runnable() { // from class: X.02jG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(C20059413Tx.LIZ, string, 0));
            }
        });
    }

    public static void LIZ(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(C20059413Tx.LIZ.getColor(R.color.__res_0x7f060168));
    }
}
