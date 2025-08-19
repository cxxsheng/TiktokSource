package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.lang.reflect.Method;

/* renamed from: X.0ivl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265620ivl {
    public static void LIZ(File file) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Method declaredMethod;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]), null, new Object[0]);
            declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("dumpGfxInfo", FileDescriptor.class, String[].class);
            declaredMethod.setAccessible(true);
            fileOutputStream = new FileOutputStream(new File(file, "gfxinfo.txt"));
        } catch (Throwable th) {
            th = th;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{fileOutputStream.getFD(), new String[0]});
            C1265480ivX.LIZ(fileOutputStream);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.GfxInfo", "dum", "java/lang/Throwable", ProfileManager.VERSION);
            C1265480ivX.LIZ(fileOutputStream2);
        }
    }
}
