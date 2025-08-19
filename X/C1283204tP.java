package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04tP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1283204tP {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZIZ(((ContextWrapper) context).getBaseContext());
    }

    @JvmStatic
    public static final void LIZ(final Dialog dialog) {
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
                C071L c071l = C071K.LIZJ;
                c071l.LIZ();
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
                window.setType(1000);
            }
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.04pG
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Window window2;
                    Dialog dialog2 = dialog;
                    if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8);
                        C071L c071l2 = C071K.LIZJ;
                        c071l2.LIZ();
                        c071l2.LIZ();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), 5894);
                    }
                }
            });
        }
    }
}
