package com.byted.cast.common.config;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public class ConfigCache {
    public static final String TAG = "ConfigCache";
    public ContextManager.CastContext mCastContext;
    public volatile Config mConfig;
    public final Object mConfigLock = new Object();
    public CastLogger mLogger;
    public Map<Integer, Object[]> sLocalConfig;
    public Map<String, Object> sLocalGrayConfig;
    public Map<String, Object> sRemoteGrayConfig;

    public Map<String, Object> getLocalGrayConfig() {
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.sLocalGrayConfig;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    public Map<String, Object> getRemoteGrayConfig() {
        if (this.sRemoteGrayConfig == null) {
            this.sRemoteGrayConfig = new HashMap();
        }
        return this.sRemoteGrayConfig;
    }

    public boolean isLocalGrayConfigAvailable() {
        Map<String, Object> map = this.sLocalGrayConfig;
        if (map != null && map.size() > 0) {
            return true;
        }
        return false;
    }

    public Config getInitConfig() {
        if (this.mConfig == null) {
            synchronized (this.mConfigLock) {
                if (this.mConfig == null) {
                    this.mConfig = new Config();
                }
            }
        }
        return this.mConfig;
    }

    public void clearInitConfig() {
        this.mLogger.i(TAG, "clearInitConfig");
        synchronized (this.mConfigLock) {
            if (this.mConfig != null && !this.mConfig.isInitialModeBind()) {
                this.mConfig = new Config();
            }
        }
    }

    public void initLocalGrayConfig() {
        if (this.sLocalGrayConfig == null) {
            this.sLocalGrayConfig = new HashMap();
        }
        this.sLocalGrayConfig.clear();
        ContextManager.CastContext castContext = this.mCastContext;
        if (castContext != null && castContext.isRoleSource()) {
            this.sLocalGrayConfig.putAll(PresetCastConfig.generateDefaultSourcePresetCastConfig());
        } else {
            this.sLocalGrayConfig.putAll(PresetCastConfig.generateDefaultSinkPresetCastConfig());
        }
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initLocalGrayConfig: ");
        sb.append(this.sLocalGrayConfig);
        castLogger.i(str, StringBuilderCache.release(sb));
    }

    public ConfigCache(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
    }

    public Object getLocalGrayConfig(String str) {
        Map<String, Object> map;
        if (TextUtils.isEmpty(str) || (map = this.sLocalGrayConfig) == null) {
            return null;
        }
        return map.get(str);
    }

    public void cacheInitConfig(Config config) {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheInitConfig: ");
        sb.append(config);
        castLogger.i(str, StringBuilderCache.release(sb));
        synchronized (this.mConfigLock) {
            if (config == null) {
                return;
            }
            this.mConfig = config;
        }
    }

    public void cacheRemoteGrayConfig(Map<String, Object> map) {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cacheRemoteGrayConfig: remoteGrayConfig: ");
        sb.append(map);
        castLogger.i(str, StringBuilderCache.release(sb));
        if (map != null && map.size() != 0) {
            if (this.sRemoteGrayConfig == null) {
                this.sRemoteGrayConfig = new HashMap();
            }
            this.sRemoteGrayConfig.clear();
            this.sRemoteGrayConfig.putAll(map);
        }
    }

    public Object getLocalConfig(int i, Object... objArr) {
        if (this.sLocalConfig == null) {
            this.sLocalConfig = new HashMap();
        }
        return this.sLocalConfig.get(Integer.valueOf(i));
    }

    public void setLocalConfig(int i, Object... objArr) {
        Object obj;
        if (objArr != null) {
            obj = objArr[0];
        } else {
            obj = null;
        }
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLocalConfig: option: ");
        sb.append(i);
        sb.append(", objects: ");
        sb.append(objArr);
        sb.append(", obj[0]: ");
        sb.append(obj);
        castLogger.i(str, StringBuilderCache.release(sb));
        if (this.sLocalConfig == null) {
            this.sLocalConfig = new HashMap();
        }
        this.sLocalConfig.put(Integer.valueOf(i), objArr);
    }
}
