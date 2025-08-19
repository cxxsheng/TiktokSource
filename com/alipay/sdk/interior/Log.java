package com.alipay.sdk.interior;

import android.content.Context;
import android.os.SystemClock;
import com.alipay.sdk.m.k.a;
import com.alipay.sdk.m.s.b;
import com.alipay.sdk.m.u.e;

/* loaded from: classes21.dex */
public class Log {
    public static long a;

    public interface ISdkLogCallback {
        void onLogLine(String str);
    }

    public static void setupLogCallback(ISdkLogCallback iSdkLogCallback) {
        e.a(iSdkLogCallback);
    }

    public static boolean forcedLogReport(Context context) {
        try {
            b.d().a(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime() / 1000;
            if (jElapsedRealtime - a < 600) {
                return false;
            }
            a = jElapsedRealtime;
            a.a(context);
            return true;
        } catch (Exception e) {
            e.a(e);
            return false;
        }
    }
}
