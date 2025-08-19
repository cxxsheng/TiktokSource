package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.UrlUtils;
import com.bytedance.article.common.monitor.stack.HttpResponseException;
import com.bytedance.article.common.monitor.stack.HttpUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import org.json.JSONObject;

/* renamed from: X.0jIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279930jIq implements AsyncEventManager.IMonitorTimeTask {
    public static String h = "https://mon.zijieapi.com/monitor/collect/c/exception";
    public static final Object i = new Object();
    public static volatile C1279930jIq j;
    public volatile long a;
    public volatile int b;
    public volatile boolean c;
    public volatile long d;
    public volatile JSONObject e;
    public final LinkedList<C1279960jIt> f = new LinkedList<>();
    public volatile C1279950jIs g;

    public C1279930jIq() {
        AsyncEventManager.getInstance().addTimeTask(this);
        this.g = new C1279950jIs();
    }

    public static C1279930jIq LIZIZ() {
        if (j == null) {
            synchronized (i) {
                if (j == null) {
                    j = new C1279930jIq();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.apm.thread.AsyncEventManager.IMonitorTimeTask
    public void onTimeEvent(long j2) {
        try {
            if (this.g != null) {
                final C1279950jIs c1279950jIs = this.g;
                if (!c1279950jIs.LIZIZ) {
                    if (ApmDelegate.getInstance().isConfigReady()) {
                        c1279950jIs.LIZIZ = true;
                    }
                    AsyncEventManager.getInstance().submitTask(new Runnable() { // from class: X.0jIr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (ApmDelegate.getInstance().isConfigReady()) {
                                    LinkedList linkedList = new LinkedList();
                                    synchronized (c1279950jIs.LIZ) {
                                        linkedList.addAll(c1279950jIs.LIZ);
                                        c1279950jIs.LIZ.clear();
                                    }
                                    while (!linkedList.isEmpty()) {
                                        C1279960jIt c1279960jIt = (C1279960jIt) linkedList.poll();
                                        if (c1279960jIt != null) {
                                            C1279930jIq.LIZIZ().LIZ(c1279960jIt.LIZ, c1279960jIt.LIZIZ, null, false);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.CacheExceptionLog$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    });
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ((jCurrentTimeMillis - this.a > 1200000 && this.b > 0) || this.b > 20) {
                this.a = System.currentTimeMillis();
                AsyncEventManager.getInstance().submitTask(new RunnableC1279920jIp(this));
            }
            if (this.c && jCurrentTimeMillis - this.d > 1800000) {
                this.c = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.ExceptionMonitorManager", "onTimeEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LIZJ(String str, String str2) {
        int statusCode;
        try {
            if (ApmDelegate.getInstance().isConfigReady()) {
                HttpUtil.LIZ(UrlUtils.addParamsToURL(str, ApmContext.getQueryParamsMap()), str2.getBytes(), HttpUtil.CompressType.GZIP);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.ExceptionMonitorManager", "uploadLogs", "java/lang/Throwable", ProfileManager.VERSION);
            if ((th instanceof HttpResponseException) && (statusCode = th.getStatusCode()) >= 500 && statusCode <= 600) {
                this.d = System.currentTimeMillis();
                this.c = true;
            }
        }
    }

    public final void LIZ(String str, String str2, String str3, boolean z) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                boolean z2 = false;
                if (z) {
                    JSONObject jSONObject = new JSONObject(str2);
                    jSONObject.put("log_type", "log_exception");
                    if (str3 != null) {
                        if (str3.length() > 10240) {
                            jSONObject.put("extraMessage", str3.substring(0, 10240));
                        } else {
                            jSONObject.put("extraMessage", str3);
                        }
                    }
                }
                if (!ApmDelegate.getInstance().isConfigReady()) {
                    if (this.g != null) {
                        this.g.LIZ(str, str2);
                        return;
                    }
                    return;
                }
                boolean logTypeSwitch = ApmDelegate.getInstance().getLogTypeSwitch(str);
                boolean serviceNameSwitch = ApmDelegate.getInstance().getServiceNameSwitch(str3);
                if ((logTypeSwitch || serviceNameSwitch) && !this.c) {
                    synchronized (i) {
                        int size = this.f.size();
                        if (size >= 20) {
                            z2 = true;
                        }
                        this.f.add(new C1279960jIt(str, str2));
                        this.b = size + 1;
                    }
                    if (z2) {
                        this.a = System.currentTimeMillis();
                        AsyncEventManager.getInstance().submitTask(new RunnableC1279920jIp(this));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.art1.com.mon.stack.ExceptionMonitorManager", "enq", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
