package X;

import android.os.HandlerThread;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Gw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC435760Gw7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C641090OyW a;

    @Override // java.lang.Runnable
    public final void run() {
        C641090OyW c641090OyW = this.a;
        Map<String, HandlerThread> map = c641090OyW.LJJLIIIJLJLI;
        if (map != null && c641090OyW.LJJLIIIJLLLLLLLZ != null) {
            Iterator it = ((ConcurrentHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                HandlerThread handlerThread = (HandlerThread) ((Map.Entry) it.next()).getValue();
                if (handlerThread != null) {
                    try {
                        handlerThread.quitSafely();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.liv6.ClientImpl$98", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        handlerThread.quit();
                    }
                }
            }
            ((ConcurrentHashMap) this.a.LJJLIIIJLJLI).clear();
            ((ConcurrentHashMap) this.a.LJJLIIIJLLLLLLLZ).clear();
        }
    }

    public RunnableC435760Gw7(C641090OyW c641090OyW) {
        this.a = c641090OyW;
    }
}
