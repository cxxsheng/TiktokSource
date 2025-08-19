package X;

import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.ies.fluent2.net.FluentDataInterceptChain;
import com.bytedance.ies.fluent2.net.FluentRepository;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.ies.fluent2.util.FluentExecutors;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180031ADm<Item, Response, RequestParam> {
    public final FluentRepository<Item, Response, RequestParam> LIZ;
    public final InterfaceC2180411AEy<Item> LIZIZ;
    public final List<InterfaceC431320Gox<Item, Response, RequestParam>> LIZJ;
    public final Map<RequestType, RequestParam> LIZLLL;
    public final Map<RequestType, C1AFJ<Response>> LJ;
    public C2180391AEw<Item, Response, RequestParam> LJFF;

    public final RequestParam LIZIZ(RequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == RequestType.REFRESH) {
            return this.LIZ.requestParam(type, null);
        }
        return this.LIZLLL.get(type);
    }

    public final void LJ(RequestType requestType, Response response) {
        RequestParam requestParam = this.LIZ.requestParam(requestType, response);
        if (requestParam != null) {
            this.LIZLLL.put(requestType, requestParam);
        } else {
            this.LIZLLL.remove(requestType);
        }
    }

    public final void LIZLLL(RequestType type, Response response) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1AFJ<Response> c1afj = this.LJ.get(type);
        Intrinsics.checkNotNull(c1afj);
        c1afj.LJ(response);
        if (type == RequestType.REFRESH) {
            Map<RequestType, C1AFJ<Response>> map = this.LJ;
            RequestType requestType = RequestType.PREPEND;
            C1AFJ<Response> c1afj2 = map.get(requestType);
            if (c1afj2 != null) {
                c1afj2.LJ(null);
            }
            Map<RequestType, C1AFJ<Response>> map2 = this.LJ;
            RequestType requestType2 = RequestType.APPEND;
            C1AFJ<Response> c1afj3 = map2.get(requestType2);
            if (c1afj3 != null) {
                c1afj3.LJ(null);
            }
            this.LIZLLL.remove(requestType);
            this.LIZLLL.remove(requestType2);
        }
    }

    public final void LJFF(RequestType type, Response response) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1AFJ<Response> c1afj = this.LJ.get(type);
        Intrinsics.checkNotNull(c1afj);
        c1afj.LJ(response);
        if (type == RequestType.REFRESH) {
            C1AFJ<Response> c1afj2 = this.LJ.get(RequestType.PREPEND);
            if (c1afj2 != null) {
                c1afj2.LJ(null);
            }
            C1AFJ<Response> c1afj3 = this.LJ.get(RequestType.APPEND);
            if (c1afj3 != null) {
                c1afj3.LJ(null);
            }
        }
        int i = C1AD2.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJ(RequestType.APPEND, response);
                    return;
                }
                return;
            }
            LJ(RequestType.PREPEND, response);
            return;
        }
        LJ(RequestType.APPEND, response);
        LJ(RequestType.PREPEND, response);
    }

    public final void LIZJ(final RequestType type, final List list, final int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        FluentExecutors.LIZ(new Runnable() { // from class: X.1ADn
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                RequestType type2 = type;
                C2180031ADm this$0 = this;
                List listSafe = list;
                Intrinsics.checkNotNullParameter(type2, "$type");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(listSafe, "$listSafe");
                int i3 = C1AD2.LIZ[type2.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            int size = this$0.LIZIZ.size();
                            C1AF4 c1af4LJFF = this$0.LIZIZ.LJFF(new C1AFH(this$0, RequestType.APPEND, Integer.valueOf(i2)));
                            c1af4LJFF.LIZIZ(size, listSafe);
                            c1af4LJFF.LIZJ(null);
                            return;
                        }
                        return;
                    }
                    C1AF4 c1af4LJFF2 = this$0.LIZIZ.LJFF(new C1AFH(this$0, RequestType.PREPEND, Integer.valueOf(i2)));
                    c1af4LJFF2.LIZIZ(0, listSafe);
                    c1af4LJFF2.LIZJ(null);
                    return;
                }
                C1AF4 c1af4LJFF3 = this$0.LIZIZ.LJFF(new C1AFH(this$0, RequestType.REFRESH, Integer.valueOf(i2)));
                c1af4LJFF3.LIZLLL(listSafe);
                c1af4LJFF3.LIZJ(null);
            }
        });
    }

    public final List<Item> LIZ(RequestType requestType, List<? extends Item> list, Response response, RequestParam requestparam, LogConfig<Item> logConfig) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        List<InterfaceC431320Gox<Item, Response, RequestParam>> list2 = this.LIZJ;
        InterfaceC2180411AEy<Item> interfaceC2180411AEy = this.LIZIZ;
        C2180391AEw<Item, Response, RequestParam> c2180391AEw = this.LJFF;
        if (c2180391AEw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manager");
            c2180391AEw = null;
        }
        return new FluentDataInterceptChain(0, list, requestType, response, requestparam, list2, interfaceC2180411AEy, c2180391AEw, logConfig).LIZ(list);
    }

    public C2180031ADm(FluentRepository repository, ListCache listCache, List interceptors, Map requestParamMap, Map responseMap) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(listCache, "listCache");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(requestParamMap, "requestParamMap");
        Intrinsics.checkNotNullParameter(responseMap, "responseMap");
        this.LIZ = repository;
        this.LIZIZ = listCache;
        this.LIZJ = interceptors;
        this.LIZLLL = requestParamMap;
        this.LJ = responseMap;
        RequestType requestType = RequestType.REFRESH;
        if (responseMap.get(requestType) == null) {
            responseMap.put(requestType, new C1AFJ(true));
        }
        RequestType requestType2 = RequestType.PREPEND;
        if (responseMap.get(requestType2) == null) {
            responseMap.put(requestType2, new C1AFJ(true));
        }
        RequestType requestType3 = RequestType.APPEND;
        if (responseMap.get(requestType3) == null) {
            responseMap.put(requestType3, new C1AFJ(true));
        }
    }
}
