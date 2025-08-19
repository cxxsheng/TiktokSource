package X;

import Y.AConsumerS135S0100000_48;
import android.app.Application;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.unify.IUnifyApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig;
import com.ss.ugc.live.sdk.msg.unify.network.IUnifyWSClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DGV, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGV implements UnifyMessageConfig {
    public final String LIZ;
    public final C1408140mdd LIZIZ;
    public final C937370aOK LIZJ;
    public final C19867212hX LIZLLL;
    public final C1DGH LJ;

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final void LIZLLL() {
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final IUnifyWSClient LIZJ() {
        return this.LJ;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final InterfaceC19867912he LJ() {
        return this.LIZLLL;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final ILogger logger() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final IMonitor monitor() {
        return this.LIZJ;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Uri wsPrivateProtocolUri() {
        return Uri.parse("wss://webcast100-ws-frontier.amemv.com/webcast/im/push/union/");
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Uri LJI() {
        Uri uri = Uri.parse("wss://webcast100-ws-c.amemv.com/webcast/im/push/union/");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Uri LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(this.LIZ);
        sb.append(C1DL0.LIZ("union"));
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0aOK] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.12hX] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.076O] */
    public C1DGV() {
        Application applicationContext = C442650HHg.LIZ();
        this.LIZ = ((IMiddlewareHostNetwork) ServiceManager.LJIIJ(IMiddlewareHostNetwork.class)).getHostDomain();
        this.LIZIZ = new C1408140mdd();
        this.LIZJ = new IMonitor() { // from class: X.0aOK
            @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
            public final void monitorException(String message, Throwable th) {
                InterfaceC936960aNf interfaceC936960aNf;
                Intrinsics.checkNotNullParameter(message, "message");
                if (th != null && (interfaceC936960aNf = (InterfaceC936960aNf) C937400aON.LIZ(InterfaceC936960aNf.class)) != null) {
                    interfaceC936960aNf.ensureNotReachHere(th, message);
                }
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
            public final void monitor(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.LIVE_MESSAGE;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                LiveTracingMonitor.LJ(serviceName, eventModule, jSONObject, jSONObject2, jSONObject3);
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
            public final void monitorLatency(String serviceName, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
                JSONObject jSONObject4 = jSONObject3;
                JSONObject jSONObject5 = jSONObject2;
                JSONObject jSONObject6 = jSONObject;
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.LIVE_MESSAGE;
                if (jSONObject6 == null) {
                    jSONObject6 = new JSONObject();
                }
                if (jSONObject5 == null) {
                    jSONObject5 = new JSONObject();
                }
                if (jSONObject4 == null) {
                    jSONObject4 = new JSONObject();
                }
                LiveTracingMonitor.LJIIIZ(serviceName, eventModule, j, jSONObject6, jSONObject5, jSONObject4);
            }
        };
        this.LIZLLL = new InterfaceC19867912he() { // from class: X.12hX
            public final IUnifyApi LIZ = (IUnifyApi) LiveClient.get().getService(IUnifyApi.class);

            public final List<Header> LIZIZ(Map<String, String> map) {
                if (map == null) {
                    return new ArrayList();
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
                arrayList.add(new Header("x-tt-request-tag", "t=1"));
                return arrayList;
            }

            @Override // X.InterfaceC19867912he
            public final AbstractC1607270roo<C19867812hd, Exception> LIZ(C12Z6 request) {
                Object next;
                Intrinsics.checkNotNullParameter(request, "request");
                try {
                    TypedByteArray typedByteArray = new TypedByteArray(request.LJI, request.LIZ(), new String[0]);
                    HashMap map = new HashMap();
                    Map<String, String> map2 = request.LJII;
                    if (map2 != null) {
                        map.putAll(map2);
                    }
                    IUnifyApi iUnifyApi = this.LIZ;
                    String str = request.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str, "getUrl(...)");
                    List<Header> listLIZIZ = LIZIZ(request.LIZJ);
                    Map<String, String> map3 = request.LIZLLL;
                    if (map3 == null) {
                        map3 = new HashMap<>();
                    }
                    Response responseRaw = iUnifyApi.doPost(str, listLIZIZ, map3, typedByteArray).execute().raw();
                    if (responseRaw.isSuccessful()) {
                        TypedInput body = responseRaw.getBody();
                        Intrinsics.checkNotNull(body, "null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
                        byte[] bytes = ((TypedByteArray) body).getBytes();
                        List<Header> headers = responseRaw.getHeaders();
                        if (headers == null) {
                            headers = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                        for (Header header : headers) {
                            arrayList.add(new C1603020rhx(header.getName(), header.getValue()));
                        }
                        C19867712hc c19867712hc = new C19867712hc();
                        c19867712hc.LIZ.LIZ = responseRaw.getStatus();
                        String reason = responseRaw.getReason();
                        C19867812hd c19867812hd = c19867712hc.LIZ;
                        c19867812hd.LIZIZ = reason;
                        c19867812hd.LIZJ = arrayList;
                        c19867812hd.LIZLLL = bytes;
                        return new C1607250rom(c19867812hd);
                    }
                    List<Header> headers2 = responseRaw.getHeaders();
                    if (headers2 != null) {
                        Iterator<T> it = headers2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual("x-tt-logid", ((Header) next).getName())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Header header2 = (Header) next;
                        if (header2 != null) {
                            header2.getValue();
                        }
                    }
                    return C19865812hJ.LIZ(new Exception("response failed"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.uni12.uni18", "po", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("http post failed: ");
                    sb.append(e.getMessage());
                    C1DGN.LIZLLL(StringBuilderCache.release(sb));
                    return C19865812hJ.LIZ(new Exception("http exception"));
                }
            }
        };
        ?? r2 = new InterfaceC1144304Sw() { // from class: X.076O
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                String value;
                InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class);
                if (interfaceC1429040nBL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://");
                    sb.append(this.LIZ.LIZ);
                    Map<String, String> mapM2 = interfaceC1429040nBL.M2(StringBuilderCache.release(sb));
                    if (mapM2 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : mapM2.entrySet()) {
                            String key = entry.getKey();
                            if (key != null && key.length() != 0 && (value = entry.getValue()) != null && value.length() != 0) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap;
                    }
                }
                return new HashMap();
            }
        };
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        this.LJ = new C1DGH(applicationContext, r2);
        RxBus.LIZJ().LIZIZ(LiveLoginEvent.class).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 34), 9));
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Map<String, String> LIZIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IMiddleWareHostContext.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        HashMap map = new HashMap(((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getCommonParams());
        map.put("aid", String.valueOf(((IMiddleWareHostContext) iServiceLJIIJ).hostAppId()));
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        map.put("user_id", currentUserIdStr);
        map.put("live_id", String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).liveId()));
        return map;
    }
}
