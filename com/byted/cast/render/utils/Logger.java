package com.byted.cast.render.utils;

import com.byted.cast.common.CastLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class Logger {
    public static int LOG_LEVEL = 2;
    public static CastLogger mCastLogger;

    public static void setCastLogger(CastLogger castLogger) {
        mCastLogger = castLogger;
    }

    public static void setLogLevel(int i) {
        LOG_LEVEL = i;
    }

    public static String prefix(String str) {
        if (str == null || "".equals(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        return StringBuilderCache.release(sb);
    }

    public static void d(String str, String str2) {
        CastLogger castLogger = mCastLogger;
        if (castLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(prefix(str));
            sb.append(str2);
            castLogger.d("MediaRender", StringBuilderCache.release(sb));
        }
    }

    public static void e(String str, String str2) {
        CastLogger castLogger = mCastLogger;
        if (castLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(prefix(str));
            sb.append(str2);
            castLogger.e("MediaRender", StringBuilderCache.release(sb));
        }
    }

    public static void i(String str, String str2) {
        CastLogger castLogger = mCastLogger;
        if (castLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(prefix(str));
            sb.append(str2);
            castLogger.i("MediaRender", StringBuilderCache.release(sb));
        }
    }

    public static void v(String str, String str2) {
        CastLogger castLogger = mCastLogger;
        if (castLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(prefix(str));
            sb.append(str2);
            castLogger.v("MediaRender", StringBuilderCache.release(sb));
        }
    }

    public static void w(String str, String str2) {
        CastLogger castLogger = mCastLogger;
        if (castLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(prefix(str));
            sb.append(str2);
            castLogger.w("MediaRender", StringBuilderCache.release(sb));
        }
    }
}
