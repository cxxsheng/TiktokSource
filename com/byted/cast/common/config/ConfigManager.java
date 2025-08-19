package com.byted.cast.common.config;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import java.util.Map;

/* loaded from: classes43.dex */
public final class ConfigManager {
    public static final String TAG = "ConfigManager";
    public static volatile ConfigManager sInstance;
    public final ConfigCache mConfigCache;
    public CastLogger mLogger;

    public void destroy() {
        this.mConfigCache.clearInitConfig();
    }

    public Config getInitConfig() {
        return this.mConfigCache.getInitConfig();
    }

    public Map<String, Object> getRemoteGrayConfig() {
        return this.mConfigCache.getRemoteGrayConfig();
    }

    public Map<String, Object> getLocalGrayConfig() {
        ConfigCache configCache = this.mConfigCache;
        if (configCache != null) {
            return configCache.getLocalGrayConfig();
        }
        return null;
    }

    public static ConfigManager getInstance() {
        if (sInstance == null) {
            synchronized (ConfigManager.class) {
                if (sInstance == null) {
                    sInstance = new ConfigManager(null);
                }
            }
        }
        return sInstance;
    }

    public void syncGrayConfig(Map<String, Object> map) {
        this.mConfigCache.cacheRemoteGrayConfig(map);
    }

    public static ConfigManager createInstance(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return getInstance();
        }
        return new ConfigManager(castContext);
    }

    public ConfigManager(ContextManager.CastContext castContext) {
        this.mLogger = ContextManager.getLogger(castContext);
        this.mConfigCache = new ConfigCache(castContext);
    }

    public Object getLocalGrayConfig(String str) {
        if (this.mConfigCache != null && !TextUtils.isEmpty(str)) {
            return this.mConfigCache.getLocalGrayConfig(str);
        }
        return null;
    }

    public Boolean getOptionByBoolean(int i) {
        Object option = getOption(i, new Object[0]);
        if (option instanceof Object[]) {
            Object[] objArr = (Object[]) option;
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public void init(Config config) {
        if (config == null) {
            return;
        }
        this.mConfigCache.cacheInitConfig(config);
        if (!this.mConfigCache.isLocalGrayConfigAvailable()) {
            this.mConfigCache.initLocalGrayConfig();
        }
    }

    public Object getOption(int i, Object... objArr) {
        return this.mConfigCache.getLocalConfig(i, objArr);
    }

    public void setOption(int i, Object... objArr) {
        this.mConfigCache.setLocalConfig(i, objArr);
    }

    public boolean getLocalGrayConfigByBoolean(String str, boolean z) {
        Object localGrayConfig = getLocalGrayConfig(str);
        if (localGrayConfig instanceof String) {
            return Boolean.parseBoolean((String) localGrayConfig);
        }
        return z;
    }

    public boolean getOptionByBoolean(int i, boolean z) {
        Boolean optionByBoolean = getOptionByBoolean(i);
        if (optionByBoolean != null) {
            return optionByBoolean.booleanValue();
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getOptionByString(int r4, java.lang.String r5) {
        /*
            r3 = this;
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.Object r1 = r3.getOption(r4, r0)
            boolean r0 = r1 instanceof java.lang.Object[]
            if (r0 == 0) goto L1f
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r0 = r1.length
            if (r0 <= 0) goto L1f
            r1 = r1[r2]
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L1f
            java.lang.String r1 = (java.lang.String) r1
        L18:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L21
            return r1
        L1f:
            r1 = 0
            goto L18
        L21:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.common.config.ConfigManager.getOptionByString(int, java.lang.String):java.lang.String");
    }
}
