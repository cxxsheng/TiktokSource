package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.alog.middleware.ALogService;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.MediaEngineFactory;
import com.xiaomi.push.BuildConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0OhY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630570OhY {
    public static final Object[] LJFF = new Object[0];
    public static volatile C630570OhY LJI;
    public final List<C630580OhZ> LIZ;
    public final Class<?> LIZIZ;
    public final Method LIZJ;
    public final Method LIZLLL;
    public final Method LJ;

    public static C630570OhY LIZIZ() {
        if (LJI == null) {
            synchronized (C630570OhY.class) {
                if (LJI == null) {
                    LJI = new C630570OhY();
                }
            }
        }
        return LJI;
    }

    public C630570OhY() throws NoSuchMethodException, SecurityException {
        MediaEngineFactory.getVersion();
        this.LIZ = new ArrayList();
        boolean z = false;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.message.MessageCenter");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.AssetResourceFinder");
            Class<?> cls = Long.TYPE;
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("createNativeResourceFinder", cls);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod(BuildConfig.BUILD_TYPE, cls);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectSDKUtils");
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.message.MessageCenter$Listener");
            this.LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName5 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectABConfig");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName6 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.EffectApplicationInfo");
            this.LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("addListener", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4);
            this.LIZLLL = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("removeListener", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getMethod("flushAlgorithmModelFiles", Context.class, String.class);
            this.LJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName5.getMethod("requestABInfoWithLicense", String.class);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName6.getMethod("setAppContext", Context.class);
            z = true;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liveffect.uti.VideoEffectUtilsWrapper", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            C1614180rzx.LIZ(6, "VideoEffectUtilsWrapper", Log.getStackTraceString(e));
        }
        C1614180rzx.LIZ(4, "VideoEffectUtilsWrapper", "Init EffectSDK class " + z);
        if (!z) {
            this.LIZLLL = null;
            this.LIZJ = null;
            this.LIZIZ = null;
        }
    }

    public final C630580OhZ LIZJ(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        C630580OhZ c630580OhZLIZ = LIZ(effectMsgListener);
        if (c630580OhZLIZ != null) {
            synchronized (this.LIZ) {
                ((ArrayList) this.LIZ).remove(c630580OhZLIZ);
            }
            return c630580OhZLIZ;
        }
        return c630580OhZLIZ;
    }

    public static String LJ(String str) {
        try {
            if (LIZIZ().LJ != null) {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZIZ().LJ, null, new Object[]{str});
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liveffect.uti.VideoEffectUtilsWrapper", "requestABInfoWithLicense", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            if (TextUtils.isEmpty(stackTraceString)) {
                ALogService.LIZJ("VideoEffectUtilsWrapper", th);
            } else {
                ALogService.LIZIZ("VideoEffectUtilsWrapper", stackTraceString, th);
                return null;
            }
        }
        return null;
    }

    public final C630580OhZ LIZ(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        synchronized (this.LIZ) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                C630580OhZ c630580OhZ = (C630580OhZ) it.next();
                if (effectMsgListener == c630580OhZ.a) {
                    return c630580OhZ;
                }
            }
            return null;
        }
    }

    public static void LIZLLL(IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        C630580OhZ c630580OhZLIZJ;
        C630570OhY c630570OhYLIZIZ = LIZIZ();
        synchronized (c630570OhYLIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Remove listener: ");
            sb.append(effectMsgListener);
            C1614180rzx.LIZ(4, "VideoEffectUtilsWrapper", StringBuilderCache.release(sb));
            if (c630570OhYLIZIZ.LIZLLL != null && (c630580OhZLIZJ = c630570OhYLIZIZ.LIZJ(effectMsgListener)) != null) {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Remove listener ");
                    sb2.append(c630580OhZLIZJ.b.get());
                    C1614180rzx.LIZ(4, "VideoEffectUtilsWrapper", StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c630570OhYLIZIZ.LIZLLL, null, new Object[]{c630580OhZLIZJ.b.get()});
                    c630580OhZLIZJ.b = null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.liveffect.uti.VideoEffectUtilsWrapper", "remlis", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("RemoveListener failed ");
                    sb3.append(Log.getStackTraceString(th));
                    C1614180rzx.LIZ(4, "VideoEffectUtilsWrapper", StringBuilderCache.release(sb3));
                }
            }
        }
    }
}
