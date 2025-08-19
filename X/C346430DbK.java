package X;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346430DbK {
    public static final C346430DbK LIZ = new C346430DbK();

    public static void LIZ(Window window) {
        if (window != null && Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    public static void LIZIZ(Window window, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(window, "window");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if (z) {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
        } else {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
    }
}
