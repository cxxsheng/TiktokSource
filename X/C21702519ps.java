package X;

import android.os.Build;
import android.webkit.WebViewFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.glue.TTWebProviderWrapper;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.util.flipped.ModifiedFlipped;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.19ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702519ps {
    public static final String LIZ = C21702519ps.class.getSimpleName();

    public static Object LIZ() throws NoSuchMethodException, SecurityException {
        Field declaredField;
        if (TTWebContext.LJJIJLIJ) {
            try {
                declaredField = WebViewFactory.class.getDeclaredField("sProviderLock");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.in.ProviderInstanceManager", "getProviderAccessLock", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            declaredField = null;
        }
        if (Build.VERSION.SDK_INT >= 30 && TTWebContext.getInstance().LIZ.getApplicationInfo().targetSdkVersion >= 30 && declaredField == null) {
            declaredField = ModifiedFlipped.LIZ();
        } else if (declaredField == null) {
            declaredField = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("forName", String.class), null, new Object[]{"android.webkit.WebViewFactory"}), new Object[]{"sProviderLock"});
        }
        if (declaredField != null) {
            declaredField.setAccessible(true);
            return declaredField.get(null);
        }
        throw new NullPointerException("getProviderLock reflection fails");
    }

    public static void LIZIZ(TTWebProviderWrapper tTWebProviderWrapper) {
        try {
            synchronized (LIZ()) {
                Field declaredField = WebViewFactory.class.getDeclaredField("sProviderInstance");
                declaredField.setAccessible(true);
                declaredField.set(null, tTWebProviderWrapper);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.ProviderInstanceManager", "setNewInstance", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("safeSetProvider error: ");
            sb.append(e.toString());
            C21704119q8.LIZIZ(LIZ, StringBuilderCache.release(sb));
        }
    }

    public static boolean LIZJ(TTWebProviderWrapper tTWebProviderWrapper) {
        try {
            synchronized (LIZ()) {
                Field declaredField = WebViewFactory.class.getDeclaredField("sProviderInstance");
                declaredField.setAccessible(true);
                if (declaredField.get(null) != null) {
                    return false;
                }
                declaredField.set(null, tTWebProviderWrapper);
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.ProviderInstanceManager", "setNewInstanceIfEquals", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("safeSetProvider error: ");
            sb.append(e.toString());
            C21704119q8.LIZIZ(LIZ, StringBuilderCache.release(sb));
            return false;
        }
    }
}
