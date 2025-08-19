package X;

import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0CvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333250CvA {
    public PopupWindow LIZ;
    public View LIZIZ;
    public final RunnableC333220Cv7 LIZJ = new Runnable() { // from class: X.0Cv7
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            PopupWindow popupWindow = this.a.LIZ;
            if (popupWindow != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
            }
        }
    };
}
