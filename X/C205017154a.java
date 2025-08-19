package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.SettingsConfigProvider;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.annotation.Settings;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.LocalCache;
import com.bytedance.news.common.settings.internal.MetaInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IEnsure;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.154a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205017154a {
    public final ConcurrentHashMap<Class<? extends ISettings>, ISettings> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Class<? extends ISettings>, Object> LIZIZ = new ConcurrentHashMap<>();

    public static <T extends ISettings> ISettings LIZIZ(Class<T> cls, Storage storage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append("$$Impl");
        ISettings iSettings = (ISettings) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb), true, cls.getClassLoader()).getConstructor(Storage.class).newInstance(storage);
        iSettings.updateSettings(null);
        return iSettings;
    }

    public final synchronized String LJ(JSONObject jSONObject, SettingsConfig settingsConfig) {
        String strOptString;
        strOptString = "";
        if (ExposedManager.sDebugTeller != null && ExposedManager.sDebugTeller.isDebug().booleanValue()) {
            String next = jSONObject.keys().next();
            this.LIZ.clear();
            Context context = GlobalConfig.getContext();
            MetaInfo.getInstance(context).setLatestUpdateToken(UUID.randomUUID().toString(), settingsConfig.getId());
            LocalCache localCache = LocalCache.getInstance(context);
            strOptString = localCache.getLocalSettingsData(settingsConfig.getId()).getAppSettings().optString(next, "");
            localCache.updateSingleSettingsData(jSONObject, settingsConfig.getId());
        }
        return strOptString;
    }

    public static <T extends ISettings> T LIZ(Class<T> cls, SettingsConfig settingsConfig) {
        Settings settings;
        boolean zIsUseOneSpForAppSettingsStatic;
        String strStorageKey;
        InterfaceC205021154e storageFactory = settingsConfig.getStorageFactory();
        try {
            settings = (Settings) cls.getAnnotation(Settings.class);
        } catch (ClassNotFoundException e) {
            e = e;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IEnsure iEnsure = (IEnsure) ServiceManager.getService(IEnsure.class);
            if (iEnsure != null) {
                iEnsure.ensureNotReachHere(e, "获取settings实例失败，ClassNotFoundException");
            }
        } catch (IllegalAccessException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IEnsure iEnsure2 = (IEnsure) ServiceManager.getService(IEnsure.class);
            if (iEnsure2 != null) {
                iEnsure2.ensureNotReachHere(e, "获取settings实例失败，IllegalAccessException");
            }
        } catch (InstantiationException e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/InstantiationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IEnsure iEnsure3 = (IEnsure) ServiceManager.getService(IEnsure.class);
            if (iEnsure3 != null) {
                iEnsure3.ensureNotReachHere(e, "获取settings实例失败，InstantiationException");
            }
        } catch (NoSuchMethodException e4) {
            e = e4;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IEnsure iEnsure4 = (IEnsure) ServiceManager.getService(IEnsure.class);
            if (iEnsure4 != null) {
                iEnsure4.ensureNotReachHere(e, "获取settings实例失败，NoSuchMethodException");
            }
        } catch (InvocationTargetException e5) {
            e = e5;
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IEnsure iEnsure5 = (IEnsure) ServiceManager.getService(IEnsure.class);
            if (iEnsure5 != null) {
                iEnsure5.ensureNotReachHere(e, "获取settings实例失败，InvocationTargetException");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/Throwable", ProfileManager.VERSION);
            throw th;
        }
        if (settings != null) {
            int maxAppSettingSpCount = settingsConfig.getMaxAppSettingSpCount();
            try {
                zIsUseOneSpForAppSettingsStatic = ExposedManager.isUseOneSpForAppSettingsStatic();
            } catch (RuntimeException e6) {
                CatcherTrace.reportThrowable(e6, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/RuntimeException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                zIsUseOneSpForAppSettingsStatic = false;
            }
            String str = "";
            if (settingsConfig.useOneSpForAppSettings()) {
                SettingsConfigProvider settingsConfigProvider = (SettingsConfigProvider) ServiceManager.getService(SettingsConfigProvider.class);
                if (settingsConfigProvider != null && settingsConfigProvider.getConfig().useOneSpForAppSettings()) {
                    strStorageKey = "all_app_settings_sp";
                    if (!zIsUseOneSpForAppSettingsStatic) {
                        try {
                            ExposedManager.setUseOneSpForAppSettingsStatic(true);
                        } catch (RuntimeException e7) {
                            CatcherTrace.reportThrowable(e7, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/RuntimeException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                        }
                    }
                } else if (maxAppSettingSpCount > 0) {
                    String strStorageKey2 = settings.storageKey();
                    if (strStorageKey2 != null) {
                        str = strStorageKey2;
                    }
                    strStorageKey = "app_settings_sp_" + (str.length() & maxAppSettingSpCount);
                } else {
                    strStorageKey = settings.storageKey();
                    if (zIsUseOneSpForAppSettingsStatic) {
                        try {
                            ExposedManager.setUseOneSpForAppSettingsStatic(false);
                        } catch (RuntimeException e8) {
                            CatcherTrace.reportThrowable(e8, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/RuntimeException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                        }
                    }
                }
            } else if (maxAppSettingSpCount > 0) {
                if (!zIsUseOneSpForAppSettingsStatic) {
                    try {
                        ExposedManager.setUseOneSpForAppSettingsStatic(true);
                    } catch (RuntimeException e9) {
                        CatcherTrace.reportThrowable(e9, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/RuntimeException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                    }
                }
                String strStorageKey3 = settings.storageKey();
                if (strStorageKey3 != null) {
                    str = strStorageKey3;
                }
                strStorageKey = "app_settings_sp_" + (str.length() & maxAppSettingSpCount);
            } else {
                strStorageKey = settings.storageKey();
                if (zIsUseOneSpForAppSettingsStatic) {
                    try {
                        ExposedManager.setUseOneSpForAppSettingsStatic(false);
                    } catch (RuntimeException e10) {
                        CatcherTrace.reportThrowable(e10, "c.b.news.com.set1.in.SettingsCache", "createInstance", "java/lang/RuntimeException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e10);
                    }
                }
            }
            if (settingsConfig.useReflect()) {
                return (T) LIZIZ(cls, storageFactory.LIZ(strStorageKey, true));
            }
            return (T) LIZIZ(cls, storageFactory.LIZ(strStorageKey, true));
        }
        e = null;
        if (e != null) {
            throw new IllegalStateException("获取settings实例失败，检查warning日志确认问题", e);
        }
        throw new IllegalStateException("获取settings实例失败，检查warning日志确认问题");
    }

    public final synchronized void LIZLLL(SettingsData settingsData, SettingsConfig settingsConfig, boolean z) {
        Iterator<ISettings> it = this.LIZ.values().iterator();
        while (it.hasNext()) {
            it.next().updateSettings(settingsData);
        }
        Context context = GlobalConfig.getContext();
        MetaInfo.getInstance(context).setLatestUpdateToken(settingsData.getToken(), settingsConfig.getId());
        LocalCache.getInstance(context).setLocalSettingsData(settingsData, settingsConfig, z);
    }

    public final <T extends ISettings> T LIZJ(Class<T> cls, SettingsConfig settingsConfig, String str) {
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
                    if (t2 == null) {
                        t2 = (T) LIZ(cls, settingsConfig);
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
