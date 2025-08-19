package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig;
import com.ss.ugc.live.sdk.msg.unify.network.IUnifyWSClient;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.network.http.IUnifyApi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257091DFw implements UnifyMessageConfig {
    public final C2256911DFe LIZ;
    public final C19867512ha LIZIZ;

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final void LIZLLL() {
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final IUnifyWSClient LIZJ() {
        return this.LIZ;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final InterfaceC19867912he LJ() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final ILogger logger() {
        MessagePlatform.LJIIJ.getClass();
        return MessagePlatform.LIZLLL().LJIIIIZZ();
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final IMonitor monitor() {
        MessagePlatform.LJIIJ.getClass();
        return MessagePlatform.LIZLLL().LJIIIZ();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.12ha] */
    public C2257091DFw() {
        MessagePlatform.LJIIJ.getClass();
        this.LIZ = new C2256911DFe(MessagePlatform.LIZLLL().LIZIZ());
        this.LIZIZ = new InterfaceC19867912he() { // from class: X.12ha
            public final IUnifyApi LIZ;

            {
                MessagePlatform.LJIIJ.getClass();
                Retrofit retrofit = MessagePlatform.LIZ;
                if (retrofit == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("retrofit");
                }
                this.LIZ = (IUnifyApi) retrofit.create(IUnifyApi.class);
            }

            public final List<Header> LIZIZ(Map<String, String> map) {
                if (map != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        arrayList.add(new Header(entry.getKey(), entry.getValue()));
                    }
                    arrayList.add(new Header("x-tt-request-tag", "t=1"));
                    return arrayList;
                }
                return new ArrayList();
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
                    Intrinsics.checkNotNullExpressionValue(str, "request.url");
                    List<Header> listLIZIZ = LIZIZ(request.LIZJ);
                    Map<String, String> map3 = request.LIZLLL;
                    if (map3 == null) {
                        map3 = new HashMap<>();
                    }
                    Response response = iUnifyApi.doPost(str, listLIZIZ, map3, typedByteArray).execute().raw();
                    Intrinsics.checkNotNullExpressionValue(response, "response");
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
                                Intrinsics.checkNotNullExpressionValue(it, "it");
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
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
                    }
                    List<Header> headers2 = response.getHeaders();
                    if (headers2 != null) {
                        Iterator<T> it2 = headers2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                Header it3 = (Header) next;
                                Intrinsics.checkNotNullExpressionValue(it3, "it");
                                if (Intrinsics.areEqual("x-tt-logid", it3.getName())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Header header = (Header) next;
                        if (header != null) {
                            header.getValue();
                        }
                    }
                    return C19865812hJ.LIZ(new Exception("response failed"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.n.ht.PlatformUnifyHttpClient", "po", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("http post failed: ");
                    sb.append(e.getMessage());
                    C2257081DFv.LIZ(StringBuilderCache.release(sb));
                    return C19865812hJ.LIZ(new Exception("http exception"));
                }
            }
        };
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Uri LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        MessagePlatform.LJIIJ.getClass();
        MessagePlatform.LIZLLL().LJFF();
        sb.append("webcast.amemv.com");
        sb.append("/webcast/im/fetch/union/");
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(\"https://${Mes…webcast/im/fetch/union/\")");
        return uri;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Uri LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wss://");
        MessagePlatform.LJIIJ.getClass();
        MessagePlatform.LIZLLL().LJIILLIIL();
        sb.append("webcast100-ws-c.amemv.com");
        sb.append("/webcast/im/push/union/");
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri, "Uri.parse(\"wss://${Messa…/webcast/im/push/union/\")");
        return uri;
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Uri wsPrivateProtocolUri() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wss://");
        MessagePlatform.LJIIJ.getClass();
        MessagePlatform.LIZLLL().LJIIZILJ();
        sb.append("webcast100-ws-frontier.amemv.com");
        sb.append("/webcast/im/push/union/");
        return Uri.parse(StringBuilderCache.release(sb));
    }

    @Override // com.ss.ugc.live.sdk.msg.unify.config.UnifyMessageConfig
    public final Map<String, String> LIZIZ() {
        HashMap map = new HashMap();
        MessagePlatform.LJIIJ.getClass();
        map.put("aid", String.valueOf(MessagePlatform.LIZLLL().LIZ()));
        map.put("webcast_sdk_version", String.valueOf(MessagePlatform.LIZLLL().LJIJ()));
        String strLIZLLL = MessagePlatform.LIZLLL().LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "0";
        }
        map.put("user_id", strLIZLLL);
        MessagePlatform.LIZLLL().LJII();
        map.put("live_id", String.valueOf(1));
        return map;
    }
}
