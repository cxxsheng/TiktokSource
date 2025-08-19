package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.ISettings;
import com.bytedance.push.settings.annotation.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HTI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTI {
    public final ConcurrentHashMap<Class<? extends ISettings>, ISettings> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class<? extends ISettings>, Object> LIZIZ = new ConcurrentHashMap<>();

    public static <T extends ISettings> T LIZ(Context context, Class<T> cls) {
        C0HCN c0hcn = C0HTK.LIZ;
        try {
            Settings settings = (Settings) cls.getAnnotation(Settings.class);
            e = null;
            if (settings != null) {
                return (T) LIZIZ(context, cls, c0hcn.LIZ(context, settings.storageKey(), null, settings.supportMultiProcess()));
            }
        } catch (ClassNotFoundException e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.SettingsCache", "createInstance", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalAccessException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.SettingsCache", "createInstance", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InstantiationException e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.SettingsCache", "createInstance", "java/lang/InstantiationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchMethodException e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.SettingsCache", "createInstance", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InvocationTargetException e5) {
            e = e5;
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.SettingsCache", "createInstance", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (e != null) {
            throw new IllegalStateException("get settings instance error，please check warning log", e);
        }
        throw new IllegalStateException("get settings instance error，please check warning log");
    }

    public final <T extends ISettings> T LIZJ(Context context, Class<T> cls) {
        Object obj;
        T t2;
        T t3 = (T) this.LIZ.get(cls);
        if (t3 == null) {
            synchronized (this.LIZIZ) {
                if (!this.LIZIZ.containsKey(cls) || (obj = this.LIZIZ.get(cls)) == null) {
                    obj = new Object();
                    this.LIZIZ.put(cls, obj);
                }
            }
            synchronized (obj) {
                t2 = (T) this.LIZ.get(cls);
                if (t2 == null) {
                    t2 = (T) LIZ(context, cls);
                    this.LIZ.put(cls, t2);
                }
            }
            return t2;
        }
        if (this.LIZIZ.containsKey(cls)) {
            this.LIZIZ.remove(cls);
        }
        return t3;
    }

    public static <T extends ISettings> ISettings LIZIZ(Context context, Class<T> cls, C0HCH c0hch) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append("$$SettingImpl");
        ISettings iSettings = (ISettings) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb), true, cls.getClassLoader()).getConstructor(C0HCH.class).newInstance(c0hch);
        iSettings.updateSettings(context, null);
        return iSettings;
    }
}
