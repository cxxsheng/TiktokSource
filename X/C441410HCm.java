package X;

import O.O;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.proxy.ActivityThreadHooker;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441410HCm {
    public static volatile C441410HCm LJFF;
    public final C441420HCn LIZ;
    public final Application LIZIZ;
    public final boolean LIZJ;
    public C0HD0 LIZLLL;
    public final TransmitHandler LJ;

    public final C0HD0 LIZ() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new C0HD0(this.LIZIZ, this.LIZ);
        }
        return this.LIZLLL;
    }

    public final void LIZJ() {
        if (C441500HCv.b == null) {
            synchronized (C441500HCv.class) {
                if (C441500HCv.b == null) {
                    C441500HCv.b = new C441500HCv();
                }
            }
        }
        C441500HCv c441500HCv = C441500HCv.b;
        c441500HCv.a = LIZ();
        ActivityThreadHooker.getInstance().addMethodInvokeProxy(c441500HCv);
    }

    public final List<C441370HCi> LIZIZ() {
        ArrayList arrayList;
        C441360HCh c441360HChLIZIZ = C441360HCh.LIZIZ(this.LIZIZ);
        int i = C441470HCs.LIZ(this.LIZIZ).LIZIZ().LIZJ;
        synchronized (c441360HChLIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            String[] strArr = {String.valueOf(0L)};
            arrayList = new ArrayList();
            Cursor cursorQuery = null;
            try {
                cursorQuery = c441360HChLIZIZ.LIZ.query("process_start_info", C441360HCh.LIZIZ, "_id > ? ", strArr, null, null, "_id ASC", strRelease);
                while (cursorQuery.moveToNext()) {
                    C441370HCi c441370HCi = new C441370HCi();
                    c441370HCi.LIZ = cursorQuery.getLong(0);
                    c441370HCi.LIZIZ = cursorQuery.getString(1);
                    c441370HCi.LIZJ = cursorQuery.getLong(2);
                    arrayList.add(c441370HCi);
                }
            } finally {
                try {
                    return arrayList;
                } finally {
                }
            }
        }
        return arrayList;
    }

    public final void LJ() {
        boolean z = C441470HCs.LIZ(this.LIZIZ).LIZIZ().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMonitorDataInternal,isMonitorAliveEnable is  ");
        sb.append(z);
        C0HZA.LIZIZ("AliveMonitorManager", StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        long jLongValue = Long.valueOf(C441470HCs.LIZ(this.LIZIZ).LIZ.LIZLLL("last_send_monitor_live_data_time", 0L)).longValue();
        C441470HCs c441470HCsLIZ = C441470HCs.LIZ(this.LIZIZ);
        int iLIZJ = c441470HCsLIZ.LIZ.LIZJ("send_monitor_live_data_interval_second", c441470HCsLIZ.LIZIZ().LIZLLL);
        long jLJFF = ToolUtils.LJFF();
        if ((jLJFF - jLongValue) / 1000 < iLIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendMonitorDataInternal,do nothing because frequency, lastSendTime is ");
            sb2.append(jLongValue);
            sb2.append(" currentTimeMillis is ");
            sb2.append(jLJFF);
            sb2.append(" sendInterval is ");
            sb2.append(iLIZJ);
            C0HZA.LIZIZ("AliveMonitorManager", StringBuilderCache.release(sb2));
            return;
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HCf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String str2;
                try {
                    List<C441370HCi> listLIZIZ = this.a.LIZIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("run: processStartDbInfos = ");
                    sb3.append(listLIZIZ);
                    C0HZA.LJ("AliveMonitorManager", StringBuilderCache.release(sb3));
                    ArrayList arrayList = (ArrayList) listLIZIZ;
                    if (arrayList.size() <= 1) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("not request because processStartDbInfos.size() is  ");
                        sb4.append(arrayList.size());
                        C0HZA.LIZIZ("AliveMonitorManager", StringBuilderCache.release(sb4));
                        return;
                    }
                    JSONArray jSONArray = new JSONArray();
                    if (arrayList.size() > 1) {
                        for (int i = 0; i < arrayList.size() - 1; i++) {
                            C441370HCi c441370HCi = (C441370HCi) arrayList.get(i);
                            JSONObject jSONObject = new JSONObject(c441370HCi.LIZIZ);
                            jSONObject.put("end_time", c441370HCi.LIZJ);
                            jSONArray.put(jSONObject);
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("launches", jSONArray);
                    try {
                        this.a.LJFF(jSONObject2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.ali19.mon.AliveMonitorManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HZA.LIZJ("AliveMonitorManager", th.getMessage(), th);
                    }
                    C0HZA.LJ("AliveMonitorManager", "run: jsonObject = " + jSONObject2);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new Pair("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                    String str3 = C441350HCg.LIZ;
                    Map<String, String> httpCommonParams = C0HAB.LIZ().getHttpCommonParams();
                    Application application = this.a.LIZIZ;
                    if (ToolUtils.LJIL(application, application.getPackageName())) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    httpCommonParams.put("invoke_mode", str);
                    if (!PushServiceManager.get().getPullExternalService().isUseNewOnlineLocalPushApi()) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    httpCommonParams.put("disable_local_push", str2);
                    if (C0HZA.LIZ) {
                        httpCommonParams.put("debug_mode", "true");
                        httpCommonParams.put("invoke_mode", ProfileManager.VERSION);
                    }
                    C441470HCs.LIZ(this.a.LIZIZ).getClass();
                    httpCommonParams.put("local_push", "0");
                    String strLIZJ = ToolUtils.LIZJ(str3, httpCommonParams);
                    NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                    reqContext.addCommonParams = false;
                    String strPost = PushNetworkClient.getDefault().post(strLIZJ, arrayList2, ToolUtils.LIZ(null), reqContext);
                    if (C0HZA.LIZ) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("doInBackground: response = ");
                        sb5.append(strPost);
                        C0HZA.LIZIZ("AliveMonitorManager", StringBuilderCache.release(sb5));
                    }
                    if (!StringUtils.isEmpty(strPost)) {
                        C441470HCs c441470HCsLIZ2 = C441470HCs.LIZ(this.a.LIZIZ);
                        long jLJFF2 = ToolUtils.LJFF();
                        C441100HBh c441100HBhLIZ = c441470HCsLIZ2.LIZ.LIZ();
                        c441100HBhLIZ.LIZJ(jLJFF2, "last_send_monitor_live_data_time");
                        c441100HBhLIZ.LIZ();
                        try {
                            JSONObject jSONObject3 = new JSONObject(strPost);
                            if (jSONObject3.optInt("code", -1) == 0) {
                                if (arrayList.size() > 1) {
                                    for (int i2 = 0; i2 < arrayList.size() - 1; i2++) {
                                        C441360HCh.LIZIZ(this.a.LIZIZ).LIZ(((C441370HCi) arrayList.get(i2)).LIZ);
                                    }
                                }
                                int iOptInt = jSONObject3.optInt("next_interval");
                                if (iOptInt > 0) {
                                    C441100HBh c441100HBhLIZ2 = C441470HCs.LIZ(this.a.LIZIZ).LIZ.LIZ();
                                    c441100HBhLIZ2.LIZIZ.put("send_monitor_live_data_interval_second", Integer.valueOf(iOptInt));
                                    c441100HBhLIZ2.LIZ();
                                }
                                C440950HAs.LIZ(this.a.LIZIZ, jSONObject3);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.ali19.mon.AliveMonitorManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.ali19.mon.AliveMonitorManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
        });
    }

    public static C441410HCm LIZLLL(Context context) {
        if (LJFF == null) {
            synchronized (C441410HCm.class) {
                if (LJFF == null) {
                    LJFF = new C441410HCm(context);
                }
            }
        }
        return LJFF;
    }

    public C441410HCm(Context context) {
        boolean z;
        C443580HKv c443580HKv = new C443580HKv();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AliveMonitorManager_<init>_mHandler");
        this.LJ = transmitHandler;
        if (context instanceof Application) {
            this.LIZIZ = (Application) context;
        } else {
            this.LIZIZ = (Application) context.getApplicationContext();
        }
        Application application = this.LIZIZ;
        try {
            if (c443580HKv.LIZ) {
                z = c443580HKv.LIZIZ;
            } else {
                c443580HKv.LIZ = true;
                File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application), "process.lock");
                if (file.isDirectory()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                if (!file.exists()) {
                    file.createNewFile();
                }
                c443580HKv.LIZIZ = c443580HKv.LIZ(file);
                if (C0HZA.LIZ) {
                    Boolean boolValueOf = Boolean.valueOf(c443580HKv.LIZIZ);
                    String curProcessNameWithCache = ProcessNameLancet.getCurProcessNameWithCache();
                    C0HZA.LIZIZ("ExclusiveFileLock", O.C("isFirstLockFile: sIsFirst = ", boolValueOf, "  process = ", TextUtils.isEmpty(curProcessNameWithCache) ? ToolUtils.LJIIIIZZ(application) : curProcessNameWithCache, file.getPath()));
                }
                z = c443580HKv.LIZIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ExclusiveFileLock", "isFirstLockFile", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            z = false;
            c443580HKv.LIZIZ = false;
        }
        this.LIZJ = z;
        C441420HCn c441420HCn = new C441420HCn(this.LIZIZ, z);
        this.LIZ = c441420HCn;
        if (z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c441420HCn.LIZJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ali19.mon.tr.ActivityAliveTracker", "doDeleteActivityLockFile", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Application application2 = c441420HCn.LIZ;
        C441540HCz c441540HCz = new C441540HCz(c441420HCn, application2);
        c441420HCn.LIZIZ = c441540HCz;
        application2.registerActivityLifecycleCallbacks(c441540HCz);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1 A[Catch: Exception -> 0x00db, TryCatch #0 {Exception -> 0x00db, blocks: (B:24:0x0053, B:28:0x0067, B:30:0x006b, B:32:0x0071, B:34:0x0077, B:36:0x007d, B:38:0x008f, B:40:0x0093, B:42:0x0099, B:44:0x009f, B:46:0x00a5, B:52:0x00c1, B:54:0x00c5, B:51:0x00b5, B:26:0x005b), top: B:79:0x0053, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(org.json.JSONObject r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441410HCm.LJFF(org.json.JSONObject):void");
    }
}
