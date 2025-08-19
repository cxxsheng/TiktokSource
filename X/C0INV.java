package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0INV, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0INV implements InterfaceC457330Hpo {
    public final /* synthetic */ C0INU LIZ;

    public C0INV(C0INU c0inu) {
        this.LIZ = c0inu;
    }

    public final void LIZ(Error error, String str) {
        if (error != null) {
            String str2 = error.description;
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get token return error code: ");
                sb.append(error.code);
                sb.append(", internal:");
                sb.append(error.internalCode);
                sb.append(", description:");
                sb.append(error.description);
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb));
            }
            if (!str2.contains("Canceled")) {
                C0INU c0inu = this.LIZ;
                c0inu.LJI.sendMessage(c0inu.LJI.obtainMessage(1, error));
                return;
            }
            return;
        }
        C0INU c0inu2 = this.LIZ;
        if (c0inu2.LIZIZ == null) {
            return;
        }
        try {
            if (c0inu2.LIZ == null) {
                c0inu2.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.LIZ.getDeclaredMethod("processTokenComplete", String.class), this.LIZ.LIZIZ, new Object[]{str});
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int28", "ocom22", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("class not found:");
                sb2.append(e.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb2));
            }
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int28", "ocom22", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("method invoke failied:");
                sb3.append(e2.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb3));
            }
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int28", "ocom22", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("method not found:");
                sb4.append(e3.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb4));
            }
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int28", "ocom22", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("method invoke failied:");
                sb5.append(e4.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb5));
            }
        }
    }
}
