package X;

import android.app.Application;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frankie.Frankie;
import com.bytedance.frankie.IFrankieConfig;
import com.bytedance.frankie.model.PatchFetchInfo;
import com.bytedance.frankie.provider.FrankieProvider;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.common.utils.ProcessUtils;
import com.bytedance.hotfix.runtime.Options;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331181G6v implements InterfaceC2331141G6r {
    public static volatile C2331181G6v LJII;
    public ExecutorService LIZ;
    public Application LIZIZ;
    public C1G87 LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public C1G7K LJI;

    public final ExecutorService LIZIZ() {
        if (this.LIZ == null) {
            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC2331141G6r
    public final void onChanged() {
        String str;
        Object[] objArr = new Object[1];
        if (this.LJ) {
            str = "main";
        } else {
            str = "sub";
        }
        objArr[0] = str;
        C20036013Kx.LIZIZ("PatchManager", String.format("patch changed in %s process", objArr));
        if (this.LJ) {
            FrankieProvider.notifySubProcess(this.LIZIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1G7M] */
    public final void LJFF() throws JSONException {
        if (this.LJ) {
            return;
        }
        try {
            LIZ(this.LIZIZ.getContentResolver(), C438770H2i.LIZ(this.LIZIZ), new ContentObserver() { // from class: X.1G7M
                public AsyncContext _async_context;

                @Override // android.database.ContentObserver
                public final void onChange(boolean z, Uri uri) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if (C2331181G6v.LJII == null) {
                            synchronized (C2331181G6v.class) {
                                if (C2331181G6v.LJII == null) {
                                    C2331181G6v.LJII = new C2331181G6v();
                                }
                            }
                        }
                        if (!C2331181G6v.LJII.LJ) {
                            C1G6V c1g6vLIZJ = C1G6V.LIZJ();
                            c1g6vLIZJ.LIZ();
                            c1g6vLIZJ.LIZLLL.LIZLLL(true);
                        }
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fra4.PatchUpdateManager", "registerObserverForSubProcess", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerContentObserver failed, current process name: ");
            sb.append(ProcessUtils.getCurrentProcessName(this.LIZIZ));
            C20036013Kx.LIZ.e("PatchManager", StringBuilderCache.release(sb));
        }
    }

    public final List<PatchFetchInfo> LIZJ(List<PatchFetchInfo> list) {
        ArrayList arrayList = new ArrayList();
        C1G6V c1g6vLIZJ = C1G6V.LIZJ();
        c1g6vLIZJ.LIZ();
        C2330991G6c c2330991G6c = c1g6vLIZJ.LIZLLL;
        c2330991G6c.LIZJ();
        ConcurrentHashMap<C2331051G6i, C2331001G6d> concurrentHashMap = c2330991G6c.LJII;
        for (PatchFetchInfo patchFetchInfo : list) {
            boolean z = false;
            if (TextUtils.equals(this.LIZLLL, patchFetchInfo.getHostAppVersion()) && !TextUtils.isEmpty(patchFetchInfo.getMd5()) && !TextUtils.isEmpty(patchFetchInfo.getUrl())) {
                Set<C2331051G6i> setKeySet = concurrentHashMap.keySet();
                if (concurrentHashMap.size() == 0) {
                    arrayList.add(patchFetchInfo);
                } else {
                    Iterator<C2331051G6i> it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (patchFetchInfo.equals(it.next())) {
                            z = true;
                        }
                    }
                    if (!z) {
                        arrayList.add(patchFetchInfo);
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LJ(List list) {
        boolean z;
        C1G6V c1g6vLIZJ = C1G6V.LIZJ();
        c1g6vLIZJ.LIZ();
        C2330991G6c c2330991G6c = c1g6vLIZJ.LIZLLL;
        c2330991G6c.LIZJ();
        Iterator<Map.Entry<C2331051G6i, C2331001G6d>> it = c2330991G6c.LJII.entrySet().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<C2331051G6i, C2331001G6d> next = it.next();
            C2331051G6i key = next.getKey();
            C2331001G6d value = next.getValue();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((PatchFetchInfo) it2.next()).equals(key)) {
                    z = true;
                }
            }
            if (!z) {
                value.LJI = true;
            }
        }
        C1G6V c1g6vLIZJ2 = C1G6V.LIZJ();
        c1g6vLIZJ2.LIZ();
        C2330991G6c c2330991G6c2 = c1g6vLIZJ2.LIZLLL;
        c2330991G6c2.getClass();
        synchronized (C2330991G6c.LJIILJJIL) {
            for (Map.Entry<C2331051G6i, C2331001G6d> entry : c2330991G6c2.LJII.entrySet()) {
                C2331001G6d value2 = entry.getValue();
                if (value2 != null && value2.LJI) {
                    c2330991G6c2.LIZLLL.LIZIZ().remove(entry.getKey());
                    z = true;
                }
            }
            if (z) {
                c2330991G6c2.LIZJ();
                c2330991G6c2.LJIIIZ();
                c2330991G6c2.LJI();
            }
        }
    }

    public final void LJI(JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1G7K c1g7k = this.LJI;
        C2331201G6x c2331201G6x = new C2331201G6x(this, jCurrentTimeMillis, jSONObject);
        c1g7k.getClass();
        try {
            int iLIZIZ = C1G6V.LIZJ().LIZIZ();
            if (iLIZIZ == -1) {
                IllegalAccessException illegalAccessException = new IllegalAccessException("wrong abi bits");
                C20036013Kx.LIZ("PatchManager", "query remote patch info failed", illegalAccessException);
                Event eventLIZJ = C1G7I.LIZJ(false);
                eventLIZJ.LIZLLL = jCurrentTimeMillis;
                eventLIZJ.LJII = illegalAccessException;
                eventLIZJ.LJIIIIZZ();
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("patch", new JSONArray());
            int i = 1;
            if ((c1g7k.LIZIZ.getApplicationInfo().flags & 2) == 0) {
                i = 0;
            }
            jSONObject2.put("debug", i);
            Uri.Builder builderBuildUpon = Uri.parse(Frankie.getInstance().getServerUrl()).buildUpon();
            builderBuildUpon.appendQueryParameter("hotfix_abi", String.valueOf(iLIZIZ));
            builderBuildUpon.appendQueryParameter("sdk_version", C2330971G6a.LIZ("2.2.9-alpha.19"));
            String strExecutePatchRequest = c1g7k.LIZ.executePatchRequest(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK, builderBuildUpon.toString(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).getBytes(), "application/json; charset=utf-8");
            C1G6V.LIZJ().LJFF(strExecutePatchRequest);
            c2331201G6x.LIZ(C1G7K.LIZ(strExecutePatchRequest));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fra4.RemotePatchFetcher", "queryRemotePatchInfo", "java/lang/Throwable", ProfileManager.VERSION);
            C20036013Kx.LIZ("PatchManager", "query remote patch info failed", th);
            long j = c2331201G6x.LIZ;
            Event eventLIZJ2 = C1G7I.LIZJ(false);
            eventLIZJ2.LIZLLL = j;
            eventLIZJ2.LJII = th;
            eventLIZJ2.LJIIIIZZ();
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, C1G7M c1g7m) {
        CallbackContextCarrier.captureAndSet(c1g7m);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, c1g7m};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1802863823);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, c1g7m);
    }

    public final synchronized void LIZLLL(Application application, IFrankieConfig iFrankieConfig, boolean z, String str, Options options) {
        if (this.LJFF) {
            return;
        }
        this.LJ = z;
        this.LIZIZ = application;
        this.LIZLLL = str;
        this.LIZJ = new C1G87(application);
        C1G6V.LIZJ().LIZLLL(this.LIZIZ, options, str, z);
        C1G6V c1g6vLIZJ = C1G6V.LIZJ();
        c1g6vLIZJ.LIZ();
        C2330991G6c c2330991G6c = c1g6vLIZJ.LIZLLL;
        if (c2330991G6c.LJI == null) {
            c2330991G6c.LJI = new ArrayList();
        }
        if (!((ArrayList) c2330991G6c.LJI).contains(this)) {
            ((ArrayList) c2330991G6c.LJI).add(this);
        }
        this.LJI = new C1G7K(this.LIZIZ, iFrankieConfig);
        if (!z) {
            LJFF();
        }
        this.LJFF = true;
    }
}
