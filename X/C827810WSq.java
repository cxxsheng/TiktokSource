package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827810WSq {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;

    public static int LIZ(Context context, Window window) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        int iAbs = Math.abs(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom() - rect.bottom);
        int dimensionPixelSize = LIZIZ;
        if (dimensionPixelSize <= 0) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
            dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
            LIZIZ = dimensionPixelSize;
        }
        int dimensionPixelSize2 = LIZJ;
        if (dimensionPixelSize2 <= 0) {
            Resources resources2 = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "context.resources");
            dimensionPixelSize2 = resources2.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "navigation_bar_height", "dimen", "android"));
            LIZJ = dimensionPixelSize2;
        }
        if (iAbs <= dimensionPixelSize + dimensionPixelSize2) {
            LIZ = iAbs;
            return 0;
        }
        return iAbs - LIZ;
    }
}
