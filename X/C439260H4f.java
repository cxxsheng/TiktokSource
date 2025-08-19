package X;

import android.app.AppOpsManager;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439260H4f {
    public static boolean LIZ(Context context) {
        Object objCreateFailure;
        Object systemService;
        String string;
        int i;
        if (context == null) {
            return false;
        }
        new Object() { // from class: X.0H4g
        }.getClass();
        try {
            systemService = context.getSystemService("appops");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.romutils.miu4", "chsho8pe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (systemService != null) {
            AppOpsManager appOpsManager = (AppOpsManager) systemService;
            String packageName = context.getApplicationContext().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.applicationContext.packageName");
            int i2 = context.getApplicationInfo().uid;
            Class<?> cls = appOpsManager.getClass();
            Class<?> cls2 = Integer.TYPE;
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class), appOpsManager, new Object[]{10017, Integer.valueOf(i2), packageName});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
                string = null;
            } else {
                string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString();
            }
            if (Intrinsics.areEqual(string, "0")) {
                i = 1;
            } else if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                i = 0;
            } else {
                i = -1;
            }
            objCreateFailure = Integer.valueOf(i);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = -2;
            }
            if (((Number) objCreateFailure).intValue() != 1) {
                return false;
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.AppOpsManager");
    }

    public static void LIZIZ(Context context, final String installToast, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(installToast, "installToast");
        if (installToast.length() == 0) {
            installToast = "小组件已添加至桌面";
        }
        if (Intrinsics.areEqual(installToast, "empty")) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "XiaomiPermissionWidgetStrategy$Companion_showResultToast");
        transmitHandler.post(new Runnable() { // from class: X.0f3o
            @Override // java.lang.Runnable
            public final void run() {
                boolean z2 = z;
                String toast = installToast;
                Intrinsics.checkNotNullParameter(toast, "$toast");
                if (!z2) {
                    toast = "添加失败，去设置开快捷方式权限";
                }
                InterfaceC1116930f3w interfaceC1116930f3w = C1110460etV.LIZIZ;
                if (interfaceC1116930f3w != null) {
                    interfaceC1116930f3w.showToast(toast);
                }
                C0HZA.LJI("XiaomiPermissionWidgetStrategy", Intrinsics.stringPlus("showResultToast: ", toast));
            }
        });
    }
}
