package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.LinkedList;

/* renamed from: X.0j9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274080j9P {
    public static void LIZ(C1286080jSl c1286080jSl) {
        ThreadGroup threadGroup;
        try {
            int length = new File("/proc/self/task/").listFiles().length;
            if (length == 0 || (threadGroup = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getThreadGroup()) == null) {
                return;
            }
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            int iActiveCount = threadGroup.activeCount();
            Thread[] threadArr = new Thread[iActiveCount + (iActiveCount / 2)];
            int iEnumerate = threadGroup.enumerate(threadArr);
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < iEnumerate; i++) {
                String name = threadArr[i].getName();
                if (!TextUtils.isEmpty(name)) {
                    linkedList.add(name);
                }
            }
            c1286080jSl.LJIILIIL = length;
            c1286080jSl.LJIILJJIL = linkedList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.lau.LaunchPerfDataFetcher", "fetchThreadData", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
