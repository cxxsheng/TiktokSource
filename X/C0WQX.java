package X;

import O.O;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WQX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WQX {
    public static int[] LIZ(Context context) {
        Object obj;
        Display defaultDisplay;
        Object obj2;
        if (context == null) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            context = luckyCatConfigManager.getAppContext();
        }
        Object obj3 = null;
        if (context == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.ut.LuckyCatScreenUtil", "gscrsi", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
        }
        Object systemService = context.getSystemService("window");
        if (!(systemService instanceof WindowManager)) {
            systemService = null;
        }
        WindowManager windowManager = (WindowManager) systemService;
        if (windowManager != null) {
            defaultDisplay = windowManager.getDefaultDisplay();
        } else {
            defaultDisplay = null;
        }
        if (defaultDisplay == null) {
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            obj2 = new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        } else {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            obj2 = new int[]{point.x, point.y};
        }
        Result.m1866constructorimpl(obj2);
        obj = obj2;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            C1160410gC4.LIZIZ("ScreenUtils", O.C("getScreenSize failed! reason: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (int[]) obj3;
    }

    public static int LIZIZ(Context context) {
        Object objCreateFailure;
        if (context == null) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            context = luckyCatConfigManager.getAppContext();
        }
        Object obj = null;
        if (context == null) {
            try {
                Intrinsics.throwNpe();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.ut.LuckyCatScreenUtil", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context!!.applicationContext");
        Resources resources = applicationContext.getResources();
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
        if (numValueOf.intValue() > 0) {
            objCreateFailure = Integer.valueOf(resources.getDimensionPixelSize(numValueOf.intValue()));
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1160410gC4.LIZIZ("ScreenUtils", O.C("getStatusBarHeight failed! reason: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
