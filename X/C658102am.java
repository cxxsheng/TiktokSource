package X;

import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: X.02am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C658102am {
    public static void LIZ() throws NoSuchFieldException, SecurityException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("getInstance", new Class[0]), null, new Object[0]);
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredField("mRoots");
            declaredField.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl").getDeclaredField("mView");
            declaredField2.setAccessible(true);
            Field declaredField3 = View.class.getDeclaredField("mRenderNode");
            declaredField3.setAccessible(true);
            if (Build.VERSION.SDK_INT > 28) {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.RenderNode");
            } else {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.RenderNode");
            }
            Method methodLJIIIIZZ = MainThreadMonitor.LJIIIIZZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Class[0]);
            for (int i = 0; i < arrayList.size(); i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJIIIIZZ, declaredField3.get(declaredField2.get(arrayList.get(i))), new Object[0]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.GFXInfo", "getDisplayList", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
