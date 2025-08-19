package X;

import Y.AConsumerS126S0100000_39;
import Y.AConsumerS286S0200000_39;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.ugc.live.sdk.msg.network.HttpException;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.network.http.IUnifyApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19867612hb implements InterfaceC19868012hf {
    public final IUnifyApi LIZ;

    public C19867612hb() {
        MessagePlatform.LJIIJ.getClass();
        Retrofit retrofit = MessagePlatform.LIZ;
        if (retrofit == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retrofit");
        }
        this.LIZ = (IUnifyApi) retrofit.create(IUnifyApi.class);
    }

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
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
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
    public final AbstractC1607270roo<C19867812hd, Exception> LIZ(C12Z6 request) {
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
            List<Header> listLIZLLL = LIZLLL(request.LIZJ);
            Map<String, String> map3 = request.LIZLLL;
            if (map3 == null) {
                map3 = new HashMap<>();
            }
            Response response = iUnifyApi.doPost(str, listLIZLLL, map3, typedByteArray).execute().raw();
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
            String strLJ = LJ(response);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http post response failed, code: ");
            sb.append(response.getStatus());
            sb.append(". logId: ");
            sb.append(strLJ);
            C2257081DFv.LIZ(StringBuilderCache.release(sb));
            return C19865812hJ.LIZ(new HttpException(response.getStatus(), "response failed"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.ind.PlatformIndependentHttpClient", "exemepo", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("http post failed: ");
            sb2.append(e.getMessage());
            C2257081DFv.LIZ(StringBuilderCache.release(sb2));
            if (e instanceof CronetIOException) {
                return C19865812hJ.LIZ(new HttpException(((CronetIOException) e).getStatusCode(), null));
            }
            return C19865812hJ.LIZ(new Exception("http exception"));
        }
    }

    @Override // X.InterfaceC19868012hf
    public final void LIZIZ(C12Z6 request, C1DJ8 callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IUnifyApi iUnifyApi = this.LIZ;
        String str = request.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "request.url");
        List<Header> listLIZLLL = LIZLLL(request.LIZJ);
        Map<String, String> map = request.LIZLLL;
        if (map == null) {
            map = new HashMap<>();
        }
        iUnifyApi.doGetAsync(str, listLIZLLL, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS286S0200000_39(this, callback, 0), new AConsumerS126S0100000_39(callback, 136));
    }

    @Override // X.InterfaceC19868012hf
    public final void LIZJ(C12Z6 request, InterfaceC1626610sK0 callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TypedByteArray typedByteArray = new TypedByteArray(request.LJI, request.LIZ(), new String[0]);
        IUnifyApi iUnifyApi = this.LIZ;
        String str = request.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "request.url");
        List<Header> listLIZLLL = LIZLLL(request.LIZJ);
        Map<String, String> map = request.LIZLLL;
        if (map == null) {
            map = new HashMap<>();
        }
        iUnifyApi.doPostAsync(str, listLIZLLL, map, typedByteArray).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS286S0200000_39(this, callback, 1), new AConsumerS126S0100000_39(callback, 137));
    }
}
