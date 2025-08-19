package X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O52, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O52 {
    public static int LIZ;

    public static int LIZ(Window window) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
        int iAbs = Math.abs(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom() - rect.bottom);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        Context applicationContext = eCAppInfoService.getApplicationContext();
        if (applicationContext == null) {
            dimensionPixelSize = 0;
        } else {
            Resources resources = applicationContext.getResources();
            dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
        }
        Context applicationContext2 = eCAppInfoService.getApplicationContext();
        if (applicationContext2 == null) {
            dimensionPixelSize2 = 0;
        } else {
            Resources resources2 = applicationContext2.getResources();
            dimensionPixelSize2 = resources2.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "navigation_bar_height", "dimen", "android"));
        }
        if (iAbs <= dimensionPixelSize + dimensionPixelSize2) {
            LIZ = iAbs;
            return 0;
        }
        return iAbs - LIZ;
    }

    public static void LIZIZ(final Window window, final C0O54 listener) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if ((window.getAttributes().flags & 512) != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
        }
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
        final int[] iArr = {LIZ(window)};
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0O53
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws Resources.NotFoundException {
                int iLIZ = C0O52.LIZ(window);
                if (iArr[0] != iLIZ) {
                    listener.LIZ(iLIZ);
                    iArr[0] = iLIZ;
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getViewTreeObserver(), onGlobalLayoutListener);
        viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setTag(-8, onGlobalLayoutListener);
    }
}
