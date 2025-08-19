package com.byted.cast.common;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.auth.DefaultAuthWrapper;
import com.byted.cast.common.auth.ICastAuth;
import com.byted.cast.common.config.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes43.dex */
public final class ContextManager {
    public static final String TAG = "ContextManager";
    public static final ConcurrentHashMap<CastContext, ICastAuth> sAuthManagerMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CastContext, ConfigManager> sConfigManagerMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CastContext, CastLogger> sLoggerMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CastContext, CastMonitor> sMonitorMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CastContext, TeaEventTrack> sTeaEventTrackMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CastContext, DeviceInfoManager> sDeviceInfoManagerMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CastContext, AppLogWrapper> sAppLogWrapperMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<CastContext, NsdHelper> sNsdHelperMap = new ConcurrentHashMap<>();
    public static final Object sAuthLock = new Object();
    public static final Object sConfigLock = new Object();
    public static final Object sLoggerLock = new Object();
    public static final Object sMonitorLock = new Object();
    public static final Object sTeaEventTrackLock = new Object();
    public static final Object sDeviceInfoManagerLock = new Object();
    public static final Object sAppLogWrapperLock = new Object();
    public static final Object sNsdHelperLock = new Object();

    public static void clear(CastContext castContext) {
    }

    /* loaded from: classes41.dex */
    public static final class CastContext {
        public int httpPort;
        public final String mContextId;
        public boolean mIsBleBrowse;
        public boolean mIsBlePublish;
        public String mProjectId;
        public final String mRealContextId;

        public String getContextId() {
            return this.mContextId;
        }

        public int getHttpPort() {
            return this.httpPort;
        }

        public String getProjectId() {
            return this.mProjectId;
        }

        public String getRealContextId() {
            return this.mRealContextId;
        }

        public boolean isBleBrowse() {
            return this.mIsBleBrowse;
        }

        public boolean isBlePublish() {
            return this.mIsBlePublish;
        }

        public int hashCode() {
            String str = this.mContextId;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public boolean isRoleSource() {
            String[] strArrSplit = this.mContextId.split("_");
            if (strArrSplit.length > 0 && TextUtils.equals(strArrSplit[0], "sink")) {
                return false;
            }
            return true;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CastContext: ");
            sb.append(this.mContextId);
            return StringBuilderCache.release(sb);
        }

        public void setBleBrowse(boolean z) {
            this.mIsBleBrowse = z;
        }

        public void setBlePublish(boolean z) {
            this.mIsBlePublish = z;
        }

        public void setHttpPort(int i) {
            this.httpPort = i;
        }

        public void setProjectId(String str) {
            this.mProjectId = str;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof CastContext) && TextUtils.equals(((CastContext) obj).mContextId, this.mContextId)) {
                return true;
            }
            return false;
        }

        public CastContext(String str) {
            String str2;
            if (!TextUtils.isEmpty(str)) {
                this.mContextId = str;
                String[] strArrSplit = str.split("_");
                if (strArrSplit.length > 1) {
                    str2 = strArrSplit[1];
                } else {
                    str2 = "";
                }
                this.mRealContextId = str2;
                return;
            }
            throw new IllegalArgumentException("contextId couldn't be null");
        }
    }

    public static SourceMonitorUtils getSourceMonitor(CastContext castContext) {
        return getMonitor(castContext).getSourceMonitor();
    }

    public static AppLogWrapper getAppLogWrapper(CastContext castContext) {
        if (castContext == null) {
            return AppLogWrapper.getInstance();
        }
        ConcurrentHashMap<CastContext, AppLogWrapper> concurrentHashMap = sAppLogWrapperMap;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (sAppLogWrapperLock) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, AppLogWrapper.createInstance(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public static ConfigManager getConfigManager(CastContext castContext) {
        if (castContext == null) {
            return ConfigManager.getInstance();
        }
        ConcurrentHashMap<CastContext, ConfigManager> concurrentHashMap = sConfigManagerMap;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (sConfigLock) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, ConfigManager.createInstance(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public static DeviceInfoManager getDeviceInfoManager(CastContext castContext) {
        if (castContext == null) {
            return DeviceInfoManager.getInstance();
        }
        ConcurrentHashMap<CastContext, DeviceInfoManager> concurrentHashMap = sDeviceInfoManagerMap;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (sDeviceInfoManagerLock) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, DeviceInfoManager.createInstance(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public static CastLogger getLogger(CastContext castContext) {
        if (castContext == null) {
            return CastLogger.getInstance();
        }
        ConcurrentHashMap<CastContext, CastLogger> concurrentHashMap = sLoggerMap;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (sLoggerLock) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, CastLogger.createInstance(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public static CastMonitor getMonitor(CastContext castContext) {
        if (castContext == null) {
            return CastMonitor.getInstance();
        }
        ConcurrentHashMap<CastContext, CastMonitor> concurrentHashMap = sMonitorMap;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (sMonitorLock) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, CastMonitor.createInstance(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public static NsdHelper getNsdHelper(CastContext castContext) {
        if (castContext == null) {
            return NsdHelper.getInstance();
        }
        ConcurrentHashMap<CastContext, NsdHelper> concurrentHashMap = sNsdHelperMap;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (sNsdHelperLock) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, NsdHelper.createInstance(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public static TeaEventTrack getTeaEventTrack(CastContext castContext) {
        if (castContext == null) {
            return TeaEventTrack.getInstance();
        }
        ConcurrentHashMap<CastContext, TeaEventTrack> concurrentHashMap = sTeaEventTrackMap;
        if (concurrentHashMap.get(castContext) == null) {
            synchronized (sTeaEventTrackLock) {
                if (concurrentHashMap.get(castContext) == null) {
                    concurrentHashMap.put(castContext, TeaEventTrack.createInstance(castContext));
                }
            }
        }
        return concurrentHashMap.get(castContext);
    }

    public static ICastAuth getAuthManager(CastContext castContext) {
        ICastAuth defaultAuthWrapper;
        if (PreferenceUtils.isByteUserToB()) {
            if (castContext == null) {
                castContext = new CastContext("default_context_id");
            }
            ConcurrentHashMap<CastContext, ICastAuth> concurrentHashMap = sAuthManagerMap;
            if (concurrentHashMap.get(castContext) == null) {
                synchronized (sAuthLock) {
                    if (concurrentHashMap.get(castContext) == null) {
                        try {
                            defaultAuthWrapper = (ICastAuth) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.cast.auth.AuthWrapper").getDeclaredConstructor(CastContext.class).newInstance(castContext);
                            try {
                                String str = TAG;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("AuthManager: ");
                                sb.append(defaultAuthWrapper);
                                Logger.i(str, StringBuilderCache.release(sb));
                            } catch (Throwable th) {
                                th = th;
                                String str2 = TAG;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getAuthManager error: ");
                                sb2.append(th.getMessage());
                                Logger.i(str2, StringBuilderCache.release(sb2));
                                if (defaultAuthWrapper == null) {
                                    defaultAuthWrapper = DefaultAuthWrapper.getInstance();
                                }
                                sAuthManagerMap.put(castContext, defaultAuthWrapper);
                                return sAuthManagerMap.get(castContext);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            defaultAuthWrapper = null;
                        }
                        if (defaultAuthWrapper == null) {
                        }
                        sAuthManagerMap.put(castContext, defaultAuthWrapper);
                    }
                    defaultAuthWrapper = DefaultAuthWrapper.getInstance();
                    sAuthManagerMap.put(castContext, defaultAuthWrapper);
                }
            }
            return sAuthManagerMap.get(castContext);
        }
        return DefaultAuthWrapper.getInstance();
    }
}
