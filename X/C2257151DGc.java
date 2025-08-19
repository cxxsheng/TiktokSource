package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.MonitorEvent;
import com.bytedance.ug.sdk.luckydog.api.network.CommonApi;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.link.LongLinkManager;
import com.bytedance.ug.sdk.luckydog.link.pb.WebcastFireworkMultiMessage;
import com.bytedance.ug.sdk.luckydog.link.pb.WebcastJackfruitMessage;
import com.bytedance.ug.sdk.luckydog.link.pb.WebcastMangoMatchResultMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257151DGc implements C1DHL {
    public final Context LIZJ;
    public final C19867412hZ LJI;
    public final C2257141DGb LJII;
    public final C1413950mn0 LJIIIIZZ;
    public final C2257181DGf LJIIIZ;
    public final C2257161DGd LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;
    public final HashMap<String, String> LIZ = new HashMap<>();
    public final C2258361DKt LIZIZ = new C1DGR() { // from class: X.1DKt
        @Override // X.C1DGR
        public final IMessage decode(SdkMessage sdkMessage) {
            ByteString byteString;
            ByteString byteString2;
            ByteString byteString3;
            ByteString byteString4;
            String strUtf8 = null;
            if (!TextUtils.isEmpty(sdkMessage.method) && (byteString = sdkMessage.payload) != null) {
                byte[] payloadByteArray = byteString.toByteArray();
                Intrinsics.checkExpressionValueIsNotNull(payloadByteArray, "payloadByteArray");
                if (payloadByteArray.length == 0) {
                    LuckyDogLogger.i("long_link_MessageDecoder", "decode() 消息内容为空，return null");
                    return null;
                }
                String str = "";
                if (!Intrinsics.areEqual("WebcastJackfruitMessage", sdkMessage.method) && !Intrinsics.areEqual("WebcastOpenJackfruitMessage", sdkMessage.method)) {
                    if (Intrinsics.areEqual("WebcastFireworkMultiMessage", sdkMessage.method)) {
                        WebcastFireworkMultiMessage webcastFireworkMultiMessageDecode = WebcastFireworkMultiMessage.ADAPTER.decode(payloadByteArray);
                        if (webcastFireworkMultiMessageDecode != null && (byteString4 = webcastFireworkMultiMessageDecode.bizMsg) != null) {
                            strUtf8 = byteString4.utf8();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("decode() 收到firework有效消息: ");
                        sb.append(strUtf8);
                        LuckyDogLogger.i("long_link_MessageDecoder", StringBuilderCache.release(sb));
                        if (strUtf8 != null) {
                            str = strUtf8;
                        }
                        return new C155O(sdkMessage, str);
                    }
                    if (!Intrinsics.areEqual("WebcastMangoMatchResultMessage", sdkMessage.method)) {
                        return null;
                    }
                    WebcastMangoMatchResultMessage webcastMangoMatchResultMessageDecode = WebcastMangoMatchResultMessage.ADAPTER.decode(payloadByteArray);
                    if (webcastMangoMatchResultMessageDecode != null && (byteString3 = webcastMangoMatchResultMessageDecode.bizMsg) != null) {
                        strUtf8 = byteString3.utf8();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("decode() 收到mango有效消息: ");
                    sb2.append(strUtf8);
                    LuckyDogLogger.i("long_link_MessageDecoder", StringBuilderCache.release(sb2));
                    if (strUtf8 != null) {
                        str = strUtf8;
                    }
                    return new C155O(sdkMessage, str);
                }
                WebcastJackfruitMessage webcastJackfruitMessageDecode = WebcastJackfruitMessage.ADAPTER.decode(payloadByteArray);
                if (webcastJackfruitMessageDecode != null && (byteString2 = webcastJackfruitMessageDecode.bizMsg) != null) {
                    strUtf8 = byteString2.utf8();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("decode() 收到jackfruit有效消息: ");
                sb3.append(strUtf8);
                LuckyDogLogger.i("long_link_MessageDecoder", StringBuilderCache.release(sb3));
                if (strUtf8 != null) {
                    str = strUtf8;
                }
                return new C155O(sdkMessage, str);
            }
            LuckyDogLogger.i("long_link_MessageDecoder", "decode() payload为空，或者method为空");
            return null;
        }
    };
    public final C2257171DGe LIZLLL = new C2257171DGe();
    public final C154D LJ = new ILogger() { // from class: X.154D
        @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
        public final boolean supportDebugInfo() {
            return LuckyDogApiConfigManager.INSTANCE.isDebug();
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
        public final void log(String str, String str2) {
            if (str != null && str2 != null) {
                LuckyDogLogger.i(str, str2);
            }
        }
    };
    public final C1158870g9a LJFF = new IMonitor() { // from class: X.0g9a
        @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
        public final void monitorException(String str, Throwable th) {
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
        public final void monitor(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
            JSONObject jSONObject4 = jSONObject;
            JSONObject jSONObject5 = jSONObject2;
            JSONObject jSONObject6 = jSONObject3;
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            if (jSONObject5 == null) {
                jSONObject5 = new JSONObject();
            }
            if (jSONObject6 == null) {
                jSONObject6 = new JSONObject();
            }
            LIZ(str, -1L, jSONObject4, jSONObject5, jSONObject6);
        }

        @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
        public final void monitorLatency(String str, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
            JSONObject jSONObject4 = jSONObject;
            JSONObject jSONObject5 = jSONObject2;
            JSONObject jSONObject6 = jSONObject3;
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            if (jSONObject5 == null) {
                jSONObject5 = new JSONObject();
            }
            if (jSONObject6 == null) {
                jSONObject6 = new JSONObject();
            }
            LIZ(str, j, jSONObject4, jSONObject5, jSONObject6);
        }

        public static void LIZ(String str, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
            if (j >= 0) {
                try {
                    jSONObject2.put("latency", j);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.lin.con1.dep.MessageMonitor", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.i("long_link_MessageMonitor", e.getMessage());
                }
            }
            MonitorEvent monitorEvent = new MonitorEvent();
            monitorEvent.setServiceName(str);
            monitorEvent.setCategory(jSONObject);
            monitorEvent.setMetric(jSONObject2);
            monitorEvent.setLogExtra(jSONObject3);
            LuckyDogApiConfigManager.INSTANCE.onMonitorEvent(monitorEvent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doMonitorEvent,monitorEvent.serviceName = ");
            sb.append(monitorEvent.getServiceName());
            sb.append(", monitorEvent.category = ");
            sb.append(monitorEvent.getCategory());
            sb.append(", monitorEvent.metric = ");
            sb.append(monitorEvent.getMetric());
            sb.append(", monitorEvent.logExtra = ");
            sb.append(monitorEvent.getLogExtra());
            LuckyDogLogger.i("long_link_MessageMonitor", StringBuilderCache.release(sb));
        }
    };

    @Override // X.C1DHL
    public final C1DI3 LIZ() {
        return this.LJII;
    }

    @Override // X.C1DHL
    public final InterfaceC2257411DHc LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.C1DHL
    public final C1DHK LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C1DHL
    public final C1DHU LJFF() {
        return this.LJIIJ;
    }

    @Override // X.C1DHL
    public final C1DHZ LJI() {
        return this.LJIIIZ;
    }

    @Override // X.C1DHL
    public final ILogger getLogger() {
        return this.LJ;
    }

    @Override // X.C1DHL
    public final IMonitor getMonitor() {
        return this.LJFF;
    }

    @Override // X.C1DHL
    public final long getRoomId() {
        return this.LJIIJJI;
    }

    @Override // X.C1DHL
    public final List<C1DHP<?>> LJII() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1DKt] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.1DGf] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1DGd] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.154D] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0g9a] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1DGb] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0mn0] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.12hZ] */
    public C2257151DGc(Context context, long j, long j2, String str, String str2, int i) {
        this.LJIIJJI = j;
        this.LJIIL = j2;
        this.LJIILIIL = str;
        this.LJIILJJIL = str2;
        this.LJIILL = i;
        this.LIZJ = context.getApplicationContext();
        final ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 43);
        final ALambdaS879S0100000_48 aLambdaS879S0100000_482 = new ALambdaS879S0100000_48(this, 44);
        this.LJI = new InterfaceC19868012hf(aLambdaS879S0100000_48, aLambdaS879S0100000_482) { // from class: X.12hZ
            public final Function0<Long> LIZ;
            public final Function0<String> LIZIZ;

            public final List<Header> LIZLLL(Map<String, String> map) {
                if (map != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        arrayList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                    return arrayList;
                }
                return new ArrayList();
            }

            public final String LJ(Response response) {
                Object next;
                String value;
                List<Header> headers = response.getHeaders();
                if (headers != null) {
                    Iterator<T> it = headers.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Header it2 = (Header) next;
                            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                            if (Intrinsics.areEqual("x-tt-logid", it2.getName())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Header header = (Header) next;
                    if (header != null && (value = header.getValue()) != null) {
                        return value;
                    }
                    return "";
                }
                return "";
            }

            @Override // X.InterfaceC19868012hf
            public final AbstractC1607270roo<C19867812hd, Exception> LIZ(C12Z6 c12z6) {
                try {
                    Map<String, String> map = c12z6.LJII;
                    Intrinsics.checkExpressionValueIsNotNull(map, "request.fieldMap");
                    map.put("room_id", String.valueOf(this.LIZ.invoke().longValue()));
                    Map<String, String> map2 = c12z6.LJII;
                    Intrinsics.checkExpressionValueIsNotNull(map2, "request.fieldMap");
                    map2.put("room_tag", this.LIZIZ.invoke());
                    try {
                        Response response = NetworkWrapper.LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(c12z6.LIZIZ, LIZLLL(c12z6.LIZJ), c12z6.LIZLLL, new TypedByteArray(c12z6.LJI, c12z6.LIZ(), new String[0])), c12z6.LIZIZ).raw();
                        Intrinsics.checkExpressionValueIsNotNull(response, "response");
                        if (response.isSuccessful()) {
                            TypedInput body = response.getBody();
                            if (body != null) {
                                byte[] bytes = ((TypedByteArray) body).getBytes();
                                List<Header> headers = response.getHeaders();
                                if (headers == null) {
                                    headers = CollectionsKt__CollectionsKt.emptyList();
                                }
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                                for (Header it : headers) {
                                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                    arrayList.add(new C1603020rhx(it.getName(), it.getValue()));
                                }
                                C19867712hc c19867712hc = new C19867712hc();
                                c19867712hc.LIZ.LIZ = response.getStatus();
                                String reason = response.getReason();
                                C19867812hd c19867812hd = c19867712hc.LIZ;
                                c19867812hd.LIZIZ = reason;
                                c19867812hd.LIZJ = arrayList;
                                c19867812hd.LIZLLL = bytes;
                                return new C1607250rom(c19867812hd);
                            }
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
                        }
                        String strLJ = LJ(response);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("http post response failed, logId = ");
                        sb.append(strLJ);
                        LuckyDogLogger.i("long_link_MessageHttpClient", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("response failed logId = ");
                        sb2.append(strLJ);
                        return C19865812hJ.LIZ(new Exception(StringBuilderCache.release(sb2)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.con1.dep.mes51", "exemepo", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("http post failed: ");
                        sb3.append(th.getMessage());
                        LuckyDogLogger.i("long_link_MessageHttpClient", StringBuilderCache.release(sb3));
                        return C19865812hJ.LIZ(new Exception("http exception"));
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.lin.con1.dep.mes51", "exemepo", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("参数构造错误：");
                    sb4.append(th2.getLocalizedMessage());
                    LuckyDogLogger.i("long_link_MessageHttpClient", StringBuilderCache.release(sb4));
                    return C19865812hJ.LIZ(new Exception("参数构造错误"));
                }
            }

            {
                this.LIZ = aLambdaS879S0100000_48;
                this.LIZIZ = aLambdaS879S0100000_482;
                new OkHttpClient();
            }

            @Override // X.InterfaceC19868012hf
            public final void LIZIZ(C12Z6 c12z6, C1DJ8 c1dj8) {
                AbstractC1607270roo<C19867812hd, ? extends Exception> abstractC1607270rooLIZ;
                try {
                    Response response = NetworkWrapper.LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForGet(c12z6.LIZIZ, LIZLLL(c12z6.LIZJ), c12z6.LIZLLL, new TypedByteArray(c12z6.LJI, c12z6.LIZ(), new String[0])), c12z6.LIZIZ).raw();
                    Intrinsics.checkExpressionValueIsNotNull(response, "response");
                    if (response.isSuccessful()) {
                        TypedInput body = response.getBody();
                        if (body != null) {
                            byte[] bytes = ((TypedByteArray) body).getBytes();
                            List<Header> headers = response.getHeaders();
                            if (headers == null) {
                                headers = CollectionsKt__CollectionsKt.emptyList();
                            }
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                            for (Header it : headers) {
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                arrayList.add(new C1603020rhx(it.getName(), it.getValue()));
                            }
                            C19867712hc c19867712hc = new C19867712hc();
                            c19867712hc.LIZ.LIZ = response.getStatus();
                            String reason = response.getReason();
                            C19867812hd c19867812hd = c19867712hc.LIZ;
                            c19867812hd.LIZIZ = reason;
                            c19867812hd.LIZJ = arrayList;
                            c19867812hd.LIZLLL = bytes;
                            abstractC1607270rooLIZ = new C1607250rom<>(c19867812hd);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
                        }
                    } else {
                        String strLJ = LJ(response);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("response failed logId = ");
                        sb.append(strLJ);
                        abstractC1607270rooLIZ = C19865812hJ.LIZ(new Exception(StringBuilderCache.release(sb)));
                    }
                    c1dj8.LIZ(abstractC1607270rooLIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.con1.dep.mes51", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    c1dj8.LIZ(C19865812hJ.LIZ(new Exception(th)));
                }
            }

            @Override // X.InterfaceC19868012hf
            public final void LIZJ(C12Z6 c12z6, InterfaceC1626610sK0 interfaceC1626610sK0) {
                AbstractC1607270roo<C19867812hd, ? extends Exception> abstractC1607270rooLIZ;
                try {
                    Response response = NetworkWrapper.LIZIZ(((CommonApi) NetUtil.LIZ(CommonApi.class)).getDataForPost(c12z6.LIZIZ, LIZLLL(c12z6.LIZJ), c12z6.LIZLLL, new TypedByteArray(c12z6.LJI, c12z6.LIZ(), new String[0])), c12z6.LIZIZ).raw();
                    Intrinsics.checkExpressionValueIsNotNull(response, "response");
                    if (response.isSuccessful()) {
                        TypedInput body = response.getBody();
                        if (body != null) {
                            byte[] bytes = ((TypedByteArray) body).getBytes();
                            List<Header> headers = response.getHeaders();
                            if (headers == null) {
                                headers = CollectionsKt__CollectionsKt.emptyList();
                            }
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                            for (Header it : headers) {
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                arrayList.add(new C1603020rhx(it.getName(), it.getValue()));
                            }
                            C19867712hc c19867712hc = new C19867712hc();
                            c19867712hc.LIZ.LIZ = response.getStatus();
                            String reason = response.getReason();
                            C19867812hd c19867812hd = c19867712hc.LIZ;
                            c19867812hd.LIZIZ = reason;
                            c19867812hd.LIZJ = arrayList;
                            c19867812hd.LIZLLL = bytes;
                            abstractC1607270rooLIZ = new C1607250rom<>(c19867812hd);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
                        }
                    } else {
                        String strLJ = LJ(response);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("response failed logId = ");
                        sb.append(strLJ);
                        abstractC1607270rooLIZ = C19865812hJ.LIZ(new Exception(StringBuilderCache.release(sb)));
                    }
                    interfaceC1626610sK0.LIZ(abstractC1607270rooLIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.con1.dep.mes51", "po", "java/lang/Throwable", ProfileManager.VERSION);
                    interfaceC1626610sK0.LIZ(C19865812hJ.LIZ(new Exception(th)));
                }
            }
        };
        this.LJII = new C1DI3() { // from class: X.1DGb
            @Override // X.C1DI3
            public final int LIZJ() {
                return 15;
            }

            @Override // X.C1DI3
            public final boolean LJI() {
                return false;
            }

            @Override // X.C1DI3
            public final void LJII() {
            }

            @Override // X.C1DI3
            public final boolean LJIIIIZZ() {
                return true;
            }

            @Override // X.C1DI3
            public final boolean LJIIIZ() {
                return false;
            }

            @Override // X.C1DI3
            public final C1DH4 LJIIJ() {
                return null;
            }

            @Override // X.C1DI3
            public final InterfaceC19868012hf LIZ() {
                return this.LIZ.LJI;
            }

            @Override // X.C1DI3
            public final String LJ() {
                return this.LIZ.LJIILIIL;
            }

            @Override // X.C1DI3
            public final C1DGR LJFF() {
                return this.LIZ.LIZIZ;
            }

            @Override // X.C1DI3
            public final String getBaseUrl() {
                return this.LIZ.LJIILJJIL;
            }

            @Override // X.C1DI3
            public final IWSClient LIZLLL() {
                Map map;
                LuckyDogApiConfigManager.INSTANCE.getClass();
                ILuckyDogNetworkConfig iLuckyDogNetworkConfig = LuckyDogApiConfigManager.LJIIIZ;
                if (iLuckyDogNetworkConfig != null) {
                    map = iLuckyDogNetworkConfig.LIZ();
                } else {
                    map = null;
                }
                Context applicationContext = this.LIZ.LIZJ;
                Intrinsics.checkExpressionValueIsNotNull(applicationContext, "applicationContext");
                if (map == null) {
                    map = new HashMap();
                }
                return new C1DFI(applicationContext, this.LIZ.LJIILL, map);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1DI3
            public final Map<String, String> LIZIZ() {
                String str3;
                C2257151DGc c2257151DGc = this.LIZ;
                c2257151DGc.getClass();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                LuckyDogApiConfigManager.INSTANCE.putCommonParams(map2, true);
                Iterator it = map2.entrySet().iterator();
                while (true) {
                    String str4 = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    if (key != null) {
                        Object value = entry.getValue();
                        if (value != 0) {
                            str4 = value;
                        }
                        map.put(key, str4);
                    }
                }
                LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                luckyDogApiConfigManager.getClass();
                map.put("live_id", String.valueOf(1));
                map.put("room_id", String.valueOf(c2257151DGc.LJIIJJI));
                map.put("rid", String.valueOf(c2257151DGc.LJIIJJI));
                map.put("aid", String.valueOf(luckyDogApiConfigManager.getAppId()));
                map.put("user_id", String.valueOf(c2257151DGc.LJIIL));
                LongLinkManager longLinkManager = LongLinkManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(longLinkManager, "LongLinkManager.getInstance()");
                if (longLinkManager.c) {
                    str3 = "anchor";
                } else {
                    str3 = "audience";
                }
                map.put("identity", str3);
                map.put("live_id", String.valueOf(1));
                c2257151DGc.getClass();
                map.put("room_tag", "");
                map.putAll(c2257151DGc.LIZ);
                return map;
            }
        };
        this.LJIIIIZZ = new C1DHK() { // from class: X.0mn0
            @Override // X.C1DHK
            public final void LIZIZ() {
            }

            @Override // X.C1DHK
            public final long LIZJ() {
                return 1200L;
            }

            @Override // X.C1DHK
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C1DHK
            public final int LJI() {
                return 512;
            }

            @Override // X.C1DHK
            public final long LJII() {
                return 200L;
            }

            @Override // X.C1DHK
            public final C1DHO LJIIIIZZ() {
                return null;
            }

            @Override // X.C1DHK
            public final OnMessageDuplicateListener LJ() {
                return new OnMessageDuplicateListener() { // from class: X.0mn1
                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener
                    public final void onMessageDuplicated(long j3, int i2, int i3, long j4) {
                    }
                };
            }

            @Override // X.C1DHK
            public final List<C18C7> LIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C1DHK
            public final Set<String> LJFF() {
                return SetsKt__SetsKt.emptySet();
            }

            @Override // X.C1DHK
            public final List<OnInterceptListener> LJIIIZ() {
                this.LIZ.getClass();
                return null;
            }

            @Override // X.C1DHK
            public final List<IInterceptor> getInterceptors() {
                this.LIZ.getClass();
                return null;
            }
        };
        this.LJIIIZ = new C1DHZ() { // from class: X.1DGf
            @Override // X.C1DHZ
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C1DHZ
            public final C1DHX LIZIZ() {
                return null;
            }

            @Override // X.C1DHZ
            public final long LIZJ() {
                return 15000L;
            }

            @Override // X.C1DHZ
            public final boolean LIZLLL() {
                return false;
            }

            @Override // X.C1DHZ
            public final String LJ() {
                return "https://polaris.zijieapi.com/webcast/im/fetch/ug_2025_mango/";
            }

            @Override // X.C1DHZ
            public final boolean enable() {
                return true;
            }
        };
        this.LJIIJ = new C1DHU() { // from class: X.1DGd
            @Override // X.C1DHU
            public final void LIZ(boolean z) {
            }

            @Override // X.C1DHU
            public final void onInit() {
            }

            @Override // X.C1DHU
            public final void onResume() {
            }

            @Override // X.C1DHU
            public final void onStart() {
            }

            @Override // X.C1DHU
            public final void onRelease() {
                C2257171DGe c2257171DGe = this.a.LIZLLL;
                if ((c2257171DGe instanceof C2257171DGe) && c2257171DGe != null) {
                    c2257171DGe.LIZ.shutdownNow();
                }
            }
        };
    }
}
