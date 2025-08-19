package com.byted.cast.sdk.log;

import android.text.TextUtils;
import com.byted.cast.common.api.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public class Logger {
    public static String TAG = "BYTELINK";
    public int LOG_LEVEL = 4;
    public ILogger mLogger;
    public String mMirrorId;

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

    public void setLogLevel(int i) {
        this.LOG_LEVEL = i;
    }

    public void setLogger(ILogger iLogger) {
        this.mLogger = iLogger;
    }

    public Logger(String str) {
        this.mMirrorId = str;
    }

    private String prefix(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mMirrorId);
        sb.append(Constants.COLON_SEPARATOR);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(str);
            sb2.append(Constants.COLON_SEPARATOR);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public void d(String str, String str2) {
        if (this.LOG_LEVEL > 3) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        ILogger iLogger = this.mLogger;
        if (iLogger != null) {
            iLogger.onDebug(TAG, strRelease);
        }
    }

    public void e(String str, String str2) {
        if (this.LOG_LEVEL > 6) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        ILogger iLogger = this.mLogger;
        if (iLogger != null) {
            iLogger.onError(TAG, strRelease);
        }
    }

    public void i(String str, String str2) {
        if (this.LOG_LEVEL > 4) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        ILogger iLogger = this.mLogger;
        if (iLogger != null) {
            iLogger.onInfo(TAG, strRelease);
        }
    }

    public void v(String str, String str2) {
        if (this.LOG_LEVEL > 2) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        ILogger iLogger = this.mLogger;
        if (iLogger != null) {
            iLogger.onVerbose(TAG, strRelease);
        }
    }

    public void w(String str, String str2) {
        if (this.LOG_LEVEL > 5) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prefix(str));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        ILogger iLogger = this.mLogger;
        if (iLogger != null) {
            iLogger.onWarn(TAG, strRelease);
        }
    }

    public static void logger(String str, int i, String str2, String str3) {
        Logger logger = LoggerManager.getLogger(str);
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
