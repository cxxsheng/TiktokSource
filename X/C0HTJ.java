package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.ILocalSettings;
import com.bytedance.push.settings.annotation.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HTJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTJ {
    public final ConcurrentHashMap<Class<? extends ILocalSettings>, ILocalSettings> LIZ = new ConcurrentHashMap<>();
    public final C0HCP LIZIZ;

    public C0HTJ(C0HCN c0hcn) {
        this.LIZIZ = c0hcn;
    }

    public final <T extends ILocalSettings> T LIZIZ(Context context, Class<T> cls) {
        T t2;
        T t3 = (T) this.LIZ.get(cls);
        if (t3 == null) {
            synchronized (this) {
                t2 = (T) this.LIZ.get(cls);
                if (t2 == null) {
                    t2 = (T) LIZ(context, cls);
                    this.LIZ.put(cls, t2);
                }
            }
            return t2;
        }
        return t3;
    }

    public final <T extends ILocalSettings> T LIZ(Context context, Class<T> cls) throws NoSuchMethodException, SecurityException {
        C0HCP c0hcp = this.LIZIZ;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cls.getName());
            sb.append("$$SettingImpl");
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb), true, cls.getClassLoader()).getConstructor(Context.class, C0HCH.class);
            Settings settings = (Settings) cls.getAnnotation(Settings.class);
            if (settings != null) {
                String strStorageKey = settings.storageKey();
                boolean zSupportMultiProcess = settings.supportMultiProcess();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createLocalSettingsInstance for ");
                sb2.append(strStorageKey);
                StringBuilderCache.release(sb2);
                return (T) constructor.newInstance(context, c0hcp.LIZ(context, strStorageKey, null, zSupportMultiProcess));
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.LocalSettingsCache", "createInstance", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.pus.set1.LocalSettingsCache", "createInstance", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pus.set1.LocalSettingsCache", "createInstance", "java/lang/InstantiationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        } catch (NoSuchMethodException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.pus.set1.LocalSettingsCache", "createInstance", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        } catch (InvocationTargetException e5) {
            CatcherTrace.reportThrowable(e5, "c.b.pus.set1.LocalSettingsCache", "createInstance", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        throw new IllegalStateException("get settings instance error，please check warning log");
    }
}
