package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305420BrN {
    public static int LIZ;

    @JvmStatic
    public static final int LIZ(Context context) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        int navigationBarHeight = 0;
        if (activity == null) {
            return 0;
        }
        try {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            if (2 == activity.getResources().getConfiguration().orientation) {
                if (point.x != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content).getWidth()) {
                    navigationBarHeight = ScreenUtils.getNavigationBarHeight();
                }
            } else {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                if (rect.bottom != point.y) {
                    navigationBarHeight = ScreenUtils.getNavigationBarHeight();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.api.uit1.nav11", "isnavbars", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZ = navigationBarHeight;
        return navigationBarHeight;
    }
}
