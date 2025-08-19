package X;

import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535880pxf {
    public static Integer LIZJ;
    public final Window LIZ;
    public FrameLayout LIZIZ;

    public C1535880pxf(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ = window;
    }

    public final void LIZ(StatusFontMode fontMode) {
        boolean z;
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        Window window = this.LIZ;
        if (fontMode == StatusFontMode.DARK) {
            z = true;
        } else {
            z = false;
        }
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(window, window.decorView)");
        insetsController.setAppearanceLightStatusBars(z);
    }
}
