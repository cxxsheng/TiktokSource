package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;

/* renamed from: X.0O4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617810O4y {
    public static int LIZ;

    public static int LIZ(Window window) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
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
}
