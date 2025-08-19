package com.bytedance.android.livesdk.interactivity.seek.v2;

import X.AbstractC1607270roo;
import X.C12Z6;
import X.C1603020rhx;
import X.C1603190riE;
import X.C1607250rom;
import X.C1637570sbg;
import X.C19865812hJ;
import X.C19867712hc;
import X.C19867812hd;
import X.C1DGN;
import X.C1DJ8;
import X.C1DM0;
import X.C1DM5;
import X.C944730aaC;
import X.C945080aal;
import X.InterfaceC1144304Sw;
import X.InterfaceC1626610sK0;
import X.InterfaceC19868012hf;
import Y.AConsumerS126S0100000_39;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.message.config.depend.IMessageApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SeekMessageHttpClient implements InterfaceC19868012hf {
    public final InterfaceC1144304Sw<Long> LIZ;
    public final InterfaceC1144304Sw<String> LIZIZ;
    public final InterfaceC1144304Sw<String> LIZJ;
    public final InterfaceC1144304Sw<Map<String, String>> LIZLLL;
    public final IMessageApi LJ;
    public String LJFF;

    public final List<Header> LIZLLL(Map<String, String> map) {
        if (map == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new Header(entry.getKey(), entry.getValue()));
        }
        return arrayList;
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
                    if (Intrinsics.areEqual("x-tt-logid", ((Header) next).getName())) {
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
        }
        return "";
    }

    @Override // X.InterfaceC19868012hf
    public final AbstractC1607270roo<C19867812hd, Exception> LIZ(C12Z6 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            HashMap map = new HashMap();
            Map<String, String> map2 = request.LJII;
            if (map2 != null) {
                map.putAll(map2);
            }
            map.put("room_id", this.LIZ.get().toString());
            map.put("room_tag", this.LIZIZ.get());
            map.putAll(this.LIZLLL.get());
            String str = this.LIZJ.get();
            if (!TextUtils.isEmpty(this.LJFF) && TextUtils.equals(this.LJFF, str)) {
                return C19865812hJ.LIZ(new Exception("duplicate cursor"));
            }
            map.put("cursor", str);
            IMessageApi iMessageApi = this.LJ;
            String str2 = request.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "getUrl(...)");
            List<Header> listLIZLLL = LIZLLL(request.LIZJ);
            Map<String, String> map3 = request.LIZLLL;
            if (map3 == null) {
                map3 = new HashMap<>();
            }
            Response responseRaw = iMessageApi.doPost(str2, listLIZLLL, map3, map).execute().raw();
            if (responseRaw.isSuccessful()) {
                Intrinsics.checkNotNull(str);
                this.LJFF = str;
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
            String strLJ = LJ(responseRaw);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http post response failed, code: ");
            sb.append(responseRaw.getStatus());
            sb.append(". logId: ");
            sb.append(strLJ);
            C1DGN.LIZLLL(StringBuilderCache.release(sb));
            C944730aaC.LIZ(responseRaw.getStatus(), LJ(responseRaw), this.LIZIZ.get());
            return C19865812hJ.LIZ(new Exception("response failed"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.see4.v2.see5", "exemepo", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("http post failed: ");
            sb2.append(e.getMessage());
            C1DGN.LIZLLL(StringBuilderCache.release(sb2));
            return C19865812hJ.LIZ(new Exception("http exception"));
        }
    }

    @Override // X.InterfaceC19868012hf
    public final void LIZIZ(C12Z6 request, C1DJ8 callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMessageApi iMessageApi = this.LJ;
        String str = request.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getUrl(...)");
        List<Header> listLIZLLL = LIZLLL(request.LIZJ);
        Map<String, String> map = request.LIZLLL;
        if (map == null) {
            map = new HashMap<>();
        }
        Observable<SsResponse<TypedInput>> observableDoGetAsync = iMessageApi.doGetAsync(str, listLIZLLL, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableDoGetAsync.compose(new C945080aal()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, callback, 130), 94), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, 365), 94));
    }

    @Override // X.InterfaceC19868012hf
    public final void LIZJ(C12Z6 request, InterfaceC1626610sK0 callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TypedByteArray typedByteArray = new TypedByteArray(request.LJI, request.LIZ(), new String[0]);
        IMessageApi iMessageApi = this.LJ;
        String str = request.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getUrl(...)");
        List<Header> listLIZLLL = LIZLLL(request.LIZJ);
        Map<String, String> map = request.LIZLLL;
        if (map == null) {
            map = new HashMap<>();
        }
        Observable<SsResponse<TypedInput>> observableDoPostAsync = iMessageApi.doPostAsync(str, listLIZLLL, map, typedByteArray);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableDoPostAsync.compose(new C945080aal()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, callback, 131), 94), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, 366), 94));
    }

    public SeekMessageHttpClient(C1DM0 roomIdSupplier, C1DM5 roomTagSupplier, C1603190riE cursorSupplier) {
        InterfaceC1144304Sw externalMessageFieldParams = new InterfaceC1144304Sw() { // from class: X.05xq
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return new HashMap();
            }
        };
        Intrinsics.checkNotNullParameter(roomIdSupplier, "roomIdSupplier");
        Intrinsics.checkNotNullParameter(roomTagSupplier, "roomTagSupplier");
        Intrinsics.checkNotNullParameter(cursorSupplier, "cursorSupplier");
        Intrinsics.checkNotNullParameter(externalMessageFieldParams, "externalMessageFieldParams");
        this.LIZ = roomIdSupplier;
        this.LIZIZ = roomTagSupplier;
        this.LIZJ = cursorSupplier;
        this.LIZLLL = externalMessageFieldParams;
        this.LJ = (IMessageApi) LiveClient.get().getService(IMessageApi.class);
        this.LJFF = "";
    }
}
