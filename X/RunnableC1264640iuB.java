package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* renamed from: X.0iuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1264640iuB implements Runnable {
    public static long a;
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (C0HKD.LIZ()) {
                final C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                if (appMonitor != null) {
                    C1264180itR.LIZ();
                    long j = a;
                    try {
                        C1265010ium c1265010ium = C1265010ium.LJ;
                        if (c1265010ium != null) {
                            c1265010ium.LIZJ(appMonitor, j);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.cr.cr.CrashManager", "up", "java/lang/Exception", ProfileManager.VERSION);
                        C1263980it7.LIZJ("NPTH_ANR_ERROR_AppMonitor", e);
                    }
                    long j2 = a;
                    try {
                        C1265070ius c1265070ius = C1265070ius.LJII;
                        if (c1265070ius != null) {
                            c1265070ius.LJFF(appMonitor, j2);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.cr.anr1.AnrManager", "up", "java/lang/Exception", ProfileManager.VERSION);
                        C1263980it7.LIZJ("NPTH_ANR_ERROR_upload", e2);
                    }
                    C1264180itR.LJFF();
                    C1260280in9.LIZIZ().LIZLLL();
                    try {
                        new Runnable(appMonitor) { // from class: X.0iue
                            public CallbackRunnable _d_p;
                            public int a;
                            public final C1265600ivj b;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                HashMap map;
                                String str;
                                String str2;
                                String str3;
                                int i;
                                String deviceId;
                                if (C1264940iuf.LIZJ() && C0HKD.LIZ()) {
                                    C1265600ivj c1265600ivj = this.b;
                                    HashMap<String, C1264950iug> map2 = C1264940iuf.LIZIZ;
                                    synchronized (map2) {
                                        map = new HashMap(map2);
                                        map2.clear();
                                    }
                                    Iterator it = map.keySet().iterator();
                                    while (it.hasNext()) {
                                        C1264950iug c1264950iug = (C1264950iug) map.get(it.next());
                                        if (c1264950iug != null && !((ArrayList) c1264950iug.LIZIZ).isEmpty()) {
                                            HashSet hashSet = new HashSet();
                                            Iterator it2 = ((ArrayList) c1264950iug.LIZIZ).iterator();
                                            while (it2.hasNext()) {
                                                List<String> listLIZ = C1264940iuf.LIZ(((Long) it2.next()).longValue(), c1264950iug.LIZ);
                                                if (listLIZ != null) {
                                                    hashSet.addAll(listLIZ);
                                                }
                                            }
                                            if (!hashSet.isEmpty()) {
                                                ArrayList arrayList = new ArrayList(hashSet);
                                                String str4 = c1264950iug.LIZ;
                                                try {
                                                    i = Integer.parseInt(c1265600ivj.getAppId());
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.cr.alo.AlogManager", "upalo", "java/lang/Throwable", ProfileManager.VERSION);
                                                }
                                                if (i > 0) {
                                                    try {
                                                        deviceId = c1265600ivj.getDeviceId("0");
                                                    } catch (Throwable th2) {
                                                        CatcherTrace.reportThrowable(th2, "c.b.cr.alo.AlogManager", "upalo", "java/lang/Throwable", ProfileManager.VERSION);
                                                        C1263980it7.LIZLLL(th2);
                                                    }
                                                    if (TextUtils.isEmpty(deviceId)) {
                                                        str = "no_did";
                                                    } else if (CrashUploader.uploadAlogFiles(UploaderUrl.appendAlogUrlParams(NetConfig.getAlogUploadUrl(), i, deviceId, c1265600ivj.getVersionName(), c1265600ivj.getUpdateVersionCode()), i, deviceId, str4, arrayList)) {
                                                        str = "success";
                                                    } else {
                                                        str = "unknown";
                                                    }
                                                } else {
                                                    str = "no_aid";
                                                }
                                                C1264420itp c1264420itp = new C1264420itp("alog_check");
                                                Object[] objArr = new Object[6];
                                                objArr[0] = "check_result";
                                                objArr[1] = str;
                                                objArr[2] = "crash_type";
                                                if (c1264950iug.LIZJ) {
                                                    str2 = "lunch";
                                                } else {
                                                    str2 = LiveAudienceAvatarConfig.DEFAULT;
                                                }
                                                objArr[3] = str2;
                                                objArr[4] = "alog_inited";
                                                if (C1264940iuf.LIZJ()) {
                                                    str3 = "true";
                                                } else {
                                                    str3 = "uncertain";
                                                }
                                                objArr[5] = str3;
                                                C1265410ivQ.LIZ(c1264420itp.LIZ, objArr);
                                                c1264420itp.LIZ();
                                            }
                                        }
                                    }
                                    return;
                                }
                                int i2 = this.a;
                                this.a = i2 + 1;
                                if (i2 < 60) {
                                    HandlerThreadC1252510iac.postDelayed(this, 2000L);
                                }
                            }

                            {
                                this.b = appMonitor;
                            }
                        }.run();
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.cr.alo.AlogManager", "up", "java/lang/Exception", ProfileManager.VERSION);
                        C1263980it7.LIZJ("NPTH_ANR_ERROR_AlogManager", e3);
                    }
                }
                NativeBridge.LJJIZ();
                long j3 = a;
                if (j3 > 0) {
                    HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0iw8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC1265860iw9.LIZIZ = true;
                            ConcurrentLinkedQueue<AbstractC1265860iw9> concurrentLinkedQueue = AbstractC1265860iw9.LIZ;
                            if (!concurrentLinkedQueue.isEmpty()) {
                                Iterator<AbstractC1265860iw9> it = concurrentLinkedQueue.iterator();
                                while (it.hasNext()) {
                                    try {
                                        it.next().getClass();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.cr.up.CrashUploadHandler", "afterUploadEnd", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }
                    }, j3);
                    return;
                }
                return;
            }
            HandlerThreadC1252510iac.postDelayed(new RunnableC1264640iuB(), 1000L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.up.LaunchScanner", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LJ("NPTH_ANR_ERROR_LaunchScanner", th);
        }
    }
}
