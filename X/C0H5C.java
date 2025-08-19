package X;

import android.text.TextUtils;
import com.bytedance.crash.Ensure;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0H5C, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H5C {
    public static void LIZ(String str) {
        RuntimeException runtimeException = new RuntimeException(str);
        if (TextUtils.isEmpty(str)) {
            str = "debugHandleThrowable";
        }
        ALog.e("ExceptionHandler_Notice", str);
        Ensure.ensureNotReachHere(runtimeException, str);
    }
}
