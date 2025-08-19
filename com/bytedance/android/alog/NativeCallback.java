package com.bytedance.android.alog;

import com.ss.android.agilelogger.ALog;

/* loaded from: classes47.dex */
public class NativeCallback {
    public static void onNativeDeleteLog(String str, long j, int i) {
        ALog.notifyLogFileDelete(str, j, i);
    }
}
