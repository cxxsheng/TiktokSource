package com.bytedance.android.ec.sdk.log;

/* loaded from: classes.dex */
public interface ILogger {
    void d(String str);

    void e(String str, Throwable th);

    void i(String str);

    void v(String str);

    void w(String str, Throwable th);

    public static final class DefaultImpls {
        public static /* synthetic */ void e$default(ILogger iLogger, String str, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    th = null;
                }
                iLogger.e(str, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }

        public static /* synthetic */ void w$default(ILogger iLogger, String str, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    th = null;
                }
                iLogger.w(str, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
        }
    }
}
