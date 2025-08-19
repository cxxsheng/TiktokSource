package X;

import O.O;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.ILocalStorage;
import com.bytedance.ies.tools.prefetch.IMonitor;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchLogger;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.PrefetchProcessor;
import com.bytedance.ies.tools.prefetch.PrefetchRequest;
import com.bytedance.ies.tools.prefetch.ProcessListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158260g8b implements InterfaceC1157240g6x, InterfaceC1150110fvS {
    public volatile PrefetchProcessor a;
    public final C1157010g6a b;

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.ug.sdk.service.IUgService
    public final String name() {
        return "com.bytedance.ug.sdk.luckycat.container.prefetch.PrefetchManager";
    }

    public C1158260g8b() {
        QmiHandler.setName2(new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this), "PrefetchManager_<init>_mMainHandler");
        this.b = new C1157010g6a();
    }

    @Override // X.InterfaceC1157240g6x
    public final boolean isEnable() {
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        Object objLJIIJJI = luckyCatSettingsManger.LJIIJJI("prefetch_config");
        JSONObject jSONObject = null;
        if ((objLJIIJJI instanceof JSONObject) && objLJIIJJI != null) {
            Object objLJIIJJI2 = luckyCatSettingsManger.LJIIJJI("prefetch_config");
            if (objLJIIJJI2 instanceof JSONObject) {
                jSONObject = (JSONObject) objLJIIJJI2;
            }
            return jSONObject.optBoolean("global_enable_prefetch", true);
        }
        return false;
    }

    public final void LIZ() {
        if (this.a == null) {
            PrefetchProcessor.EnvConfigurator envConfiguratorInitWith = PrefetchProcessor.Companion.initWith("luckycat");
            envConfiguratorInitWith.setCacheCapacity(32);
            envConfiguratorInitWith.setDebug(LuckyCatConfigManager.getInstance().isDebug());
            envConfiguratorInitWith.setNetworkExecutor((INetworkExecutor) new C455840HnP());
            envConfiguratorInitWith.setWorkerExecutor((Executor) C436220Gwr.LIZ);
            envConfiguratorInitWith.setLocalStorage((ILocalStorage) new C1158470g8w());
            envConfiguratorInitWith.setConfigProvider((IConfigProvider) new C1158290g8e());
            envConfiguratorInitWith.setMonitor(new IMonitor() { // from class: X.0g8l
                @Override // com.bytedance.ies.tools.prefetch.IMonitor
                public final void onConfigLoaded(boolean z, String str) {
                }

                @Override // com.bytedance.ies.tools.prefetch.IMonitor
                public final void onDataFetched(PrefetchRequest prefetchRequest, long j, boolean z, PrefetchProcess.HitState hitState) {
                }
            });
            envConfiguratorInitWith.setLogger(new IPrefetchLogger() { // from class: X.0g8f
                @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
                public final void onLog(int i, String str) {
                    C1160410gC4.LIZ("PrefetchManager", str);
                }

                @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
                public final void onLog(int i, String str, Throwable th) {
                    C1160410gC4.LIZIZ("PrefetchManager", str);
                }
            });
            this.a = envConfiguratorInitWith.apply();
        }
    }

    @Override // X.InterfaceC1157240g6x
    public final void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            C1160410gC4.LIZJ("PrefetchManager", "try preFetch but pageUrl is empty");
            return;
        }
        if (this.a != null) {
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            Object objLJIIJJI = luckyCatSettingsManger.LJIIJJI("prefetch_config");
            JSONObject jSONObject = null;
            if (!(objLJIIJJI instanceof JSONObject) || objLJIIJJI == null) {
                return;
            }
            Object objLJIIJJI2 = luckyCatSettingsManger.LJIIJJI("prefetch_config");
            if (objLJIIJJI2 instanceof JSONObject) {
                jSONObject = (JSONObject) objLJIIJJI2;
            }
            if (!jSONObject.optBoolean("global_enable_prefetch", true)) {
                return;
            }
            InterfaceC1157170g6q interfaceC1157170g6q = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class);
            if (interfaceC1157170g6q != null) {
                interfaceC1157170g6q.clearPrefetchApiData();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preFetch url : ");
            sb.append(str);
            C1160410gC4.LIZJ("PrefetchManager", StringBuilderCache.release(sb));
            this.a.prefetch(str);
            return;
        }
        C1160410gC4.LIZJ("PrefetchManager", "try preFetch but not init");
    }

    @Override // X.InterfaceC1157240g6x
    public final void onGeckoUpdate(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGeckoUpdate v=");
        sb.append(jSONObject.opt("version"));
        sb.append(" group_name=");
        sb.append(jSONObject.opt("group_name"));
        sb.append(" access_key=");
        sb.append(jSONObject.opt("access_key"));
        C1160410gC4.LIZJ("PrefetchManager", StringBuilderCache.release(sb));
        PrefetchProcessor prefetchProcessor = this.a;
        if (prefetchProcessor != null) {
            prefetchProcessor.updateConfig(null);
        }
        C1155410g40.b.onGeckoUpdate(jSONObject);
    }

    @Override // X.InterfaceC1157240g6x
    public final void LJJIJIIJIL(JSONObject jSONObject, final C1158410g8q c1158410g8q) throws JSONException {
        IPrefetchResultListener.Stub stub = new IPrefetchResultListener.Stub() { // from class: X.0g8p
            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener.Stub, com.bytedance.ies.tools.prefetch.IPrefetchResultListener
            public final void onFailed(Throwable th) {
                this.LIZIZ.b.LIZIZ(this);
                InterfaceC1158460g8v interfaceC1158460g8v = c1158410g8q;
                if (interfaceC1158460g8v != null) {
                    interfaceC1158460g8v.onFailed(th);
                }
            }

            @Override // com.bytedance.ies.tools.prefetch.IPrefetchResultListener.Stub
            public final void LIZ(INetworkExecutor.HttpResponse httpResponse) {
                this.LIZIZ.b.LIZIZ(this);
                InterfaceC1158460g8v interfaceC1158460g8v = c1158410g8q;
                if (interfaceC1158460g8v == null) {
                    return;
                }
                if (httpResponse == null) {
                    interfaceC1158460g8v.LIZ(null);
                    return;
                }
                C1158450g8u c1158450g8u = new C1158450g8u();
                c1158450g8u.LIZ = httpResponse.getBodyString();
                c1158450g8u.LJ = httpResponse.getCached();
                c1158450g8u.LIZLLL = httpResponse.getExtra();
                c1158450g8u.LIZIZ = httpResponse.getHeaderMap();
                c1158450g8u.LIZJ = httpResponse.getStatusCode();
                c1158410g8q.LIZ(c1158450g8u);
            }
        };
        this.b.LIZ(stub);
        if (this.a != null) {
            try {
                String strOptString = jSONObject.optString("method", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("method: ");
                sb.append(strOptString);
                sb.append(", ignorePrefetch: ");
                sb.append(false);
                StringBuilderCache.release(sb);
                if (!FetchV3Method.METHOD_GET.equalsIgnoreCase(strOptString) && !"post".equalsIgnoreCase(strOptString)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strOptString);
                    sb2.append(" method not support");
                    stub.onFailed(new RuntimeException(StringBuilderCache.release(sb2)));
                    return;
                }
                jSONObject.put("needCommonParams", true);
                this.a.createMethodStub(stub).invoke(jSONObject);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.pre3.PrefetchManager", "fet", "java/lang/Exception", ProfileManager.VERSION);
                stub.onFailed(e);
                return;
            }
        }
        C1160410gC4.LIZJ("PrefetchManager", "try fetch but not init");
        stub.onFailed(new RuntimeException("not init"));
    }

    @Override // X.InterfaceC1157240g6x
    public final CopyOnWriteArrayList<JSONObject> LJJJJZI(String str, final InterfaceC1157210g6u interfaceC1157210g6u) throws JSONException {
        boolean z;
        CopyOnWriteArrayList<JSONObject> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C1160410gC4.LIZJ("PrefetchManager", "try getPreFetchApiDataList but not init");
            return copyOnWriteArrayList;
        }
        List<PrefetchProcess> cacheByScheme = this.a.getCacheByScheme(str);
        if (cacheByScheme != null && !cacheByScheme.isEmpty()) {
            for (final PrefetchProcess prefetchProcess : cacheByScheme) {
                if (prefetchProcess != null) {
                    INetworkExecutor.HttpResponse response = prefetchProcess.getResponse();
                    if (response != null && response.getBodyString() != null && !TextUtils.isEmpty(response.getBodyString())) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("request", prefetchProcess.getRequest().toJSONObject());
                            jSONObject.put("timestamp", prefetchProcess.getStartTimeStamp());
                            jSONObject.put("expires", prefetchProcess.getExpires());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("response_body is ");
                            sb.append(response.getBodyString());
                            C1160410gC4.LIZJ("PrefetchManager", StringBuilderCache.release(sb));
                            jSONObject.put("response_body", response.getBodyString());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("prefetchApiModel is ");
                            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            C1160410gC4.LIZJ("PrefetchManager", StringBuilderCache.release(sb2));
                            copyOnWriteArrayList.add(jSONObject);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.pre3.PrefetchManager", "getPreFetchApiDataList", "org/json/JSONException", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getPreFetchApiDataList, e is ");
                            sb3.append(e);
                            C1160410gC4.LIZ("PrefetchManager", StringBuilderCache.release(sb3));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else {
                        prefetchProcess.attachListener(new ProcessListener() { // from class: X.0g8c
                            @Override // com.bytedance.ies.tools.prefetch.ProcessListener
                            public final void onFailed(Throwable th) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("get asyncPrefetchApiModel error: ");
                                sb4.append(th.getMessage());
                                C1160410gC4.LIZJ("PrefetchManager", StringBuilderCache.release(sb4));
                            }

                            @Override // com.bytedance.ies.tools.prefetch.ProcessListener
                            public final void onSucceed(INetworkExecutor.HttpResponse httpResponse) throws JSONException {
                                String bodyString = httpResponse.getBodyString();
                                if (bodyString != null && !TextUtils.isEmpty(bodyString)) {
                                    try {
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("request", prefetchProcess.getRequest().toJSONObject());
                                        jSONObject2.put("timestamp", prefetchProcess.getStartTimeStamp());
                                        jSONObject2.put("expires", prefetchProcess.getExpires());
                                        jSONObject2.put("response_body", bodyString);
                                        C1160410gC4.LIZJ("PrefetchManager", O.C("asyncPrefetchApiModel: ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                                        InterfaceC1157170g6q interfaceC1157170g6q = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class);
                                        if (interfaceC1157170g6q != null) {
                                            interfaceC1157170g6q.addPrefetchApiData(jSONObject2, interfaceC1157210g6u);
                                        }
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.con.pre3.PrefetchManager$3", "onSucceed", "org/json/JSONException", ProfileManager.VERSION);
                                        C1160410gC4.LIZIZ("PrefetchManager", O.C("parse httpResponse error: ", e2.getMessage()));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }
                            }
                        });
                    }
                }
            }
        }
        return copyOnWriteArrayList;
    }
}
