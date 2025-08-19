package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS14S0000000_4;
import Y.AObjectS179S0300000_43;
import Y.AObjectS1S0100100_43;
import Y.AObjectS76S0400000_43;
import android.os.SystemClock;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.UnifiedResponsesKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.revenue.platform.network.impl.MiddlewareConverter;
import com.bytedance.android.live.revenue.platform.network.impl.ResponsePBDataDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21067917Pu extends AbstractC21068017Pv implements C07VH {
    public final InterfaceC1430390nDW b;
    public final ResponsePBDataDecoder c;
    public final Set<Long> d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static Observable LJIIJ() {
        ApiServerException apiServerException = new ApiServerException(10001);
        apiServerException.setErrorMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11af18));
        apiServerException.setPrompt(C1621630sBy.LJJIII(R.string.__res_0x7f11af18));
        apiServerException.setBlockNotice(false);
        Observable observableError = Observable.error(apiServerException);
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public final boolean LJIIIZ() {
        ReadOnlyProperty readOnlyProperty = C0QF6.LIZIZ;
        KProperty<?>[] kPropertyArr = C0QF6.LIZ;
        if (!((C0QF7) readOnlyProperty.getValue(null, kPropertyArr[0])).LIZ() || this.d.size() <= ((C0QF7) readOnlyProperty.getValue(null, kPropertyArr[0])).LIZIZ()) {
            return false;
        }
        return true;
    }

    public final <T> Observable<T> LJIILIIL(Observable<T> observable) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Observable<T> observableDoOnError = observable.doOnSubscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jElapsedRealtime, this, 3), 151)).doOnNext(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jElapsedRealtime, this, 1), 149)).doOnError(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jElapsedRealtime, this, 2), 150));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public C21067917Pu(InterfaceC1430390nDW networkService, ResponsePBDataDecoder decoder) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.b = networkService;
        this.c = decoder;
        this.d = new LinkedHashSet();
    }

    public final void LIZ(Throwable th, Class cls, MiddlewareConverter middlewareConverter) throws IllegalAccessException, InstantiationException {
        Extra extra;
        String url;
        String xTtLogId;
        CustomApiServerException customApiServerException;
        CustomApiServerException customApiServerException2;
        CustomApiServerException customApiServerException3;
        String traceId = null;
        if ((th instanceof CustomApiServerException) && th != null) {
            ApiServerException apiServerException = (ApiServerException) th;
            C1430970nES c1430970nES = (C1430970nES) GsonProtectorUtils.fromJson(GsonHelper.get(), apiServerException.getExtra(), C1430970nES.class);
            if (c1430970nES == null) {
                return;
            }
            if (c1430970nES.b != null) {
                extra = C21068117Pw.LIZ(c1430970nES, cls);
            } else if (c1430970nES.a != null) {
                extra = this.c.LIZIZ(c1430970nES, cls);
            } else {
                Object objNewInstance = cls.newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.live.base.model.Extra");
                extra = (Extra) objNewInstance;
            }
            int errorCode = apiServerException.getErrorCode();
            ApiServerException exception = (ApiServerException) th;
            middlewareConverter.getClass();
            Intrinsics.checkNotNullParameter(exception, "exception");
            Intrinsics.checkNotNullParameter(extra, "extra");
            String errorMsg = exception.getErrorMsg();
            String prompt = exception.getPrompt();
            String alert = exception.getAlert();
            boolean zIsBlockNotice = exception.isBlockNotice();
            boolean z = exception instanceof CustomApiServerException;
            if (z && (customApiServerException3 = (CustomApiServerException) exception) != null) {
                url = customApiServerException3.getUrl();
            } else {
                url = null;
            }
            if (z && (customApiServerException2 = (CustomApiServerException) exception) != null) {
                xTtLogId = customApiServerException2.getXTtLogId();
            } else {
                xTtLogId = null;
            }
            if (z && (customApiServerException = (CustomApiServerException) exception) != null) {
                traceId = customApiServerException.getTraceId();
            }
            C21067817Pt c21067817Pt = new C21067817Pt(errorMsg, prompt, alert, url, xTtLogId, traceId, zIsBlockNotice);
            List<AbstractC21067417Pp> list = middlewareConverter.LIZ;
            for (AbstractC21067417Pp abstractC21067417Pp : middlewareConverter.LIZIZ) {
                MiddlewareConverter.MiddlewarePriority middlewarePriority = MiddlewareConverter.MiddlewarePriority.Self;
                C21067617Pr c21067617Pr = middlewareConverter.LIZLLL;
                c21067817Pt = abstractC21067417Pp.LJIILJJIL(c21067617Pr.LIZ, c21067617Pr, errorCode, c21067817Pt, extra);
            }
            for (AbstractC21067417Pp abstractC21067417Pp2 : list) {
                MiddlewareConverter.MiddlewarePriority middlewarePriority2 = MiddlewareConverter.MiddlewarePriority.Self;
                C21067617Pr c21067617Pr2 = middlewareConverter.LIZLLL;
                c21067817Pt = abstractC21067417Pp2.LJIILJJIL(c21067617Pr2.LIZ, c21067617Pr2, errorCode, c21067817Pt, extra);
            }
            exception.setErrorMsg(c21067817Pt.LIZ);
            exception.setPrompt(c21067817Pt.LIZIZ);
            exception.setAlert(c21067817Pt.LIZJ);
            exception.setBlockNotice(c21067817Pt.LIZLLL);
            exception.setExtra(GsonProtectorUtils.toJson(GsonHelper.get(), extra));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.Collection] */
    public final C12M6 LIZLLL(ExtraResponse extraResponse, Type dataType, Class extraType, MiddlewareConverter middlewareConverter) throws IllegalAccessException, InstantiationException, IllegalArgumentException {
        JsonElement jsonElement;
        Class cls;
        Pair pair;
        Object objLIZ;
        Pair pair2;
        C1478160oSZ c1478160oSZ = (C1478160oSZ) CollectionsKt___CollectionsKt.firstOrNull((List) extraResponse.LIZJ);
        JsonElement dataJson = null;
        if (c1478160oSZ != null) {
            jsonElement = c1478160oSZ.LIZIZ;
        } else {
            jsonElement = null;
        }
        if (jsonElement != null) {
            Gson gson = C21068117Pw.LIZ;
            C1478160oSZ c1478160oSZ2 = (C1478160oSZ) CollectionsKt___CollectionsKt.firstOrNull((List) extraResponse.LIZJ);
            if (c1478160oSZ2 != null) {
                dataJson = c1478160oSZ2.LIZIZ;
            }
            Intrinsics.checkNotNull(dataJson);
            EXTRA originExtra = extraResponse.LIZLLL;
            Intrinsics.checkNotNullParameter(dataJson, "dataJson");
            Intrinsics.checkNotNullParameter(originExtra, "originExtra");
            Intrinsics.checkNotNullParameter(dataType, "dataType");
            Intrinsics.checkNotNullParameter(extraType, "extraType");
            pair2 = TuplesKt.to(GsonProtectorUtils.fromJson(C21068117Pw.LIZ, dataJson, dataType), C21068117Pw.LIZ(originExtra, extraType));
        } else {
            ResponsePBDataDecoder responsePBDataDecoder = this.c;
            Iterable iterable = (Iterable) extraResponse.LIZJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1478160oSZ) it.next()).LIZ);
            }
            responsePBDataDecoder.getClass();
            Intrinsics.checkNotNullParameter(dataType, "dataType");
            if (Intrinsics.areEqual(dataType, Unit.class)) {
                objLIZ = Unit.INSTANCE;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    byte[] bArr = (byte[]) it2.next();
                    ProtoReader protoReader = new ProtoReader();
                    protoReader.setup(new C12XH(bArr));
                    arrayList2.add(protoReader);
                }
                boolean z = dataType instanceof Class;
                if (z) {
                    cls = (Class) dataType;
                } else if (dataType instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) dataType).getRawType();
                    Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
                    cls = (Class) rawType;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unable to get classType for ");
                    sb.append(dataType.getClass());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
                if (Intrinsics.areEqual(cls, List.class)) {
                    if (dataType instanceof ParameterizedType) {
                        pair = new Pair(new AObjectS14S0000000_4(0), ResponsePBDataDecoder.LIZJ((ParameterizedType) dataType));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Type [");
                        sb2.append(dataType);
                        sb2.append("] must have one type argument.");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        strRelease2.toString();
                        throw new IllegalStateException(strRelease2);
                    }
                } else if (Intrinsics.areEqual(cls, Set.class)) {
                    if (dataType instanceof ParameterizedType) {
                        pair = new Pair(new AObjectS14S0000000_4(1), ResponsePBDataDecoder.LIZJ((ParameterizedType) dataType));
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Type [");
                        sb3.append(dataType);
                        sb3.append("] must have one type argument.");
                        String strRelease3 = StringBuilderCache.release(sb3);
                        strRelease3.toString();
                        throw new IllegalStateException(strRelease3);
                    }
                } else if ((!cls.isInterface() || FlexModel.class.isAssignableFrom(cls)) && !Collection.class.isAssignableFrom(cls) && !Map.class.isAssignableFrom(cls) && z) {
                    pair = new Pair(null, dataType);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Unsupported data type: ");
                    sb4.append(dataType);
                    String strRelease4 = StringBuilderCache.release(sb4);
                    strRelease4.toString();
                    throw new IllegalStateException(strRelease4);
                }
                Function0 function0 = (Function0) pair.getFirst();
                Class cls2 = (Class) pair.getSecond();
                if (function0 != null && (objLIZ = (Collection) function0.invoke()) != 0) {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        objLIZ.add(responsePBDataDecoder.LIZ((ProtoReader) it3.next(), cls2));
                    }
                } else if (arrayList2.isEmpty()) {
                    objLIZ = cls2.newInstance();
                    Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.platform.network.impl.ResponsePBDataDecoder.decodeData");
                } else {
                    ProtoReader protoReader2 = (ProtoReader) CollectionsKt___CollectionsKt.single((List) arrayList2);
                    Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<T of com.bytedance.android.live.revenue.platform.network.impl.ResponsePBDataDecoder.decodeData>");
                    objLIZ = responsePBDataDecoder.LIZ(protoReader2, cls2);
                }
            }
            pair2 = TuplesKt.to(objLIZ, this.c.LIZIZ(extraResponse.LIZLLL, extraType));
        }
        C12M6 c12m6 = new C12M6(pair2.getFirst(), (Extra) pair2.getSecond());
        ((Field) UnifiedResponsesKt.LIZ.getValue()).set(c12m6, extraResponse.logId);
        c12m6.LIZIZ = extraResponse.LIZIZ;
        c12m6.LIZ = extraResponse.LIZ;
        middlewareConverter.getClass();
        List<AbstractC21067417Pp> list = middlewareConverter.LIZ;
        for (AbstractC21067417Pp abstractC21067417Pp : middlewareConverter.LIZIZ) {
            MiddlewareConverter.MiddlewarePriority middlewarePriority = MiddlewareConverter.MiddlewarePriority.Self;
            C21067617Pr c21067617Pr = middlewareConverter.LIZLLL;
            abstractC21067417Pp.LJIILL(c21067617Pr.LIZ, c21067617Pr, c12m6);
        }
        for (AbstractC21067417Pp abstractC21067417Pp2 : list) {
            MiddlewareConverter.MiddlewarePriority middlewarePriority2 = MiddlewareConverter.MiddlewarePriority.Self;
            C21067617Pr c21067617Pr2 = middlewareConverter.LIZLLL;
            abstractC21067417Pp2.LJIILL(c21067617Pr2.LIZ, c21067617Pr2, c12m6);
        }
        return c12m6;
    }

    @Override // com.bytedance.android.live.revenue.platform.network.api.INetworkService
    public final <DATA, EXTRA extends Extra> Observable<ExtraResponse<DATA, EXTRA>> LJJIZ(INetworkService.Biz biz, String path, Type dataType, Type extraType, List<? extends AbstractC21067417Pp> middlewareList, Map<String, String> headerMap, Map<String, String> queryMap, Map<String, ? extends List<String>> queryListMap) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(extraType, "extraType");
        Intrinsics.checkNotNullParameter(middlewareList, "middlewareList");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(queryListMap, "queryListMap");
        if (LJIIIZ()) {
            return LJIIJ();
        }
        List<AbstractC21067417Pp> listEmptyList = this.a.get(biz);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        MiddlewareConverter middlewareConverter = new MiddlewareConverter(middlewareList, listEmptyList, new C21067617Pr(path, headerMap, queryMap, MapsKt__MapsKt.emptyMap(), queryListMap, MapsKt__MapsKt.emptyMap(), null));
        C21067617Pr c21067617Pr = middlewareConverter.LIZLLL;
        Observable observableOnErrorResumeNext = this.b.nF0(c21067617Pr.LIZ, c21067617Pr.LIZIZ, c21067617Pr.LIZJ, c21067617Pr.LJ).map(new AFunctionS475S0100000_43((Object) new AObjectS76S0400000_43(this, dataType, extraType, middlewareConverter, 1), 40)).onErrorResumeNext(new AFunctionS475S0100000_43((Object) new AObjectS179S0300000_43(this, extraType, middlewareConverter, 3), 41));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
        return LJIILIIL(observableOnErrorResumeNext);
    }

    @Override // com.bytedance.android.live.revenue.platform.network.api.INetworkService
    public final <DATA, EXTRA extends Extra> Observable<ExtraResponse<DATA, EXTRA>> o1(INetworkService.Biz biz, String path, Type dataType, Type extraType, List<? extends AbstractC21067417Pp> middlewareList, Map<String, String> headerMap, Map<String, String> queryMap, Map<String, ? extends List<String>> queryListMap, Map<String, String> fieldMap, Map<String, ? extends List<String>> fieldListMap, JsonObject jsonObject) {
        Observable<ExtraResponse<List<C1478160oSZ>, C1430970nES>> observableY70;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(extraType, "extraType");
        Intrinsics.checkNotNullParameter(middlewareList, "middlewareList");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(queryListMap, "queryListMap");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        Intrinsics.checkNotNullParameter(fieldListMap, "fieldListMap");
        if (LJIIIZ()) {
            return LJIIJ();
        }
        List<AbstractC21067417Pp> listEmptyList = this.a.get(biz);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        MiddlewareConverter middlewareConverter = new MiddlewareConverter(middlewareList, listEmptyList, new C21067617Pr(path, headerMap, queryMap, fieldMap, queryListMap, fieldListMap, jsonObject));
        C21067617Pr c21067617Pr = middlewareConverter.LIZLLL;
        JsonObject jsonObject2 = c21067617Pr.LJI;
        if (jsonObject2 != null) {
            InterfaceC1430390nDW interfaceC1430390nDW = this.b;
            String str = c21067617Pr.LIZ;
            Map<String, String> map = c21067617Pr.LIZIZ;
            Map<String, String> map2 = c21067617Pr.LIZJ;
            Intrinsics.checkNotNull(jsonObject2);
            observableY70 = interfaceC1430390nDW.BB(str, map, map2, jsonObject2);
        } else {
            observableY70 = this.b.Y70(c21067617Pr.LIZ, c21067617Pr.LIZIZ, c21067617Pr.LIZJ, c21067617Pr.LJ, c21067617Pr.LIZLLL, c21067617Pr.LJFF);
        }
        Observable observableOnErrorResumeNext = observableY70.map(new AFunctionS475S0100000_43((Object) new AObjectS76S0400000_43(this, dataType, extraType, middlewareConverter, 0), 38)).onErrorResumeNext(new AFunctionS475S0100000_43((Object) new AObjectS179S0300000_43(this, extraType, middlewareConverter, 2), 39));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
        return LJIILIIL(observableOnErrorResumeNext);
    }
}
