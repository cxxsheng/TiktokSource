package com.bytedance.android.livesdk.interactivity.service.uplink;

import X.AbstractC1607270roo;
import X.C12Z6;
import X.C1637570sbg;
import X.C19865812hJ;
import X.C19867812hd;
import X.C1DJ8;
import X.C945080aal;
import X.InterfaceC1626610sK0;
import X.InterfaceC19868012hf;
import Y.AConsumerS126S0100000_39;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UplinkHttpClient implements InterfaceC19868012hf {
    public final IUplinkApi LIZ = (IUplinkApi) LiveClient.get().getService(IUplinkApi.class);

    @Override // X.InterfaceC19868012hf
    public final AbstractC1607270roo<C19867812hd, Exception> LIZ(C12Z6 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C19865812hJ.LIZ(new RuntimeException("not support"));
    }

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
    public final void LIZIZ(C12Z6 request, C1DJ8 callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IUplinkApi iUplinkApi = this.LIZ;
        String str = request.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getUrl(...)");
        List<Header> listLIZLLL = LIZLLL(request.LIZJ);
        Map<String, String> map = request.LIZLLL;
        if (map == null) {
            map = new HashMap<>();
        }
        Observable<SsResponse<TypedInput>> observableDoGetAsync = iUplinkApi.doGetAsync(str, listLIZLLL, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableDoGetAsync.compose(new C945080aal()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, callback, 132), 95), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, 367), 95));
    }

    @Override // X.InterfaceC19868012hf
    public final void LIZJ(C12Z6 request, InterfaceC1626610sK0 callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TypedByteArray typedByteArray = new TypedByteArray(request.LJI, request.LIZ(), new String[0]);
        IUplinkApi iUplinkApi = this.LIZ;
        String str = request.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getUrl(...)");
        List<Header> listLIZLLL = LIZLLL(request.LIZJ);
        Map<String, String> map = request.LIZLLL;
        if (map == null) {
            map = new HashMap<>();
        }
        Observable<SsResponse<TypedInput>> observableDoPostAsync = iUplinkApi.doPostAsync(str, listLIZLLL, map, typedByteArray);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableDoPostAsync.compose(new C945080aal()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, callback, 133), 95), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(callback, 368), 95));
    }
}
