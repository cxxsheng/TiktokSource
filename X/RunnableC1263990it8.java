package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0it8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1263990it8 implements Runnable {
    public static final RunnableC1263990it8 b = new RunnableC1263990it8();
    public CallbackRunnable _d_p;
    public volatile boolean a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONArray jSONArray = new JSONArray();
            int iMyPid = Process.myPid();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            boolean z = false;
            String deviceId = "0";
            for (EventMonitor eventMonitor : C1264000it9.LIZLLL.keySet()) {
                ConcurrentLinkedQueue<C1263620isX> concurrentLinkedQueue = C1264000it9.LIZLLL.get(eventMonitor);
                if (concurrentLinkedQueue != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    while (true) {
                        if (concurrentLinkedQueue.isEmpty()) {
                            break;
                        }
                        jSONArray2.put(concurrentLinkedQueue.poll().LIZ());
                        C1264000it9.LJI.decrementAndGet();
                        i++;
                        if (i > 100) {
                            z = true;
                            break;
                        }
                    }
                    if (jSONArray2.length() != 0) {
                        JSONObject jSONObject = new JSONObject();
                        deviceId = eventMonitor.getDeviceId("0");
                        jSONObject.put("data", jSONArray2);
                        JSONObject json = Header.createEventHeader(eventMonitor, jCurrentTimeMillis, CrashType.ENSURE, iMyPid).getJson();
                        json.put("from", "npth");
                        jSONObject.put("header", json);
                        jSONArray.put(jSONObject);
                        if (z) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (!C1265410ivQ.LJI(jSONArray)) {
                String eventUploadUrl = NetConfig.getEventUploadUrl();
                HashMap map = new HashMap();
                map.put("device_id", deviceId);
                map.put("os", "Android");
                map.put("sdk_version", C284240AyJ.LIZ);
                map.put("from", "npth");
                String strAppendParamsToURL = UploaderUrl.appendParamsToURL(eventUploadUrl, map);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("list", jSONArray);
                CrashUploader.uploadEvent(strAppendParamsToURL, jSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ev.EventDeliverer$UploadManager", "uploadEvent", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (C1264000it9.LJI.get() <= 0 && C1264000it9.LJII.get() <= 0) {
            C1264000it9.LJIIIIZZ = false;
        } else {
            HandlerThreadC1252510iac.postDelayed(this, 30000L);
            C1264000it9.LJIIIIZZ = true;
        }
    }
}
