package X;

import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rtr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714640Rtr {
    public static final void LIZ(Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | OpenOptimizeTakePhotoMaxH.OPTION_H);
        window.setStatusBarColor(0);
    }
}
