package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.monitor.EventMonitor;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1265310ivG implements Runnable {
    public static final ConcurrentHashMap<EventMonitor, RunnableC1265310ivG> j = new ConcurrentHashMap<>();
    public CallbackRunnable _d_p;
    public File a;
    public JSONObject b;
    public final EventMonitor d;
    public volatile boolean e;
    public boolean f;
    public long c = 1200;
    public long g = -1;
    public long i = 60000;
    public List<InterfaceC1264400itn> h = new CopyOnWriteArrayList();

    public final File LIZ() {
        File file = this.a;
        if (file != null) {
            return file;
        }
        File file2 = new File(C1264990iuk.LJFF(), "configs");
        if (!file2.exists()) {
            C1265480ivX.LIZJ(file2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d.getAppId());
        sb.append(".config");
        File file3 = new File(file2, StringBuilderCache.release(sb));
        this.a = file3;
        return file3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        if (!TextUtils.isEmpty(this.d.getAppId()) && !TextUtils.isEmpty(this.d.getDeviceId(""))) {
            HandlerThreadC1252510iac.removeCallbacks(this);
            LIZIZ();
        } else if (this.d instanceof C1265600ivj) {
            HandlerThreadC1252510iac.postDelayed(this, 200L);
        } else {
            HandlerThreadC1252510iac.postDelayed(this, 500L);
        }
    }

    public void LIZIZ() throws IOException {
        LJII();
        if (C442860HIb.LJ(C1264990iuk.LJ())) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            long j2 = this.c * 1000;
            if (jCurrentTimeMillis <= j2 && jCurrentTimeMillis >= 0) {
                HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0ixL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL();
                    }
                }, j2 - jCurrentTimeMillis);
                return;
            } else {
                LIZLLL();
                return;
            }
        }
        FileObserverC1265980iwL fileObserverC1265980iwL = new FileObserverC1265980iwL(this, LIZ());
        if (!fileObserverC1265980iwL.LIZ.exists()) {
            try {
                fileObserverC1265980iwL.LIZ.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.con1.ConfigManager$ConfigFileObserver", "st", "java/io/IOException", ProfileManager.VERSION);
                return;
            }
        }
        fileObserverC1265980iwL.startWatching();
    }

    public final void LIZLLL() {
        long jMin;
        if (!C0HKD.LIZ()) {
            HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0ixM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL();
                }
            }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
            return;
        }
        if (LJ()) {
            jMin = this.c;
        } else {
            jMin = Math.min(this.i * 2, 600L);
            this.i = jMin;
        }
        if (C1264610iu8.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryConfigFromRemote:");
            sb.append(jMin);
            StringBuilderCache.release(sb);
        }
        HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0ixN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        }, jMin * 1000);
    }

    public final boolean LJ() {
        byte[] bArrDoGet;
        boolean zLJFF = false;
        try {
            String strAppendUrlParamsByMonitor = UploaderUrl.appendUrlParamsByMonitor(NetConfig.getApmConfigUrl(), this.d);
            if (C1264610iu8.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryFromNet:");
                sb.append(strAppendUrlParamsByMonitor);
                StringBuilderCache.release(sb);
            }
            bArrDoGet = CrashUploader.doGet(strAppendUrlParamsByMonitor);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.con1.ConfigManager", "queryFromNet", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th);
        }
        if (bArrDoGet == null || bArrDoGet.length <= 0) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject = new JSONObject(new String(bArrDoGet)).optJSONObject("ret");
        if (jSONObjectOptJSONObject != null) {
            zLJFF = LJFF(jSONObjectOptJSONObject);
            return zLJFF;
        }
        return zLJFF;
    }

    public final void LJII() {
        String strLIZIZ;
        File fileLIZ = LIZ();
        try {
            strLIZIZ = FileUtils.LIZIZ(fileLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.con1.ConfigManager", "queryFromLocal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                this.g = jSONObject.optLong("monitor_configure_refresh_time");
                if (C1264610iu8.LIZ()) {
                    this.d.getAppId();
                }
                LJI(jSONObject);
                LIZJ(jSONObject, true);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.cr.con1.ConfigManager", "updateFromLocal", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public RunnableC1265310ivG(EventMonitor eventMonitor) {
        this.d = eventMonitor;
        j.put(eventMonitor, this);
    }

    public final boolean LJFF(JSONObject jSONObject) throws JSONException {
        try {
            if (C1264610iu8.LIZ()) {
                Objects.toString(jSONObject);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.g = jCurrentTimeMillis;
            jSONObject.put("monitor_configure_refresh_time", jCurrentTimeMillis);
            FileUtils.LJIIIIZZ(LIZ(), jSONObject);
            LJI(jSONObject);
            LIZJ(jSONObject, false);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.con1.ConfigManager", "saveConfig", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJI(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (C1265410ivQ.LJII(jSONObject)) {
            return;
        }
        this.b = jSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("general")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("slardar_api_settings")) != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("fetch_setting");
            if (jSONObjectOptJSONObject3 != null) {
                this.c = jSONObjectOptJSONObject3.optLong("fetch_setting_interval", 1200L);
            }
            if (this.c < 600) {
                this.c = 600L;
            }
            if (C1264610iu8.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCurrentConfig:");
                sb.append(this.c);
                StringBuilderCache.release(sb);
            }
        }
    }

    public final void LIZJ(JSONObject jSONObject, boolean z) {
        this.f = true;
        List<InterfaceC1264400itn> list = this.h;
        if (list != null) {
            Iterator<InterfaceC1264400itn> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ(jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.con1.ConfigManager", "notifyListenerRefresh", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
