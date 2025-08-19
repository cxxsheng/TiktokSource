package X;

import com.ss.android.common.applog.AppLog;

/* renamed from: X.12dO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19841512dO {
    public static void LIZ() {
        if (AppLog.getSwitchToBdtracker()) {
            com.bytedance.applog.AppLog.flushAsync();
        } else {
            AppLog.flush();
        }
    }
}
