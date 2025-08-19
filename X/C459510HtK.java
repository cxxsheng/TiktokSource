package X;

import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.mira.exception.MonitorException;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0HtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459510HtK {
    public static void LIZ(String str, String str2) {
        try {
            EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement(C459510HtK.class.getName(), "", "", 0), C1278270jGA.LIZ(new MonitorException(str2)), str2, ThreadMethodProxy.currentThread().getName(), true, "EnsureNotReachHere", "mira_custom_exception");
            eventBodyWrapEnsure.addFilter("mira_custom_exception", str);
            EventUploadQueue.enqueue(eventBodyWrapEnsure);
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira", " reportIfTimeout failed.", th);
        }
    }
}
