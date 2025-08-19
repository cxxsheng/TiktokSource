package X;

import android.os.Process;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267530iyq {
    public static void LIZ(final String str, String str2, Throwable th) {
        Object objInvoke;
        HashMap map = new HashMap();
        map.put(str, ProfileManager.VERSION);
        Npth.addTags(map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time=");
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(System.currentTimeMillis())));
        sb.append(",tid=");
        sb.append(Process.myTid());
        sb.append(",thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(",trace=");
        sb.append(Log.getStackTraceString(th));
        sb.append(",extra=");
        sb.append(str2);
        final String strRelease = StringBuilderCache.release(sb);
        String stacktrace_message = Log.getStackTraceString(th);
        Intrinsics.checkNotNullParameter(stacktrace_message, "stacktrace_message");
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236270iAQ.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1236270iAQ)) {
                objInvoke = null;
            }
            InterfaceC1236270iAQ interfaceC1236270iAQ = (InterfaceC1236270iAQ) objInvoke;
            if (interfaceC1236270iAQ != null) {
                interfaceC1236270iAQ.reportInfo("ProxyDecorView", stacktrace_message);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cr.aho.pro15.QssReportUtil", "findChildThreadDoViewReport", "java/lang/Throwable", ProfileManager.VERSION);
        }
        AHook.getCallback().e(str, strRelease);
        AttachUserData attachUserData = new AttachUserData() { // from class: X.0iyr
            @Override // com.bytedance.crash.AttachUserData
            public final Map getUserData(CrashType crashType) {
                String str3 = str;
                String str4 = strRelease;
                HashMap map2 = new HashMap();
                map2.put(str3, str4);
                return map2;
            }
        };
        Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
        Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
        Npth.addAttachLongUserData(attachUserData, CrashType.NATIVE);
    }
}
