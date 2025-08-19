package com.bytedance.android.live.browser.jsbridge.prefetch;

import X.C12XH;
import X.C1430170nDA;
import X.C1438310nQI;
import X.C1438450nQW;
import X.C1438550nQg;
import X.C633750Omg;
import Y.ACallableS1S1500000_30;
import Y.ACallableS2S1400000_30;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufMessageDefinitions;
import com.bytedance.android.live.browser.jsbridge.protobuf.ExternalProtobufShrinkConfigs;
import com.bytedance.android.live.network.response.pb.ProtoResponse;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PrefetchNetworkExecutorImpl implements INetworkExecutor {

    public static abstract class MultiFormatResponse extends INetworkExecutor.HttpResponse {
        public final JSONObject LIZ;
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 451));

        public abstract Format LIZ();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Format {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Format[] $VALUES;
            public static final Format JSON;
            public static final Format Protobuf;

            public static EnumEntries<Format> getEntries() {
                return $ENTRIES;
            }

            public static Format[] values() {
                return (Format[]) $VALUES.clone();
            }

            static {
                Format format = new Format("JSON", 0);
                JSON = format;
                Format format2 = new Format("Protobuf", 1);
                Protobuf = format2;
                Format[] formatArr = {format, format2};
                $VALUES = formatArr;
                $ENTRIES = EnumEntriesKt.enumEntries(formatArr);
            }

            public static Format valueOf(String str) {
                return (Format) Enum.valueOf(Format.class, str);
            }

            public Format(String str, int i) {
            }
        }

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

    public static LinkedList LIZIZ(Map map) {
        LinkedList linkedList = new LinkedList();
        for (Map.Entry entry : map.entrySet()) {
            linkedList.add(new NameValuePair((String) entry.getKey(), (String) entry.getValue()));
        }
        return linkedList;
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
            if (Intrinsics.areEqual(obj, "protobuf") && new SSettingKey<Boolean>() { // from class: X.0nD9
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return MapsKt__MapsKt.plus(map, TuplesKt.to("response-format", "protobuf"));
            }
            return map;
        }
        return map;
    }

    public static MultiFormatResponse LIZJ(HttpResponse httpResponse, String str, Map map, C1438310nQI c1438310nQI) throws JSONException, IOException {
        boolean z;
        MultiFormatResponse multiFormatResponse;
        Object obj;
        Object obj2;
        ExternalProtobufMessageDefinitions.Message messageLIZ;
        ExternalProtobufMessageDefinitions.Message messageLIZ2;
        C1438550nQg c1438550nQg;
        C1438550nQg c1438550nQg2;
        List<NameValuePair> list = httpResponse.LIZJ;
        Intrinsics.checkNotNullExpressionValue(list, "getHeaders(...)");
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            for (NameValuePair nameValuePair : list) {
                String name = nameValuePair.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "content-type")) {
                    String value = nameValuePair.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    String lowerCase2 = value.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase2, "application/x-protobuf")) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        }
        if (z) {
            Object obj3 = map.get("data_message_name");
            if (obj3 != null) {
                String dataMessageName = (String) obj3;
                String str2 = (String) map.get("extra_message_name");
                C1430170nDA c1430170nDA = new SSettingKey<Boolean>() { // from class: X.0nDA
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                };
                if (c1430170nDA.getValue().booleanValue()) {
                    obj = map.get("data_shrink_config");
                } else {
                    obj = null;
                }
                if (c1430170nDA.getValue().booleanValue()) {
                    obj2 = map.get("extra_shrink_config");
                } else {
                    obj2 = null;
                }
                if (c1438310nQI != null) {
                    byte[] bArr = httpResponse.LJ;
                    Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
                    Intrinsics.checkNotNullParameter(dataMessageName, "dataMessageName");
                    final JSONObject jSONObject = new JSONObject();
                    ProtoReader protoReader = new ProtoReader();
                    protoReader.setup(new C12XH(bArr));
                    ProtoResponse protoResponseCreateFrom = ProtoResponse.createFrom(protoReader);
                    Intrinsics.checkNotNullExpressionValue(protoResponseCreateFrom, "createFrom(...)");
                    jSONObject.put("status_code", protoResponseCreateFrom.header.statusCode);
                    if (protoResponseCreateFrom.header.statusCode == 0) {
                        ExternalProtobufMessageDefinitions.Message messageLIZ3 = c1438310nQI.LIZ.LIZ(dataMessageName);
                        if (messageLIZ3 != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("now", protoResponseCreateFrom.header.now);
                            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                            byte[] bArr2 = protoResponseCreateFrom.body;
                            if (bArr2 != null) {
                                protoReader.setup(new C12XH(bArr2));
                                long jBeginMessage = protoReader.beginMessage();
                                while (true) {
                                    int iNextTag = protoReader.nextTag();
                                    if (iNextTag == -1) {
                                        break;
                                    }
                                    if (iNextTag != 1) {
                                        if (iNextTag == 2 && str2 != null && (messageLIZ2 = c1438310nQI.LIZ.LIZ(str2)) != null) {
                                            ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs = c1438310nQI.LIZIZ;
                                            if (obj2 != null) {
                                                c1438550nQg = (C1438550nQg) ((LinkedHashMap) externalProtobufShrinkConfigs.LIZ).get(obj2);
                                            } else {
                                                externalProtobufShrinkConfigs.getClass();
                                                c1438550nQg = null;
                                            }
                                            JSONObject jSONObjectLIZ = c1438310nQI.LIZ(messageLIZ2, protoReader, c1438550nQg);
                                            Iterator<String> itKeys = jSONObjectLIZ.keys();
                                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                            while (itKeys.hasNext()) {
                                                String next = itKeys.next();
                                                jSONObject2.put(next, jSONObjectLIZ.get(next));
                                            }
                                        } else {
                                            C1438450nQW.LIZIZ(protoReader);
                                        }
                                    } else {
                                        ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs2 = c1438310nQI.LIZIZ;
                                        if (obj != null) {
                                            c1438550nQg2 = (C1438550nQg) ((LinkedHashMap) externalProtobufShrinkConfigs2.LIZ).get(obj);
                                        } else {
                                            externalProtobufShrinkConfigs2.getClass();
                                            c1438550nQg2 = null;
                                        }
                                        jSONObject.put("data", c1438310nQI.LIZ(messageLIZ3, protoReader, c1438550nQg2));
                                    }
                                }
                                protoReader.endMessage(jBeginMessage);
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("data message [");
                            sb.append(dataMessageName);
                            sb.append("] definition not found");
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalArgumentException(strRelease);
                        }
                    } else {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("message", protoResponseCreateFrom.header.message);
                        jSONObject3.put("prompts", protoResponseCreateFrom.header.prompts);
                        jSONObject3.put("alert", protoResponseCreateFrom.header.alert);
                        jSONObject.put("data", jSONObject3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("now", protoResponseCreateFrom.header.now);
                        jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject4);
                        if (str2 != null) {
                            messageLIZ = c1438310nQI.LIZ.LIZ(str2);
                        } else {
                            messageLIZ = null;
                        }
                        String str3 = protoResponseCreateFrom.header.extraJsonString;
                        if (messageLIZ != null && str3 != null && str3.length() != 0) {
                            JSONObject jSONObject5 = new JSONObject(str3);
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                jSONObject4.put(next2, jSONObject5.get(next2));
                            }
                        }
                    }
                    multiFormatResponse = new MultiFormatResponse(jSONObject) { // from class: X.0nDC
                        public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZJ;

                        @Override // com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.MultiFormatResponse
                        public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZ() {
                            return this.LIZJ;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(jSONObject);
                            Intrinsics.checkNotNullParameter(jSONObject, "raw");
                            this.LIZJ = PrefetchNetworkExecutorImpl.MultiFormatResponse.Format.Protobuf;
                        }
                    };
                } else {
                    "Decoder shouldn't be null".toString();
                    throw new IllegalArgumentException("Decoder shouldn't be null");
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[data_message_name] is required for pb prefetch. please complete prefetch config. url: ");
                sb2.append(str);
                String strRelease2 = StringBuilderCache.release(sb2);
                strRelease2.toString();
                throw new IllegalArgumentException(strRelease2);
            }
        } else {
            byte[] bArr3 = httpResponse.LJ;
            Intrinsics.checkNotNullExpressionValue(bArr3, "getBody(...)");
            final JSONObject jSONObject6 = new JSONObject(new String(bArr3, Charsets.UTF_8));
            multiFormatResponse = new MultiFormatResponse(jSONObject6) { // from class: X.0nDD
                public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZJ;

                @Override // com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.MultiFormatResponse
                public final PrefetchNetworkExecutorImpl.MultiFormatResponse.Format LIZ() {
                    return this.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(jSONObject6);
                    Intrinsics.checkNotNullParameter(jSONObject6, "raw");
                    this.LIZJ = PrefetchNetworkExecutorImpl.MultiFormatResponse.Format.JSON;
                }
            };
        }
        multiFormatResponse.setBody(httpResponse.LJ);
        multiFormatResponse.setStatusCode(httpResponse.LIZIZ);
        return multiFormatResponse;
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    @Deprecated(message = "Please implement the other 'post' method.")
    public final void post(String str, Map<String, String> map, String str2, JSONObject jSONObject, INetworkExecutor.Callback callback) {
        INetworkExecutor.DefaultImpls.post(this, str, map, str2, jSONObject, callback);
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void get(String url, Map<String, String> headers, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
        Object obj;
        Object obj2;
        Map<String, String> mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String str = mapEmptyMap.get("channel");
        ExternalProtobufMessageDefinitions.Companion companion = ExternalProtobufMessageDefinitions.LIZIZ;
        C1438310nQI c1438310nQI = null;
        if (str != null) {
            obj = companion.LIZLLL.get(str);
        } else {
            companion.getClass();
            obj = null;
        }
        ExternalProtobufShrinkConfigs.Companion companion2 = ExternalProtobufShrinkConfigs.LIZIZ;
        if (str != null) {
            obj2 = companion2.LIZLLL.get(str);
        } else {
            companion2.getClass();
            obj2 = null;
        }
        if (obj != null && obj2 != null) {
            c1438310nQI = new C1438310nQI((ExternalProtobufMessageDefinitions) obj, (ExternalProtobufShrinkConfigs) obj2);
        }
        Observable observableSubscribeOn = Observable.fromCallable(new ACallableS2S1400000_30(this, url, headers, mapEmptyMap, c1438310nQI, 1)).subscribeOn(Schedulers.io());
        if (!C633750Omg.LIZ.getValue().booleanValue()) {
            observableSubscribeOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread());
        }
        observableSubscribeOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, 765), 335), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, 766), 335));
    }

    @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor
    public final void post(String url, Map<String, String> headers, String mimeType, JSONObject body, boolean z, Map<String, String> map, INetworkExecutor.Callback callback) {
        Object obj;
        Object obj2;
        Map<String, String> mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String str = mapEmptyMap.get("channel");
        ExternalProtobufMessageDefinitions.Companion companion = ExternalProtobufMessageDefinitions.LIZIZ;
        C1438310nQI c1438310nQI = null;
        if (str != null) {
            obj = companion.LIZLLL.get(str);
        } else {
            companion.getClass();
            obj = null;
        }
        ExternalProtobufShrinkConfigs.Companion companion2 = ExternalProtobufShrinkConfigs.LIZIZ;
        if (str != null) {
            obj2 = companion2.LIZLLL.get(str);
        } else {
            companion2.getClass();
            obj2 = null;
        }
        if (obj != null && obj2 != null) {
            c1438310nQI = new C1438310nQI((ExternalProtobufMessageDefinitions) obj, (ExternalProtobufShrinkConfigs) obj2);
        }
        Observable observableSubscribeOn = Observable.fromCallable(new ACallableS1S1500000_30(this, url, headers, mapEmptyMap, c1438310nQI, body, 1)).subscribeOn(Schedulers.io());
        if (!C633750Omg.LIZ.getValue().booleanValue()) {
            observableSubscribeOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread());
        }
        observableSubscribeOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, 767), 335), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(callback, CameraPositionConfigMaxFrameSize.DEFAULT), 335));
    }
}
