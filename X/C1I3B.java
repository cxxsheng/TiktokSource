package X;

import O.O;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1I3B, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3B implements WeakHandler.IHandler {
    public static C1I3B n;
    public volatile LinkedHashMap<String, C1I3C> a;
    public final C1I38 c;
    public final String e;
    public final String f;
    public final String g;
    public boolean h;
    public CommonAlertDialog i;
    public NetworkUtils.NetworkType j;
    public final Object k;
    public final TokenCert l;

    /* renamed from: m, reason: collision with root package name */
    public String f5012m;
    public final LinkedHashMap<String, ArrayList<WeakReference<C1I34>>> b = new LinkedHashMap<>();
    public final HashMap<String, C1I3C> d = new HashMap<>();

    public static C1I3B LIZLLL() {
        if (n == null) {
            n = new C1I3B();
        }
        return n;
    }

    public final void LIZIZ() {
        String currentUserId = C1696306dq.LIZ().getCurrentUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkInitDB userId:");
        sb.append(currentUserId);
        sb.append(",lastCheckInitUid:");
        sb.append(this.f5012m);
        ALogger.e("DownloadManager", StringBuilderCache.release(sb));
        if (!this.f5012m.equals(currentUserId)) {
            this.a = null;
        }
        if (this.a != null) {
            return;
        }
        this.f5012m = currentUserId;
        synchronized (this.k) {
            if (this.a == null) {
                LinkedHashMap<String, C1I3C> linkedHashMap = new LinkedHashMap<>();
                List<C1I3C> listLIZJ = C1I3C.LIZJ();
                if (listLIZJ != null) {
                    ArrayList arrayList = (ArrayList) listLIZJ;
                    if (arrayList.size() != 0) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C1I3C c1i3c = (C1I3C) it.next();
                            C1I3S c1i3s = c1i3c.LJIILIIL;
                            if (c1i3s.LIZJ == 1) {
                                c1i3s.LIZJ = 2;
                            }
                            String strLJ = LJ(c1i3c.LIZ);
                            if (!TextUtils.isEmpty(strLJ) && new File(strLJ).exists()) {
                                linkedHashMap.put(c1i3c.LIZ, c1i3c);
                            } else {
                                C1I3C.LIZIZ("video_id=?", new String[]{c1i3c.LIZ});
                            }
                        }
                        this.a = linkedHashMap;
                    }
                }
                this.a = linkedHashMap;
            }
        }
    }

    public C1I3B() throws IOException {
        String str;
        new ArrayList();
        this.h = false;
        this.k = new Object();
        this.l = TokenCert.with("bpea-vs_download_network");
        String absolutePath = "";
        this.f5012m = "";
        Application applicationLIZ = C442650HHg.LIZ();
        if (!TextUtils.isEmpty(C1927707a4.LIZIZ) && System.currentTimeMillis() - C1927707a4.LIZ < 5000) {
            str = C1927707a4.LIZIZ;
        } else {
            try {
                C1927707a4.LIZ = System.currentTimeMillis();
                C1927707a4.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
                str = C1927707a4.LIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.rep2.ca.EnvironmentUtils", "safgext2sto2sta1", "java/lang/Throwable", ProfileManager.VERSION);
                str = "";
            }
        }
        if ("mounted".equals(str)) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationLIZ, null);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                if (!TextUtils.isEmpty(absolutePath)) {
                    File file = new File(absolutePath);
                    if (!file.exists()) {
                        try {
                            file.mkdirs();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.rep2.ca.EnvironmentUtils", "ensureDir", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }
            File file2 = new File(absolutePath);
            if (!file2.exists()) {
                if (file2.mkdirs()) {
                    try {
                        new File(file2, ".nomedia").createNewFile();
                        this.e = file2.getAbsolutePath();
                        new StringBuilder();
                        this.f = O.C(file2.getAbsolutePath(), "/vs_video_offline/");
                        new StringBuilder();
                        this.g = O.C(file2.getAbsolutePath(), "/vs_video_offline_covers/");
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ca.do.dow20", "goffdirfi", "java/io/IOException", ProfileManager.VERSION);
                    }
                }
            } else {
                this.e = file2.getAbsolutePath();
                new StringBuilder();
                this.f = O.C(file2.getAbsolutePath(), "/vs_video_offline/");
                new StringBuilder();
                this.g = O.C(file2.getAbsolutePath(), "/vs_video_offline_covers/");
            }
        }
        C1I38 c1i38 = new C1I38();
        this.c = c1i38;
        c1i38.LJ = new C1I33(this);
        this.j = NetworkUtils.LIZIZ(C442650HHg.LIZ(), this.l);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(C442650HHg.LIZ(), new BroadcastReceiver() { // from class: X.1I3D
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Intent intent) {
                    int i;
                    int i2;
                    Activity activity;
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground()) {
                        if (intent != null) {
                            if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                        } else {
                            return;
                        }
                    } else if (intent == null) {
                        return;
                    }
                    if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                        NetworkUtils.NetworkType networkTypeLIZIZ = NetworkUtils.LIZIZ(C442650HHg.LIZ(), this.LIZ.l);
                        final C1I3B c1i3b = this.LIZ;
                        if (c1i3b.j != networkTypeLIZIZ) {
                            if (c1i3b.a != null) {
                                if (NetworkUtils.LJ(C442650HHg.LIZ())) {
                                    if (NetworkUtils.LJFF(C442650HHg.LIZ())) {
                                        C1I3E c1i3e = new C1I3E(c1i3b);
                                        c1i3b.LIZIZ();
                                        c1i3e.run();
                                    } else if (c1i3b.h) {
                                        C1I3E c1i3e2 = new C1I3E(c1i3b);
                                        c1i3b.LIZIZ();
                                        c1i3e2.run();
                                    } else {
                                        Iterator it = ((LinkedHashMap) c1i3b.c.LIZIZ).entrySet().iterator();
                                        while (it.hasNext()) {
                                            C1I3A c1i3a = (C1I3A) ((Map.Entry) it.next()).getValue();
                                            if (c1i3a != null && ((i = c1i3a.e) == 1 || i == 3 || i == 6)) {
                                                c1i3b.LJII(true);
                                                Iterator it2 = ((LinkedHashMap) c1i3b.c.LIZIZ).entrySet().iterator();
                                                while (it2.hasNext()) {
                                                    C1I3A c1i3a2 = (C1I3A) ((Map.Entry) it2.next()).getValue();
                                                    if (c1i3a2 != null && ((i2 = c1i3a2.e) == 7 || i2 == 6)) {
                                                        WeakReference<Activity> weakReference = ActivityUtil.LIZIZ;
                                                        if (weakReference != null && (activity = weakReference.get()) != null && !activity.isFinishing()) {
                                                            CommonAlertDialog commonAlertDialog = c1i3b.i;
                                                            if (commonAlertDialog != null && commonAlertDialog.isShowing()) {
                                                                c1i3b.i.dismiss();
                                                            }
                                                            c1i3b.i = C1452990nny.LIZ(activity, new InterfaceC1818706xa() { // from class: X.1I3F
                                                                @Override // X.InterfaceC1818706xa
                                                                public final void LIZ(CommonAlertDialog commonAlertDialog2) {
                                                                    C1I38 c1i382 = c1i3b.c;
                                                                    Iterator it3 = ((LinkedHashMap) c1i382.LIZIZ).entrySet().iterator();
                                                                    while (it3.hasNext()) {
                                                                        C1I3A c1i3a3 = (C1I3A) ((Map.Entry) it3.next()).getValue();
                                                                        if (c1i3a3 != null) {
                                                                            int i3 = c1i3a3.e;
                                                                            if (i3 != 6 && i3 != 1) {
                                                                                if (i3 == 3) {
                                                                                    c1i3a3.LIZJ(2);
                                                                                    C1I35 c1i35 = c1i382.LJ;
                                                                                    if (c1i35 != null) {
                                                                                        ((C1I33) c1i35).LIZLLL(c1i3a3.LIZ());
                                                                                    }
                                                                                } else if (i3 == 7) {
                                                                                    c1i3a3.LIZJ(2);
                                                                                }
                                                                            } else {
                                                                                c1i3a3.LIZJ(2);
                                                                                C1I35 c1i352 = c1i382.LJ;
                                                                                if (c1i352 != null) {
                                                                                    ((C1I33) c1i352).LIZLLL(c1i3a3.LIZ());
                                                                                }
                                                                                if (c1i3a3.f != null) {
                                                                                    C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
                                                                                    Task task = c1i3a3.f;
                                                                                    if (task != null) {
                                                                                        RunnableC19850812et runnableC19850812etLIZLLL = c19849712eiLIZLLL.LIZLLL.LIZLLL(task);
                                                                                        if (runnableC19850812etLIZLLL != null) {
                                                                                            runnableC19850812etLIZLLL.LJIILIIL(3, null);
                                                                                        }
                                                                                    } else {
                                                                                        c19849712eiLIZLLL.getClass();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }, new InterfaceC1818706xa() { // from class: X.1I3P
                                                                @Override // X.InterfaceC1818706xa
                                                                public final void LIZ(CommonAlertDialog commonAlertDialog2) {
                                                                    C1I3B c1i3b2 = c1i3b;
                                                                    c1i3b2.getClass();
                                                                    C1I3E c1i3e3 = new C1I3E(c1i3b2);
                                                                    c1i3b2.LIZIZ();
                                                                    c1i3e3.run();
                                                                    c1i3b2.h = true;
                                                                }
                                                            });
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    c1i3b.LJII(false);
                                }
                            }
                            this.LIZ.j = networkTypeLIZIZ;
                        }
                    }
                }
            }, intentFilter);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.li.ch.rep2.ca.do.dow20", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("DownloadManager", th3);
        }
    }

    public final String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = this.f;
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final String LJ(String str) {
        String strLIZJ = LIZJ(str);
        if (TextUtils.isEmpty(strLIZJ)) {
            return null;
        }
        if (!C445650HSu.LIZLLL(strLIZJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZJ);
            sb.append(".temp");
            return StringBuilderCache.release(sb);
        }
        return strLIZJ;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        ArrayList arrayList;
        if (message.what == 110 && (arrayList = (ArrayList) message.obj) != null) {
            if (this.e == null) {
                if (arrayList.size() > 0) {
                    this.c.LIZ(arrayList, false);
                }
            } else {
                if (arrayList.size() <= 0) {
                    return;
                }
                this.c.LIZ(arrayList, true);
            }
        }
    }

    public final void LJII(boolean z) {
        C1I38 c1i38 = this.c;
        c1i38.LJFF = true;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) c1i38.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            C1I3A c1i3a = (C1I3A) ((Map.Entry) it.next()).getValue();
            if (c1i3a != null) {
                int i = c1i3a.e;
                if (i == 1) {
                    arrayList.add(c1i3a);
                } else if (i == 3) {
                    c1i3a.LIZJ(6);
                    C1I35 c1i35 = c1i38.LJ;
                    if (c1i35 != null) {
                        ((C1I33) c1i35).LIZ.LJFF(c1i3a.LIZ(), 12);
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1I3A c1i3a2 = (C1I3A) it2.next();
            c1i3a2.LIZJ(6);
            C1I35 c1i352 = c1i38.LJ;
            if (c1i352 != null) {
                ((C1I33) c1i352).LIZ.LJFF(c1i3a2.LIZ(), 12);
            }
            c1i38.LIZLLL[c1i3a2.a] = null;
            if (!c1i3a2.d) {
                C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
                Task task = c1i3a2.f;
                if (task != null) {
                    RunnableC19850812et runnableC19850812etLIZLLL = c19849712eiLIZLLL.LIZLLL.LIZLLL(task);
                    if (runnableC19850812etLIZLLL != null) {
                        if (z) {
                            runnableC19850812etLIZLLL.LJIILIIL(6, runnableC19850812etLIZLLL.LJ(30, null, null));
                        } else {
                            runnableC19850812etLIZLLL.LJIILIIL(6, runnableC19850812etLIZLLL.LJ(12, null, null));
                        }
                    }
                } else {
                    c19849712eiLIZLLL.getClass();
                }
            }
        }
    }

    public final void LJI(String str, C1I34 c1i34) {
        if (!TextUtils.isEmpty(str)) {
            ArrayList<WeakReference<C1I34>> arrayList = this.b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.b.put(str, arrayList);
            }
            Iterator<WeakReference<C1I34>> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().get() == c1i34) {
                    return;
                }
            }
            arrayList.add(new WeakReference<>(c1i34));
        }
    }

    public final void LJFF(String str, int i) {
        C1I3C c1i3c;
        if (this.a != null && (c1i3c = this.a.get(str)) != null) {
            C1I3S c1i3s = c1i3c.LJIILIIL;
            c1i3s.LIZLLL = i;
            c1i3s.LIZJ = 6;
            c1i3c.LJII();
            ArrayList<WeakReference<C1I34>> arrayList = this.b.get(str);
            if (arrayList != null) {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    C1I34 c1i34 = (C1I34) ((Reference) it.next()).get();
                    if (c1i34 != null) {
                        c1i34.LJ(c1i3c, i);
                    }
                }
            }
        }
    }

    public final void LIZ(C1I3C[] c1i3cArr, boolean z, C1I34 c1i34) {
        String valueStr;
        if (this.a != null && c1i3cArr != null) {
            ArrayList arrayList = new ArrayList();
            for (C1I3C c1i3c : c1i3cArr) {
                if (c1i3c != null && c1i3c.LIZ != null) {
                    if (this.a.containsKey(c1i3c.LIZ)) {
                        C1I3C c1i3c2 = this.a.get(c1i3c.LIZ);
                        VideoRef videoRef = c1i3c.LJIIIZ;
                        if (videoRef != null) {
                            c1i3c2.LJIIIZ = videoRef;
                        }
                        c1i3c = c1i3c2;
                    } else {
                        VideoRef videoRef2 = c1i3c.LJIIIZ;
                        if (videoRef2 != null) {
                            VideoInfo videoInfoLIZ = C0IP0.LIZ(videoRef2, c1i3c.LJII);
                            if (videoInfoLIZ == null) {
                                valueStr = null;
                            } else {
                                valueStr = videoInfoLIZ.getValueStr(5);
                            }
                            if (!TextUtils.isEmpty(valueStr)) {
                                c1i3c.LJIILIIL.LJFF = valueStr;
                            }
                        }
                        this.a.put(c1i3c.LIZ, c1i3c);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("video_id", c1i3c.LIZ);
                        contentValues.put(MiPushMessage.KEY_TITLE, c1i3c.LIZJ);
                        contentValues.put("download_size", Long.valueOf(c1i3c.LJIILIIL.LIZ));
                        contentValues.put("total_size", Long.valueOf(c1i3c.LJIILIIL.LIZIZ));
                        contentValues.put("time", Long.valueOf(c1i3c.LJIILIIL.LJ));
                        contentValues.put("state", Integer.valueOf(c1i3c.LJIILIIL.LIZJ));
                        contentValues.put("error_code", Integer.valueOf(c1i3c.LJIILIIL.LIZLLL));
                        contentValues.put("season_name", c1i3c.LIZLLL);
                        contentValues.put("season_id", c1i3c.LJ);
                        contentValues.put("cover_url", c1i3c.LJFF);
                        contentValues.put("definition", c1i3c.LJII);
                        contentValues.put("episode_id", Long.valueOf(c1i3c.LJIIJJI));
                        contentValues.put("video_key", c1i3c.LJIILIIL.LJFF);
                        contentValues.put("video_duration", Long.valueOf(c1i3c.LJI));
                        contentValues.put("current_period", c1i3c.LIZIZ);
                        contentValues.put("item_id", c1i3c.LJIIJ);
                        contentValues.put("style", Integer.valueOf(c1i3c.LJIIL));
                        contentValues.put("position", c1i3c.LJIILJJIL.position);
                        contentValues.put("vertical_url", c1i3c.LJFF().get(0));
                        contentValues.put("vertical_width", c1i3c.LJI().iconWidth);
                        contentValues.put("vertical_margin_l", c1i3c.LJI().landscapeMargin);
                        contentValues.put("vertical_margin_p", c1i3c.LJI().portraitMargin);
                        contentValues.put("horizontal_url", c1i3c.LIZLLL().get(0));
                        contentValues.put("horizontal_width", c1i3c.LJ().iconWidth);
                        contentValues.put("horizontal_margin_l", c1i3c.LJ().landscapeMargin);
                        contentValues.put("horizontal_margin_p", c1i3c.LJ().portraitMargin);
                        contentValues.put("episode_stage_type", Integer.valueOf(c1i3c.LJIILL));
                        contentValues.put("download_uid", c1i3c.LJIILLIIL);
                        if (C21693119oM.a.booleanValue()) {
                            ALogger.e("VSCacheSQLHelper", new RuntimeException("insert"));
                        }
                        try {
                            C21693119oM.b.getWritableDatabase().insert("VSVideoCache", null, contentValues);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.ca.mo.vsc1", "ins", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    if (c1i34 != null) {
                        ArrayList<WeakReference<C1I34>> arrayList2 = this.b.get(c1i3c.LIZ);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                            this.b.put(c1i3c.LIZ, arrayList2);
                        }
                        if (!arrayList2.contains(c1i34)) {
                            arrayList2.add(new WeakReference<>(c1i34));
                        }
                    }
                    arrayList.add(c1i3c);
                }
            }
            if (arrayList.size() > 0) {
                this.c.LIZ(arrayList, z);
            }
        }
    }
}
