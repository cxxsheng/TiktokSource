package com.bytedance.android.ad.security.adlp.settings;

import X.C0W9T;
import X.C0W9U;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.Storage;
import com.bytedance.news.common.settings.api.annotation.ITypeConverter;
import com.bytedance.news.common.settings.api.exposed.ExposedManager;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.InstanceCache;
import com.bytedance.news.common.settings.internal.InstanceCreator;
import com.bytedance.news.common.settings.internal.LocalCache;
import com.bytedance.news.common.settings.internal.MetaInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IEnsure;
import com.google.gson.Gson;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class AdLpSecWebSettings$$Impl implements AdLpSecWebSettings {
    public static final Gson GSON = new Gson();
    public static final int VERSION = -935728588;
    public Storage mStorage;
    public final ConcurrentHashMap<String, Object> mStickySettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mTransientSettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mCachedSettings = new ConcurrentHashMap<>();
    public final InstanceCreator mInstanceCreator = new InstanceCreator() { // from class: X.0W9W
        @Override // com.bytedance.news.common.settings.internal.InstanceCreator
        public final <T> T create(Class<T> cls) {
            if (cls == C0W9U.class) {
                return (T) new ITypeConverter<C0W9T>() { // from class: X.0W9U
                    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
                    public final C0W9T to(String str) {
                        return new C0W9T(str);
                    }

                    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
                    public final String from(C0W9T c0w9t) {
                        String string;
                        C0W9T c0w9t2 = c0w9t;
                        if (c0w9t2 != null && (string = c0w9t2.toString()) != null) {
                            return string;
                        }
                        return "";
                    }
                };
            }
            return null;
        }
    };
    public ExposedManager mExposedManager = ExposedManager.getInstance(GlobalConfig.getContext());
    public IEnsure iEnsure = (IEnsure) ServiceManager.getService(IEnsure.class);

    @Override // com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings
    public C0W9T getAdLpSecWebSettings() {
        if (this.mCachedSettings.containsKey("adlp_sec_web_settings")) {
            return (C0W9T) this.mCachedSettings.get("adlp_sec_web_settings");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("adlp_sec_web_settings")) {
            String string = this.mStorage.getString("adlp_sec_web_settings");
            InstanceCache.obtain(C0W9U.class, this.mInstanceCreator).getClass();
            C0W9T c0w9t = new C0W9T(string);
            this.mCachedSettings.put("adlp_sec_web_settings", c0w9t);
            return c0w9t;
        }
        return null;
    }

    public AdLpSecWebSettings$$Impl(Storage storage) {
        this.mStorage = storage;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ISettings
    public void updateSettings(SettingsData settingsData) {
        MetaInfo metaInfo = MetaInfo.getInstance(GlobalConfig.getContext());
        if (settingsData == null) {
            if (-935728588 != metaInfo.getSettingsVersion("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
                try {
                    if (this.mExposedManager.isUseOneSpForAppSettings()) {
                        if (settingsData != null) {
                            metaInfo.setSettingsVersion("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings", VERSION);
                        } else {
                            return;
                        }
                    } else {
                        metaInfo.setSettingsVersion("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings", VERSION);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.set1.AdLpSecWebSettings$$Impl", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (settingsData != null) {
                        metaInfo.setSettingsVersion("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings", VERSION);
                    }
                    IEnsure iEnsure = this.iEnsure;
                    if (iEnsure != null) {
                        iEnsure.ensureNotReachHere(th, "isUseOneSpForAppSettings error");
                    }
                }
            } else if (metaInfo.needUpdate("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings", "bytedanceadsdk")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
            } else {
                try {
                    if (this.mExposedManager.isUseOneSpForAppSettings() && !metaInfo.isOneSpMigrateDone("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings")) {
                        settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
                        metaInfo.setOneSpMigrateDone("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings");
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ad.sec.adlp.set1.AdLpSecWebSettings$$Impl", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    IEnsure iEnsure2 = this.iEnsure;
                    if (iEnsure2 != null) {
                        iEnsure2.ensureNotReachHere(th2, "isUseOneSpForAppSettings error");
                    }
                }
            }
            if (settingsData == null) {
                return;
            }
        }
        if (this.mStorage != null) {
            JSONObject appSettings = settingsData.getAppSettings();
            if (appSettings != null && appSettings.has("adlp_sec_web_settings")) {
                this.mStorage.putString("adlp_sec_web_settings", appSettings.optString("adlp_sec_web_settings"));
                this.mCachedSettings.remove("adlp_sec_web_settings");
            }
            this.mStorage.apply();
            metaInfo.setStorageKeyUpdateToken("adlp_sec_web_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecWebSettings", settingsData.getToken());
        }
    }
}
