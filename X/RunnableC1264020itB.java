package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.config.NetConfig;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.crash.upload.UploaderUrl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0itB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1264020itB implements Runnable {
    public static final RunnableC1264020itB e = new RunnableC1264020itB();
    public CallbackRunnable _d_p;
    public C8363038k a;
    public final LinkedList<C1264040itD> b = new LinkedList<>();
    public final LinkedList<C1264040itD> c = new LinkedList<>();
    public final ConcurrentHashMap<String, Integer> d = new ConcurrentHashMap<>();

    @Override // java.lang.Runnable
    public final void run() {
        LIZ();
        LIZJ();
        HandlerThreadC1252510iac.postDelayed(this, 30000L);
    }

    public final void LIZ() {
        ArrayList arrayList;
        if (!this.a.LIZ) {
            synchronized (this.b) {
                this.b.clear();
            }
            synchronized (this.c) {
                this.c.clear();
            }
            return;
        }
        synchronized (this.b) {
            if (this.b.size() > 0) {
                arrayList = new ArrayList();
                Iterator<C1264040itD> it = this.b.iterator();
                while (it.hasNext()) {
                    C1264040itD next = it.next();
                    C8363038k c8363038k = this.a;
                    String str = next.LIZ;
                    Set<String> set = c8363038k.LIZIZ;
                    if (set != null && set.contains(str)) {
                        if (C1264610iu8.LIZJ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(next.LIZ);
                            sb.append(" message:");
                            sb.append(next.LIZLLL);
                            sb.append(" is sample");
                            StringBuilderCache.release(sb);
                            C1264610iu8.LIZ();
                        }
                        arrayList.add(next);
                    } else if (C1264610iu8.LIZJ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(next.LIZ);
                        sb2.append(" message:");
                        sb2.append(next.LIZLLL);
                        sb2.append(" is not sample");
                        StringBuilderCache.release(sb2);
                        C1264610iu8.LIZ();
                    }
                }
                this.b.clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            synchronized (this.c) {
                this.c.addAll(arrayList);
            }
        }
        if (C1264610iu8.LIZJ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("report exception size:");
            sb3.append(this.c.size());
            StringBuilderCache.release(sb3);
            C1264610iu8.LIZ();
        }
    }

    public final void LIZJ() {
        HashSet hashSet;
        if (C1264610iu8.LIZJ) {
            C1264610iu8.LIZ();
        }
        synchronized (this.c) {
            if (this.c.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (!this.c.isEmpty() && i <= 30) {
                i++;
                arrayList.add(this.c.remove(0));
            }
            if (arrayList.size() == 0) {
                return;
            }
            int iMyPid = Process.myPid();
            Header headerCreateEventHeader = Header.createEventHeader(MonitorManager.getAppMonitor(), System.currentTimeMillis(), CrashType.ENSURE, iMyPid);
            try {
                if (C1264610iu8.LIZJ) {
                    hashSet = new HashSet();
                } else {
                    hashSet = null;
                }
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1264040itD c1264040itD = (C1264040itD) it.next();
                    JSONObject jSONObjectLIZ = c1264040itD.LIZ(headerCreateEventHeader);
                    if (hashSet != null) {
                        hashSet.add(c1264040itD.LIZ);
                    }
                    jSONArray.put(jSONObjectLIZ);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", jSONArray);
                JSONObject json = headerCreateEventHeader.getJson();
                jSONObject.put("header", json);
                if (C1264610iu8.LIZJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start upload:");
                    sb.append(hashSet);
                    StringBuilderCache.release(sb);
                    C1264610iu8.LIZ();
                }
                String strAppendUrlParamsByHeader = UploaderUrl.appendUrlParamsByHeader(NetConfig.getBizExceptionUploadUrl(), json);
                boolean zUploadEvent = CrashUploader.uploadEvent(strAppendUrlParamsByHeader, jSONObject);
                if (C1264610iu8.LIZJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("end upload:");
                    sb2.append(strAppendUrlParamsByHeader);
                    sb2.append(" ");
                    sb2.append(zUploadEvent);
                    StringBuilderCache.release(sb2);
                    C1264610iu8.LIZ();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.ev.BizExceptionManager", "up", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZIZ(String str, Throwable th, String str2, Map<String, String> map, Map<String, String> map2, boolean z) {
        if (!z) {
            Integer num = this.d.get(str);
            if (num == null) {
                this.d.put(str, 1);
            } else if (num.intValue() > 10) {
                return;
            } else {
                this.d.put(str, Integer.valueOf(num.intValue() + 1));
            }
        }
        C8363038k c8363038k = this.a;
        if (c8363038k == null) {
            synchronized (this.b) {
                if (this.b.size() >= 90) {
                    this.b.removeFirst();
                }
                this.b.add(new C1264040itD(str, th, str2, ThreadMethodProxy.currentThread().getName(), map, map2));
            }
            if (C1264610iu8.LIZJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("config is not fetch:logType:");
                sb.append(str);
                sb.append(" message:");
                sb.append(str2);
                StringBuilderCache.release(sb);
                C1264610iu8.LIZ();
                return;
            }
            return;
        }
        if (!c8363038k.LIZ) {
            if (C1264610iu8.LIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enable_upload is not enable:");
                sb2.append(str);
                sb2.append(" message:");
                sb2.append(str2);
                StringBuilderCache.release(sb2);
                C1264610iu8.LIZ();
                return;
            }
            return;
        }
        Set<String> set = c8363038k.LIZIZ;
        if (set != null && set.contains(str)) {
            if (C1264610iu8.LIZJ) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(" message:");
                sb3.append(str2);
                sb3.append(" is sample");
                StringBuilderCache.release(sb3);
                C1264610iu8.LIZ();
            }
            LIZ();
            synchronized (this.c) {
                this.c.add(new C1264040itD(str, th, str2, ThreadMethodProxy.currentThread().getName(), map, map2));
            }
            synchronized (this.c) {
                if (this.c.size() >= 30) {
                    HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZJ();
                        }
                    });
                }
            }
            return;
        }
        if (C1264610iu8.LIZJ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(" message:");
            sb4.append(str2);
            sb4.append(" is not sample");
            StringBuilderCache.release(sb4);
            C1264610iu8.LIZ();
        }
    }
}
