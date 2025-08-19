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
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305430BrO {
    public static int LIZ;

    public static int LIZIZ(Context context) {
        int iMax;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = LIZ;
        if (i <= 0) {
            iMax = ScreenUtils.getScreenHeight(context) - LIZ(context);
        } else {
            iMax = Math.max(i, ScreenUtils.getScreenHeight(context) - LIZ(context));
        }
        LIZ = iMax;
        return iMax;
    }

    public static int LIZ(Context context) {
        Activity activity;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null) {
            return 0;
        }
        try {
            Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
            Rect rect = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
            if (rect.bottom != point.y) {
                return ScreenUtils.getNavigationBarHeight();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uti.scr49", "isnavbars", "java/lang/Exception", ProfileManager.VERSION);
        }
        return 0;
    }
}
