package X;

import android.R;
import android.app.Activity;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.EventData;
import com.bytedance.apm.logging.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284590jQM {
    public static final C1284590jQM LJI = new C1284590jQM();
    public static boolean LJII = false;
    public TransmitHandler LIZ;
    public ReferenceQueue<Object> LIZIZ;
    public Set<String> LIZJ;
    public C1285040jR5 LIZLLL;
    public long LJ;
    public volatile C1284900jQr LJFF;

    public static void LIZIZ() throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Runtime.getRuntime().gc();
        try {
            Thread.sleep(100L);
            System.runFinalization();
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GC time done, cost: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(" ms.");
                Logger.i("DetectActivityLeakTask", StringBuilderCache.release(sb));
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.mem.DetectActivityLeakTask", "enqueueReferences", "java/lang/InterruptedException", ProfileManager.VERSION);
            throw new AssertionError();
        }
    }

    public final void LIZ(final C1283900jPF c1283900jPF, String str) throws JSONException {
        TransmitHandler transmitHandler;
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Leak:");
            sb.append(str);
            Logger.e("DetectActivityLeakTask", StringBuilderCache.release(sb));
        }
        Activity activity = (Activity) c1283900jPF.get();
        if (activity == null) {
            return;
        }
        if (this.LIZLLL.LIZLLL && (transmitHandler = this.LIZ) != null) {
            transmitHandler.post(new Runnable() { // from class: X.0jPE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1284590jQM c1284590jQM = this.b;
                    final C1283900jPF c1283900jPF2 = c1283900jPF;
                    c1284590jQM.getClass();
                    Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0jPD
                        @Override // android.os.MessageQueue.IdleHandler
                        public final boolean queueIdle() {
                            Activity activity2 = (Activity) c1283900jPF2.get();
                            if (activity2 == null) {
                                return false;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (activity2.getWindow() != null && activity2.getWindow().peekDecorView() != null) {
                                try {
                                    if (activity2.isDestroyed()) {
                                        if (activity2.getWindow().getContext() == activity2) {
                                            View rootView = activity2.getWindow().peekDecorView().getRootView();
                                            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
                                            if (viewGroup.getChildCount() > 0 && viewGroup.getChildAt(0).getContext() == activity2) {
                                                C834530Whk.LIZ(activity2, rootView);
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.apm.per1.mem.ut.ActivityLeakFixer", "unbindDrawables", "java/lang/Throwable", ProfileManager.VERSION);
                                    if (ApmContext.isDebugMode()) {
                                        Logger.w("ActivityLeakFixer", "caught unexpected exception when unbind drawables.", th.getMessage());
                                    }
                                }
                                return false;
                            }
                            if (ApmContext.isDebugMode()) {
                                Logger.i("ActivityLeakFixer", "unbindDrawables, ui or ui's window is null, skip rest works.");
                            }
                            if (ApmContext.isDebugMode()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("unbindDrawables done, cost: ");
                                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                sb2.append(" ms.");
                                Logger.i("ActivityLeakFixer", StringBuilderCache.release(sb2));
                            }
                            return false;
                        }
                    });
                }
            });
        }
        if (this.LIZLLL.LIZJ) {
            String name = activity.getClass().getName();
            boolean zLIZLLL = C1285970jSa.LIZLLL("activity_leak_event");
            if (ApmContext.isDebugMode()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("activity_leak_event : ");
                sb2.append(zLIZLLL);
                Logger.i("ActivityLeakFixer", StringBuilderCache.release(sb2));
            }
            if (zLIZLLL && !TextUtils.isEmpty(name)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(name, 1);
                    C1284700jQX.LJI().LIZIZ(new EventData("activity_leak_event", 0, null, jSONObject, null, null));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.per1.mem.ut.ActivityLeakFixer", "uploadLeakEvent", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (ApmContext.isDebugMode()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("upload leak activity:");
                sb3.append(activity.getLocalClassName());
                Logger.i("DetectActivityLeakTask", StringBuilderCache.release(sb3));
            }
        }
        ((CopyOnWriteArraySet) this.LIZJ).remove(c1283900jPF.LIZ);
        InterfaceC1286630jTe interfaceC1286630jTe = this.LIZLLL.LJ;
        if (interfaceC1286630jTe != null) {
            interfaceC1286630jTe.LIZ();
        }
    }
}
