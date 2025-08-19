package com.bytedance.android.live.core.log;

import X.InterfaceC212618182j;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.alog.middleware.ALogService;
import com.ss.android.agilelogger.ALog;

/* loaded from: classes46.dex */
public class ALogger {
    public static boolean isLevelTooLow(int i) {
        if (!ALoggerConfigHelper.LIZ().LIZJ() || i >= ALoggerConfigHelper.LIZ().LIZLLL()) {
            return false;
        }
        return true;
    }

    public static boolean isLoggable(int i) {
        if (ALoggerConfigHelper.LIZ || !ALoggerConfigHelper.LIZ().LIZ() || isLevelTooLow(i)) {
            return false;
        }
        return true;
    }

    public static void d(String str, String str2) {
        print(3, str, str2);
    }

    public static void i(String str, String str2) {
        print(4, str, str2);
    }

    public static void v(String str, InterfaceC212618182j interfaceC212618182j) {
        print(2, str, interfaceC212618182j);
    }

    public static void d(String str, InterfaceC212618182j interfaceC212618182j) {
        print(3, str, interfaceC212618182j);
    }

    public static void e(String str, String str2) {
        print(6, str, str2);
    }

    public static void v(String str, String str2) {
        print(2, str, str2);
    }

    public static void w(String str, String str2) {
        print(5, str, str2);
    }

    public static void e(String str, Throwable th) {
        throwable(6, str, null, th);
    }

    public static void w(String str, Throwable th) {
        throwable(5, str, null, th);
    }

    public static void e(String str, String str2, Throwable th) {
        throwable(6, str, str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        throwable(5, str, str2, th);
    }

    public static void stacktrace(int i, String str, StackTraceElement[] stackTraceElementArr) {
        if (!isLoggable(i)) {
            return;
        }
        ALogService.LJ(i, str, stackTraceElementArr);
    }

    public static void bundle(int i, String str, Bundle bundle) {
        if (isLoggable(i) && ALogService.LIZ != null) {
            ALogService.LIZ.getClass();
            ALog.bundle(i, str, bundle);
        }
    }

    public static void header(int i, String str, String str2) {
        if (isLoggable(i) && ALogService.LIZ != null) {
            ALogService.LIZ.getClass();
            ALog.header(i, str, str2);
        }
    }

    public static void intent(int i, String str, Intent intent) {
        if (isLoggable(i) && ALogService.LIZ != null) {
            ALogService.LIZ.getClass();
            ALog.intent(i, str, intent);
        }
    }

    public static void json(int i, String str, String str2) {
        if (isLoggable(i) && ALogService.LIZ != null) {
            ALogService.LIZ.getClass();
            ALog.json(i, str, str2);
        }
    }

    public static void thread(int i, String str, Thread thread) {
        if (isLoggable(i) && ALogService.LIZ != null) {
            ALogService.LIZ.getClass();
            ALog.thread(i, str, thread);
        }
    }

    public static void print(int i, String str, String str2) {
        if (!isLoggable(i)) {
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            ALogService.LIZ(str, str2);
                            return;
                        }
                        return;
                    }
                    ALogService.LJI(str, str2);
                    return;
                }
                ALogService.LIZLLL(str, str2);
                return;
            }
            ALogService.dSafely(str, str2);
            return;
        }
        ALogService.LJFF(str, str2);
    }

    public static void print(int i, String str, InterfaceC212618182j interfaceC212618182j) {
        if (interfaceC212618182j == null) {
            return;
        }
        if (ALoggerConfigHelper.LIZ().LIZIZ()) {
            if (isLoggable(i)) {
                print(i, str, interfaceC212618182j.generate());
                return;
            }
            return;
        }
        print(i, str, interfaceC212618182j.generate());
    }

    public static void throwable(int i, String str, String str2, Throwable th) {
        print(i, str, str2, th);
    }

    public static void print(int i, String str, String str2, Throwable th) {
        if (!isLoggable(i)) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (i != 5) {
            if (i == 6) {
                if (zIsEmpty) {
                    ALogService.LIZJ(str, th);
                    return;
                } else {
                    ALogService.LIZIZ(str, str2, th);
                    return;
                }
            }
            return;
        }
        if (zIsEmpty) {
            ALogService.LJIIIIZZ(str, th);
        } else {
            ALogService.LJII(str, str2, th);
        }
    }
}
