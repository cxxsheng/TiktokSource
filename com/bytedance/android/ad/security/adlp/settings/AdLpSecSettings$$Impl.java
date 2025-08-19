package com.bytedance.android.ad.security.adlp.settings;

import X.C822920W9v;
import X.C822940W9x;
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
public class AdLpSecSettings$$Impl implements AdLpSecSettings {
    public static final Gson GSON = new Gson();
    public static final int VERSION = -270092119;
    public Storage mStorage;
    public final ConcurrentHashMap<String, Object> mStickySettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mTransientSettings = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Object> mCachedSettings = new ConcurrentHashMap<>();
    public final InstanceCreator mInstanceCreator = new InstanceCreator() { // from class: X.0W9w
        @Override // com.bytedance.news.common.settings.internal.InstanceCreator
        public final <T> T create(Class<T> cls) {
            if (cls == C822920W9v.class) {
                return (T) new ITypeConverter<C822940W9x>() { // from class: X.0W9v
                    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
                    public final C822940W9x to(String str) {
                        return new C822940W9x(str);
                    }

                    @Override // com.bytedance.news.common.settings.api.annotation.ITypeConverter
                    public final String from(C822940W9x c822940W9x) {
                        String string;
                        C822940W9x c822940W9x2 = c822940W9x;
                        if (c822940W9x2 != null && (string = c822940W9x2.toString()) != null) {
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

    @Override // com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings
    public C822940W9x getAdLpResUploadSettings() {
        if (this.mCachedSettings.containsKey("adlp_sec_settings")) {
            return (C822940W9x) this.mCachedSettings.get("adlp_sec_settings");
        }
        Storage storage = this.mStorage;
        if (storage != null && storage.contains("adlp_sec_settings")) {
            String string = this.mStorage.getString("adlp_sec_settings");
            InstanceCache.obtain(C822920W9v.class, this.mInstanceCreator).getClass();
            C822940W9x c822940W9x = new C822940W9x(string);
            this.mCachedSettings.put("adlp_sec_settings", c822940W9x);
            return c822940W9x;
        }
        return null;
    }

    public AdLpSecSettings$$Impl(Storage storage) {
        this.mStorage = storage;
    }

    @Override // com.bytedance.news.common.settings.api.annotation.ISettings
    public void updateSettings(SettingsData settingsData) {
        MetaInfo metaInfo = MetaInfo.getInstance(GlobalConfig.getContext());
        if (settingsData == null) {
            if (-270092119 != metaInfo.getSettingsVersion("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
                try {
                    if (this.mExposedManager.isUseOneSpForAppSettings()) {
                        if (settingsData != null) {
                            metaInfo.setSettingsVersion("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings", VERSION);
                        } else {
                            return;
                        }
                    } else {
                        metaInfo.setSettingsVersion("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings", VERSION);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.set1.AdLpSecSettings$$Impl", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (settingsData != null) {
                        metaInfo.setSettingsVersion("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings", VERSION);
                    }
                    IEnsure iEnsure = this.iEnsure;
                    if (iEnsure != null) {
                        iEnsure.ensureNotReachHere(th, "isUseOneSpForAppSettings error");
                    }
                }
            } else if (metaInfo.needUpdate("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings", "bytedanceadsdk")) {
                settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
            } else {
                try {
                    if (this.mExposedManager.isUseOneSpForAppSettings() && !metaInfo.isOneSpMigrateDone("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings")) {
                        settingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData("bytedanceadsdk");
                        metaInfo.setOneSpMigrateDone("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings");
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ad.sec.adlp.set1.AdLpSecSettings$$Impl", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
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
            if (appSettings != null && appSettings.has("adlp_sec_settings")) {
                this.mStorage.putString("adlp_sec_settings", appSettings.optString("adlp_sec_settings"));
                this.mCachedSettings.remove("adlp_sec_settings");
            }
            this.mStorage.apply();
            metaInfo.setStorageKeyUpdateToken("adlp_sec_settings_com.bytedance.android.ad.security.adlp.settings.AdLpSecSettings", settingsData.getToken());
        }
    }
}
