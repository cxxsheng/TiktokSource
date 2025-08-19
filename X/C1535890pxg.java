package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535890pxg {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Context context) {
        String string;
        if (context != null) {
            if ((context instanceof Activity) && Build.VERSION.SDK_INT >= 28) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "activityContext.window.decorView");
                try {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getClass().getMethod("getRootWindowInsets", new Class[0]), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Object[0]);
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredMethod("getDisplayCutout", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2.getClass().getMethod("getBoundingRects", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, new Object[0]);
                    Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke3, "null cannot be cast to non-null type kotlin.collections.List<android.graphics.Rect>");
                    if (((List) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke3).size() > 0) {
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.dig4", "isalscrfoanp", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (!C1482800oa3.LIZIZ().LIZIZ.LJ) {
                try {
                    Resources resources = context.getResources();
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_mainBuiltInDisplayCutout", "string", "android");
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0 && (string = resources.getString(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) != null) {
                        if (!TextUtils.isEmpty(string)) {
                            return true;
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ann.uti.dig4", "iscutou", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
