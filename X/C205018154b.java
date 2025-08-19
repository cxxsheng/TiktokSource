package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.annotation.ILocalSettings;
import com.bytedance.news.common.settings.api.annotation.Settings;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.154b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205018154b {
    public final ConcurrentHashMap<Class<? extends ILocalSettings>, ILocalSettings> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class<? extends ILocalSettings>, Object> LIZIZ = new ConcurrentHashMap<>();

    public static ILocalSettings LIZ(Class cls, SettingsConfig settingsConfig) {
        Constructor constructor;
        Settings settings;
        Storage storageCreate;
        InterfaceC205021154e storageFactory = settingsConfig.getStorageFactory();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cls.getName());
            sb.append("$$Impl");
            constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb), true, cls.getClassLoader()).getConstructor(Storage.class);
            settings = (Settings) cls.getAnnotation(Settings.class);
        } catch (ClassNotFoundException e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalSettingsCache", "createInstance", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalAccessException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalSettingsCache", "createInstance", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InstantiationException e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalSettingsCache", "createInstance", "java/lang/InstantiationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchMethodException e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalSettingsCache", "createInstance", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InvocationTargetException e5) {
            e = e5;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.LocalSettingsCache", "createInstance", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.news.com.set1.in.LocalSettingsCache", "createInstance", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
        if (settings != null) {
            if (ExposedManager.sDebugTeller != null && ExposedManager.sDebugTeller.isDebug().booleanValue() && settingsConfig.ifRecordLocalSettingsDataInOneCache()) {
                storageCreate = C205019154c.LIZIZ(storageFactory).LIZ(settings.storageKey(), false);
            } else {
                storageCreate = storageFactory.create(settings.storageKey());
            }
            return (ILocalSettings) constructor.newInstance(storageCreate);
        }
        e = null;
        throw new IllegalStateException("获取settings实例失败，检查warning日志确认问题", e);
    }

    public final <T extends ILocalSettings> T LIZIZ(Class<T> cls, SettingsConfig settingsConfig, String str) {
        String str2;
        Object obj;
        T t2;
        T t3 = (T) this.LIZ.get(cls);
        if (t3 == null) {
            Settings settings = (Settings) cls.getAnnotation(Settings.class);
            if (settings == null) {
                str2 = "";
            } else {
                str2 = settings.settingsId();
            }
            if (str.equals(str2)) {
                synchronized (this.LIZIZ) {
                    if (!this.LIZIZ.containsKey(cls) || (obj = this.LIZIZ.get(cls)) == null) {
                        obj = new Object();
                        this.LIZIZ.put(cls, obj);
                    }
                }
                synchronized (obj) {
                    t2 = (T) this.LIZ.get(cls);
                    if (t2 == null && (t2 = (T) LIZ(cls, settingsConfig)) != null) {
                        this.LIZ.put(cls, t2);
                    }
                }
                return t2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Settings声明id与Manager不匹配：");
            sb.append(str2);
            sb.append(" - ");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (this.LIZIZ.containsKey(cls)) {
            this.LIZIZ.remove(cls);
        }
        return t3;
    }
}
