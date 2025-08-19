package X;

import android.util.Log;
import com.bytedance.android.monitorV2.logger.ILogger;

/* renamed from: X.02f4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C684702f4 implements ILogger {
    public static final boolean LIZ = Log.isLoggable("HBMonitorSDK_Logcat", 3);

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void d(String str, String str2) throws SecurityException {
        while (str2.length() > 3000) {
            if (!LIZ) {
                C02PM.LIZIZ(C02PM.LIZ("d"), str, str2.substring(0, 3000));
            }
            str2 = str2.substring(3000);
        }
        if (!LIZ) {
            C02PM.LIZIZ(C02PM.LIZ("d"), str, str2);
        }
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void e(String str, String str2) throws SecurityException {
        while (str2.length() > 3000) {
            if (!LIZ) {
                C02PM.LIZIZ(C02PM.LIZ("e"), str, str2.substring(0, 3000));
            }
            str2 = str2.substring(3000);
        }
        if (!LIZ) {
            C02PM.LIZIZ(C02PM.LIZ("e"), str, str2);
        }
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void i(String str, String str2) throws SecurityException {
        while (str2.length() > 3000) {
            if (!LIZ) {
                C02PM.LIZIZ(C02PM.LIZ("i"), str, str2.substring(0, 3000));
            }
            str2 = str2.substring(3000);
        }
        if (!LIZ) {
            C02PM.LIZIZ(C02PM.LIZ("i"), str, str2);
        }
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void v(String str, String str2) throws SecurityException {
        while (str2.length() > 3000) {
            if (!LIZ) {
                C02PM.LIZIZ(C02PM.LIZ("v"), str, str2.substring(0, 3000));
            }
            str2 = str2.substring(3000);
        }
        if (!LIZ) {
            C02PM.LIZIZ(C02PM.LIZ("v"), str, str2);
        }
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void w(String str, String str2) throws SecurityException {
        while (str2.length() > 3000) {
            if (!LIZ) {
                C02PM.LIZIZ(C02PM.LIZ("w"), str, str2.substring(0, 3000));
            }
            str2 = str2.substring(3000);
        }
        if (!LIZ) {
            C02PM.LIZIZ(C02PM.LIZ("w"), str, str2);
        }
    }

    @Override // com.bytedance.android.monitorV2.logger.ILogger
    public final void e(String str, String str2, Throwable th) throws SecurityException {
        if (!LIZ) {
            C02PM.LIZIZ(C02PM.LIZ("e"), str, str2);
        }
    }
}
