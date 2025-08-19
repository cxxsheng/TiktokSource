package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283230jOA extends AbstractC1283320jOJ {
    public static final int i = Runtime.getRuntime().availableProcessors();
    public static boolean j = false;
    public static int k = 300;
    public static boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f3118m = false;
    public long h = 600000;

    @Override // X.AbstractC1283320jOJ
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.AbstractC1283320jOJ
    public final long LJIIIIZZ() {
        return this.h;
    }

    @Override // X.AbstractC1283320jOJ, com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
        super.onReady();
        j = true;
    }

    public C1283230jOA() {
        this.e = "thread";
    }

    @Override // X.AbstractC1283320jOJ
    public final void LJ() {
        if (l && f3118m && System.currentTimeMillis() - ApmContext.getInitTimeStamp() > 1200000) {
            LJIIJ(null, false);
        }
    }

    @Override // X.AbstractC1283320jOJ
    public final void LIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2 = false;
        if (jSONObject.optInt("enable_thread_collect", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        l = z;
        if (jSONObject.optInt("enable_upload", 0) == 1) {
            z2 = true;
        }
        f3118m = z2;
        k = jSONObject.optInt("thread_count_threshold", 300);
        this.h = jSONObject.optLong("collect_interval", 10L) * 60000;
    }

    public static int LJIIJ(final String str, final boolean z) {
        try {
            final int length = new File("/proc/self/task/").list().length;
            if (length != 0) {
                final ThreadGroup threadGroup = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getThreadGroup();
                while (threadGroup.getParent() != null) {
                    threadGroup = threadGroup.getParent();
                }
                final int[] iArr = {threadGroup.activeCount()};
                AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jOB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr2;
                        int i2;
                        if (!z && (i2 = (iArr2 = iArr)[0]) >= C1283230jOA.k && C1283230jOA.j) {
                            Thread[] threadArr = new Thread[i2 + (i2 / 2)];
                            iArr2[0] = threadGroup.enumerate(threadArr);
                            StringBuilder sb = new StringBuilder();
                            int i3 = 0;
                            while (true) {
                                int i4 = iArr[0];
                                if (i3 < i4) {
                                    String name = threadArr[i3].getName();
                                    if (!TextUtils.isEmpty(name)) {
                                        sb.append(name);
                                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    }
                                    i3++;
                                } else {
                                    try {
                                        C1284700jQX.LJI().LIZIZ(new PerfData(C1283230jOA.LJIIIZ(length, i4, str, sb.toString())));
                                        return;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.apm.per1.ThreadCollector$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        return;
                                    }
                                }
                            }
                        } else {
                            try {
                                C1284700jQX.LJI().LIZIZ(new PerfData(C1283230jOA.LJIIIZ(length, iArr[0], str, null)));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.per1.ThreadCollector$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                });
                return (length << 16) + iArr[0];
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.per1.ThreadCollector", "reportThreadCount", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return 0;
    }

    public static JSONObject LJIIIZ(int i2, int i3, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (i2 > 0) {
            try {
                jSONObject.put("total_thread_count", i2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.per1.ThreadCollector", "buj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
            }
        }
        jSONObject.put("java_thread_count", i3);
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put(Scene.SCENE_SERVICE, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("thread_detail", str2);
        }
        jSONObject.put("is_main_process", ApmContext.isMainProcess());
        jSONObject.put("cpu_count", i);
        jSONObject.put("process_name", ApmContext.getCurrentProcessName());
        return jSONObject;
    }
}
