package com.byted.cast.common;

import android.text.TextUtils;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.ILogger;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class CastLogger {
    public static int NO_LOG = 10;
    public static String TAG = "ByteCast";
    public static volatile CastLogger sInstance;
    public int logLevel = 3;
    public ILogger logger;
    public ContextManager.CastContext mCastContext;

    public static int transNativeLogLevelToJava(int i) {
        if (i == -1) {
            return 7;
        }
        if (i == 0) {
            return 6;
        }
        if (i == 1) {
            return 5;
        }
        if (i != 3) {
            return i != 4 ? 4 : 2;
        }
        return 3;
    }

    public int getLogLevel() {
        return this.logLevel;
    }

    public static CastLogger getInstance() {
        if (sInstance == null) {
            synchronized (CastLogger.class) {
                if (sInstance == null) {
                    sInstance = new CastLogger(null);
                }
            }
        }
        return sInstance;
    }

    public void setLogLevel(int i) {
        this.logLevel = i;
    }

    public void setLogger(ILogger iLogger) {
        this.logger = iLogger;
    }

    public void d(String str) {
        d(TAG, str);
    }

    public void e(String str) {
        e(TAG, str);
    }

    public void i(String str) {
        i(TAG, str);
    }

    public void v(String str) {
        v(TAG, str);
    }

    public void w(String str) {
        w(TAG, str);
    }

    public CastLogger(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
    }

    public static CastLogger createInstance(ContextManager.CastContext castContext) {
        if (castContext == null) {
            return getInstance();
        }
        return new CastLogger(castContext);
    }

    public void setEnable(boolean z) {
        if (z) {
            setLogLevel(this.logLevel);
        } else {
            setLogLevel(NO_LOG);
        }
    }

    private String prefix(String str) {
        String strRelease;
        int iIndexOf;
        String projectId;
        String strRelease2 = "";
        if (TextUtils.isEmpty(str)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(str);
            sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
            strRelease = StringBuilderCache.release(sb);
        }
        ContextManager.CastContext castContext = this.mCastContext;
        if (castContext != null) {
            if (TextUtils.isEmpty(castContext.getProjectId())) {
                iIndexOf = -2;
            } else {
                iIndexOf = this.mCastContext.getProjectId().indexOf(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            if (iIndexOf != -2) {
                StringBuilder sb3 = StringBuilderCache.get();
                if (iIndexOf > 0) {
                    projectId = this.mCastContext.getProjectId().substring(0, iIndexOf);
                } else {
                    projectId = this.mCastContext.getProjectId();
                }
                sb3.append(projectId);
                sb3.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
                strRelease2 = StringBuilderCache.release(sb3);
            }
            sb2.append(strRelease2);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public void d(String str, String str2) {
        ILogger iLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.logLevel <= 3 && (iLogger = this.logger) != null) {
            iLogger.onDebug(TAG, strRelease);
        }
    }

    public void e(String str, String str2) {
        ILogger iLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.logLevel <= 6 && (iLogger = this.logger) != null) {
            iLogger.onError(TAG, strRelease);
        }
    }

    public void i(String str, String str2) {
        ILogger iLogger;
        if (!TextUtils.isEmpty(str2) && str2.length() < 4) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.logLevel <= 4 && (iLogger = this.logger) != null) {
            iLogger.onInfo(TAG, strRelease);
        }
    }

    public void v(String str, String str2) {
        ILogger iLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.logLevel <= 2 && (iLogger = this.logger) != null) {
            iLogger.onVerbose(TAG, strRelease);
        }
    }

    public void w(String str, String str2) {
        ILogger iLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.logLevel <= 5 && (iLogger = this.logger) != null) {
            iLogger.onWarn(TAG, strRelease);
        }
    }

    public void e(String str, String str2, Throwable th) {
        ILogger iLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.logLevel <= 6 && (iLogger = this.logger) != null) {
            iLogger.onError(TAG, strRelease, th);
        }
    }

    public static void logger(String str, int i, String str2, String str3) {
        ContextManager.CastContext castContext;
        if (TextUtils.equals("bytelink_sink", str)) {
            castContext = null;
        } else {
            castContext = new ContextManager.CastContext(str);
        }
        CastLogger logger = ContextManager.getLogger(castContext);
        switch (transNativeLogLevelToJava(i)) {
            case 2:
            case 7:
                logger.v(str2, str3);
                break;
            case 3:
                logger.d(str2, str3);
                break;
            case 4:
                logger.i(str2, str3);
                break;
            case 5:
                logger.w(str2, str3);
                break;
            case 6:
                logger.e(str2, str3);
                break;
        }
    }
}
