package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.IUploadCallback;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;

/* renamed from: X.0itN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264140itN {
    public static boolean LIZ;

    public static void LIZ(final String str, final Map<? extends String, ? extends String> map, final Map<String, String> map2, final IUploadCallback iUploadCallback) {
        if (LIZ) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String name = ThreadMethodProxy.currentThread().getName();
        HandlerThreadC1252510iac.post(new Runnable(name, jCurrentTimeMillis, str, map, map2, iUploadCallback) { // from class: X.0itM
            public CallbackRunnable _d_p;
            public final long a;
            public final String b;
            public final Map<? extends String, ? extends String> c;
            public final Map<String, String> d;
            public final IUploadCallback e;
            public final String f;

            @Override // java.lang.Runnable
            public final void run() {
                boolean zUploadEvent;
                C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                if (appMonitor == null) {
                    return;
                }
                try {
                    CrashBody crashBodyLIZ = C1264120itL.LIZ(appMonitor, this.f, this.a, this.b, this.c, this.d);
                    zUploadEvent = CrashUploader.uploadEvent(UploaderUrl.getUrlByCrashTypeAndHeader(CrashType.DART, crashBodyLIZ.getHeader().getJson()), crashBodyLIZ.getJson());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.dart.DartCrash$UploadProcess", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    zUploadEvent = false;
                }
                IUploadCallback iUploadCallback2 = this.e;
                if (iUploadCallback2 != null) {
                    try {
                        iUploadCallback2.afterUpload(zUploadEvent);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.cr.dart.DartCrash$UploadProcess", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }

            {
                this.a = jCurrentTimeMillis;
                this.b = str;
                this.c = map;
                this.d = map2;
                this.e = iUploadCallback;
                this.f = name;
            }
        });
    }
}
