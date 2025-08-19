package com.bytedance.android.annie.service.prefetch;

import X.C1547140qFp;
import X.InterfaceC672020QHl;
import Y.ACallableS1S1500000_30;
import Y.ACallableS2S1400000_30;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS122S1100000_30;
import android.util.Pair;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PrefetchNetworkExecutorImpl implements INetworkExecutor {

    /* loaded from: classes.dex */
    public static abstract class MultiFormatResponse extends INetworkExecutor.HttpResponse {
        public final JSONObject LIZ;
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<JSONObject>() { // from class: com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl$MultiFormatResponse$decoded$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                PrefetchNetworkExecutorImpl.MultiFormatResponse multiFormatResponse = this.this$0;
                jSONObject.put("raw", multiFormatResponse.LIZ);
                jSONObject.put("cached", multiFormatResponse.getCached());
                jSONObject.put("status_code", multiFormatResponse.getStatusCode());
                return jSONObject;
            }
        });

        public enum Format {
            JSON,
            Protobuf
        }

        public abstract Format LIZ();

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PrefetchResponse: { format: ");
            sb.append(LIZ());
            sb.append(", status_code: ");
            sb.append(getStatusCode());
            sb.append(", data: ");
            sb.append(this.LIZ);
            sb.append(", cached: ");
            sb.append(getCached());
            sb.append(" }");
            return StringBuilderCache.release(sb);
        }

        public MultiFormatResponse(JSONObject jSONObject) {
            this.LIZ = jSONObject;
        }
    }

    public static List LIZIZ(Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    @Deprecated(message = "Please implement the other 'get' method.")
    public final void get(String str, Map<String, String> map, INetworkExecutor.Callback callback) {
        INetworkExecutor.DefaultImpls.get(this, str, map, callback);
    }

    public final Map LIZ(Map map, boolean z, Map map2) {
        Object obj;
        if (!z) {
            if (map2 != null) {
                obj = map2.get("response-format");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "protobuf")) {
                Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_PB_PREFETCH.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_PB_PREFETCH.value");
                if (boolLIZ.booleanValue()) {
                    return MapsKt__MapsKt.plus(map, TuplesKt.to("response-format", "protobuf"));
                }
                return map;
            }
            return map;
        }
        return map;
    }

    public static MultiFormatResponse LIZJ(AnnieResponse annieResponse, String str, Map map, IExternalProtobufDecoder iExternalProtobufDecoder) {
        MultiFormatResponse multiFormatResponse;
        String str2;
        List<Pair<String, String>> headers = annieResponse.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "headers");
        boolean z = false;
        if (!(headers instanceof Collection) || !headers.isEmpty()) {
            Iterator<T> it = headers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it.next();
                Object obj = pair.first;
                Intrinsics.checkNotNullExpressionValue(obj, "it.first");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                String lowerCase = ((String) obj).toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "content-type")) {
                    Object obj2 = pair.second;
                    Intrinsics.checkNotNullExpressionValue(obj2, "it.second");
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
                    String lowerCase2 = ((String) obj2).toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase2, "application/x-protobuf")) {
                        z = true;
                        break;
                    }
                }
            }
        }
        if (z) {
            Object obj3 = map.get("data_message_name");
            if (obj3 != null) {
                String str3 = (String) obj3;
                String str4 = (String) map.get("extra_message_name");
                C1547140qFp<Boolean> c1547140qFp = AnnieConfigSettingKeys.ENABLE_PB_PREFETCH_SHRINK;
                Boolean boolLIZ = c1547140qFp.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_PB_PREFETCH_SHRINK.value");
                String str5 = null;
                if (boolLIZ.booleanValue()) {
                    str2 = (String) map.get("data_shrink_config");
                } else {
                    str2 = null;
                }
                Boolean boolLIZ2 = c1547140qFp.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ2, "ENABLE_PB_PREFETCH_SHRINK.value");
                if (boolLIZ2.booleanValue()) {
                    str5 = (String) map.get("extra_shrink_config");
                }
                if (iExternalProtobufDecoder != null) {
                    byte[] body = annieResponse.getBody();
                    Intrinsics.checkNotNullExpressionValue(body, "this@toPrefetchResponse.body");
                    final JSONObject jSONObjectCreateResponseObject = iExternalProtobufDecoder.createResponseObject(body, str3, str4, str2, str5, false, false, str);
                    multiFormatResponse = new MultiFormatResponse(jSONObjectCreateResponseObject) { // from class: X.02je
                        public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZJ;

                        @Override // com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl.MultiFormatResponse
                        public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZ() {
                            return this.LIZJ;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(jSONObjectCreateResponseObject);
                            Intrinsics.checkNotNullParameter(jSONObjectCreateResponseObject, "raw");
                            this.LIZJ = PrefetchNetworkExecutorImpl.MultiFormatResponse.Format.Protobuf;
                        }
                    };
                } else {
                    "Decoder shouldn't be null".toString();
                    throw new IllegalArgumentException("Decoder shouldn't be null");
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[data_message_name] is required for pb prefetch. please complete prefetch config. url: ");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        } else {
            byte[] body2 = annieResponse.getBody();
            Intrinsics.checkNotNullExpressionValue(body2, "this@toPrefetchResponse.body");
            final JSONObject jSONObject = new JSONObject(new String(body2, Charsets.UTF_8));
            multiFormatResponse = new MultiFormatResponse(jSONObject) { // from class: X.02jd
                public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZJ;

                @Override // com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl.MultiFormatResponse
                public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(jSONObject);
                    Intrinsics.checkNotNullParameter(jSONObject, "raw");
                    this.LIZJ = PrefetchNetworkExecutorImpl.MultiFormatResponse.Format.JSON;
                }
            };
        }
        multiFormatResponse.setBody(annieResponse.getBody());
        multiFormatResponse.setStatusCode(annieResponse.getStatusCode());
        return multiFormatResponse;
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    @Deprecated(message = "Please implement the other 'post' method.")
    public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, INetworkExecutor.Callback callback) {
        INetworkExecutor.DefaultImpls.post(this, str, map, str2, jSONObject, callback);
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void get(String url, Map<String, String> headers, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
        Map<String, String> mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Observable.fromCallable(new ACallableS2S1400000_30(this, url, headers, mapEmptyMap, ((InterfaceC672020QHl) Annie.LJIIIZ(InterfaceC672020QHl.class, "host")).LJJJ(mapEmptyMap.get("channel")), 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(callback, 10), new AConsumerS117S0100000_30(callback, 11));
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void post(String url, Map<String, String> headers, String mimeType, JSONObject body, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
        Map<String, String> mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Observable.fromCallable(new ACallableS1S1500000_30(this, url, headers, mapEmptyMap, ((InterfaceC672020QHl) Annie.LJIIIZ(InterfaceC672020QHl.class, "host")).LJJJ(mapEmptyMap.get("channel")), body, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S1100000_30(callback, url, 0), new AConsumerS122S1100000_30(callback, url, 1));
    }
}
