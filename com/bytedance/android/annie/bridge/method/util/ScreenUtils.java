package com.bytedance.android.annie.bridge.method.util;

import X.C18N3;
import X.C18N5;
import X.C18N8;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.bridge.method.abs.GetAppInfoResultModel;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ScreenUtils {
    public static final ScreenUtils INSTANCE = new ScreenUtils();
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static void LIZIZ(Context context) {
        WindowManager windowManager;
        try {
            Object systemService = context.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return;
                }
                defaultDisplay.getRealSize(point);
                LIZ = point.y;
                LIZIZ = point.x;
                return;
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            LIZ = displayMetrics.heightPixels;
            LIZIZ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.uti.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static int LIZJ(Context context, double d) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((d / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int LIZ(Context context, Context applicationContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (context == null) {
            context = applicationContext;
        }
        int i = 0;
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        int i2 = LIZIZ;
        if (i2 <= 0) {
            LIZIZ(context);
            i2 = LIZIZ;
            if (i2 <= 0) {
                i2 = 0;
            }
        }
        int iLIZJ = LIZJ(context, i2);
        int i3 = LIZ;
        if (i3 <= 0) {
            LIZIZ(context);
            int i4 = LIZ;
            if (i4 > 0) {
                i = i4;
            }
            i3 = i;
        }
        int iLIZJ2 = LIZJ(context, i3);
        if (z) {
            return Math.min(iLIZJ, iLIZJ2);
        }
        return Math.max(iLIZJ, iLIZJ2);
    }

    public final GetAppInfoResultModel.GetAppInfoSafeArea getSafeArea(Activity activity, Context applicationContext) {
        boolean z;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (activity != null) {
            try {
                if (activity.getResources().getConfiguration().orientation == 2) {
                    z = true;
                } else {
                    z = false;
                }
                INSTANCE.getClass();
                int iLIZJ = LIZJ(applicationContext, applicationContext.getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(applicationContext.getResources(), "status_bar_height", "dimen", "android")));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Rect());
                int iLIZJ2 = LIZJ(activity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getHeight());
                int iLIZJ3 = LIZJ(applicationContext, r6.top);
                int iLIZJ4 = LIZJ(applicationContext, r6.bottom);
                if (iLIZJ2 == 0 && iLIZJ3 == 0) {
                    iLIZJ4 += iLIZJ;
                }
                int iMax = Math.max(LIZ(activity, applicationContext) - iLIZJ4, 0);
                if (z) {
                    GetAppInfoResultModel.GetAppInfoSafeArea getAppInfoSafeArea = new GetAppInfoResultModel.GetAppInfoSafeArea();
                    getAppInfoSafeArea.setMarginLeft(Integer.valueOf(iLIZJ));
                    getAppInfoSafeArea.setMarginRight(Integer.valueOf(iMax));
                    getAppInfoSafeArea.setMarginTop(0);
                    getAppInfoSafeArea.setMarginBottom(0);
                    return getAppInfoSafeArea;
                }
                GetAppInfoResultModel.GetAppInfoSafeArea getAppInfoSafeArea2 = new GetAppInfoResultModel.GetAppInfoSafeArea();
                getAppInfoSafeArea2.setMarginTop(Integer.valueOf(iLIZJ));
                getAppInfoSafeArea2.setMarginBottom(Integer.valueOf(iMax));
                getAppInfoSafeArea2.setMarginRight(0);
                getAppInfoSafeArea2.setMarginLeft(0);
                return getAppInfoSafeArea2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.uti.scr55", "getSafeArea", "java/lang/Exception", ProfileManager.VERSION);
                List<C18N8> list = C18N3.LIZ;
                C18N3.LIZ(new C18N5("getSafeArea", LogLevel.ERROR, e, null, 8), true);
                return null;
            }
        }
        return null;
    }
}
