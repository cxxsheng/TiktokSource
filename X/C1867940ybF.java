package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.internal.NetWorkApi;
import com.bytedance.ilasdk.jni.ABSettingManager;
import com.bytedance.ilasdk.jni.HTTPType;
import com.bytedance.ilasdk.jni.ILATagsResponse;
import com.bytedance.ilasdk.jni.ILATagsResponseVector;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.NetworkDelegate;
import com.bytedance.ilasdk.jni.RequestAction;
import com.bytedance.ilasdk.jni.SplitTextItem;
import com.bytedance.ilasdk.jni.SplitTextItemVector;
import com.bytedance.ilasdk.jni.SplitTextRequest;
import com.bytedance.ilasdk.jni.SplitTextRequestV2;
import com.bytedance.ilasdk.jni.SplitTextResponse;
import com.bytedance.ilasdk.jni.SplitTextResponseV2;
import com.bytedance.ilasdk.jni.StringStringMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.ilasdk.jni.StringVectorVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.FormBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ybF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867940ybF extends NetworkDelegate {
    public static final C1148550fsw LIZIZ = new C1148550fsw();
    public static volatile C1867940ybF LIZJ;
    public C1867820yb3 LIZ;

    @Override // com.bytedance.ilasdk.jni.NetworkDelegate
    public final SplitTextResponse requestSpiltText(SplitTextRequest request_params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(request_params, "request_params");
        SplitTextResponse splitTextResponse = new SplitTextResponse();
        try {
            LIZIZ(request_params, splitTextResponse);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.NetworkHelper", "requestSpiltText", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            splitTextResponse.setError_code_(-1);
            splitTextResponse.setError_msg_("未解析出关键词");
            splitTextResponse.setRequest_action_(RequestAction.FAILURE);
        }
        return splitTextResponse;
    }

    @Override // com.bytedance.ilasdk.jni.NetworkDelegate
    public final SplitTextResponseV2 requestSpiltTextV2(SplitTextRequestV2 request_params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(request_params, "request_params");
        SplitTextResponseV2 splitTextResponseV2 = new SplitTextResponseV2();
        try {
            LIZJ(request_params, splitTextResponseV2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.NetworkHelper", "requestSpiltTextV2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            splitTextResponseV2.setError_code_(-1);
            splitTextResponseV2.setError_msg_("未解析出关键词");
            splitTextResponseV2.setRequest_action_(RequestAction.FAILURE);
        }
        return splitTextResponseV2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0153  */
    @Override // com.bytedance.ilasdk.jni.NetworkDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ilasdk.jni.LocationResponse RequestParseLocation(com.bytedance.ilasdk.jni.ParseLocationRequest r18) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1867940ybF.RequestParseLocation(com.bytedance.ilasdk.jni.ParseLocationRequest):com.bytedance.ilasdk.jni.LocationResponse");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.retrofit2.SsResponse r10, com.bytedance.ilasdk.jni.LocationResponse r11) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1867940ybF.LIZ(com.bytedance.retrofit2.SsResponse, com.bytedance.ilasdk.jni.LocationResponse):void");
    }

    public static void LIZIZ(SplitTextRequest splitTextRequest, SplitTextResponse splitTextResponse) throws JSONException {
        Call<TypedInput> callDoPostInput;
        byte[] bytes;
        List<C0UC8> listLIZ;
        StringVectorVector stringVectorVector;
        TypedInput typedInputErrorBody;
        InputStream inputStreamIn;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(splitTextRequest.getUrl_(), linkedHashMap);
        StringStringMap params_map_ = splitTextRequest.getParams_map_();
        Intrinsics.checkNotNullExpressionValue(params_map_, "requestParams.params_map_");
        for (Map.Entry<String, String> entry : params_map_.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "it.key");
            String value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "it.value");
            linkedHashMap.put(key, value);
        }
        if (url != null) {
            String str = (String) url.first;
            String str2 = (String) url.second;
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
            if (c1775490wC8 != null) {
                int iSwigValue = LogSeverity.kLogInfo.swigValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request url = ");
                sb.append((Object) str);
                sb.append((Object) str2);
                c1775490wC8.print(iSwigValue, "ILA-Network", StringBuilderCache.release(sb));
            }
            NetWorkApi netWorkApi = (NetWorkApi) RetrofitUtils.createSsService(str, NetWorkApi.class);
            RequestContext requestContext = new RequestContext();
            requestContext.timeout_connect = 15000L;
            requestContext.timeout_read = 15000L;
            requestContext.timeout_write = 15000L;
            ArrayList arrayList = new ArrayList();
            StringStringMap header_map_ = splitTextRequest.getHeader_map_();
            Intrinsics.checkNotNullExpressionValue(header_map_, "requestParams.header_map_");
            for (Map.Entry<String, String> entry2 : header_map_.entrySet()) {
                arrayList.add(new Header(entry2.getKey(), entry2.getValue()));
            }
            int i = 0;
            FormBody formBodyBuild = null;
            if (splitTextRequest.getData() != null) {
                FormBody.Builder builder = new FormBody.Builder();
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                StringVector data = splitTextRequest.getData();
                Intrinsics.checkNotNullExpressionValue(data, "requestParams.data");
                Iterator<String> it = data.iterator();
                while (it.hasNext()) {
                    String it2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    jSONArray.put(StringsKt__StringsKt.trim((CharSequence) it2).toString());
                }
                jSONObject.put("sents", jSONArray);
                jSONObject.put("pssg_mode", false);
                jSONObject.put("threshold", 0.3d);
                jSONObject.put("return_num", 5);
                builder.add("conf", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                builder.add("algorithms", "get_kps_scores");
                formBodyBuild = builder.build();
            }
            if (splitTextRequest.getHttpType_() == HTTPType.GET) {
                if (formBodyBuild == null) {
                    i = 0;
                    callDoPostInput = netWorkApi.doGetInput(false, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, requestContext);
                } else {
                    callDoPostInput = netWorkApi.doGetInput(false, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, formBodyBuild, requestContext);
                }
            } else if (formBodyBuild == null) {
                callDoPostInput = netWorkApi.doPostInput(UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, requestContext);
            } else {
                callDoPostInput = netWorkApi.doPostInput(UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, formBodyBuild, requestContext);
            }
            Request request = callDoPostInput.request();
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC82 = ILASDKImpl.LJIIJJI;
            if (c1775490wC82 != null) {
                int iSwigValue2 = LogSeverity.kLogInfo.swigValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request url: ");
                sb2.append((Object) request.getUrl());
                sb2.append(" \n");
                c1775490wC82.print(iSwigValue2, "ILA-Network", StringBuilderCache.release(sb2));
            }
            SsResponse<TypedInput> ssResponseExecute = callDoPostInput.execute();
            if (ssResponseExecute == null || (ssResponseExecute.code() != 200 ? ssResponseExecute == null || (typedInputErrorBody = ssResponseExecute.errorBody()) == null : ssResponseExecute == null || (typedInputErrorBody = ssResponseExecute.body()) == null) || (inputStreamIn = typedInputErrorBody.in()) == null || (bytes = ByteStreamsKt.readBytes(inputStreamIn)) == null) {
                bytes = new byte[i];
            }
            C01OA c01oa = (C01OA) GsonProtectorUtils.fromJson(new Gson(), new String(bytes, Charsets.UTF_8), C01OA.class);
            Integer numLIZIZ = c01oa.LIZIZ();
            String str3 = "";
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                C365801Nl c365801NlLIZ = c01oa.LIZ();
                if (c365801NlLIZ != null && (listLIZ = c365801NlLIZ.LIZ()) != null) {
                    if (!listLIZ.isEmpty()) {
                        SplitTextItemVector splitTextItemVector = new SplitTextItemVector();
                        String strLIZ = ((C0UC8) CollectionsKt___CollectionsKt.first((List) listLIZ)).LIZ();
                        if (strLIZ != null && strLIZ.length() != 0) {
                            C083H c083h = (C083H) GsonProtectorUtils.fromJson(new Gson(), strLIZ, C083H.class);
                            SplitTextItem splitTextItem = new SplitTextItem();
                            List<List<String>> listLIZ2 = c083h.LIZ();
                            if (listLIZ2 == null) {
                                stringVectorVector = new StringVectorVector();
                            } else {
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                                Iterator<T> it3 = listLIZ2.iterator();
                                while (it3.hasNext()) {
                                    List list = (List) it3.next();
                                    StringVector stringVector = new StringVector();
                                    stringVector.addAll(list);
                                    arrayList2.add(stringVector);
                                }
                                stringVectorVector = new StringVectorVector();
                                new StringVector();
                                stringVectorVector.addAll(arrayList2);
                            }
                            splitTextItem.setWords(stringVectorVector);
                            splitTextItemVector.add(splitTextItem);
                        }
                        splitTextResponse.setWordsList(splitTextItemVector);
                        splitTextResponse.setError_code_(i);
                        splitTextResponse.setError_msg_("");
                        splitTextResponse.setRequest_action_(RequestAction.SUCCESS);
                    } else {
                        splitTextResponse.setError_code_(-1);
                        splitTextResponse.setError_msg_("未解析出关键词");
                        splitTextResponse.setRequest_action_(RequestAction.SUCCESS);
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                splitTextResponse.setError_code_(-1);
                splitTextResponse.setError_msg_("未解析出关键词");
                splitTextResponse.setRequest_action_(RequestAction.SUCCESS);
                return;
            }
            splitTextResponse.setError_code_(C1775970wCu.LIZ(c01oa.LIZIZ()));
            String strLIZJ = c01oa.LIZJ();
            if (strLIZJ != null) {
                str3 = strLIZJ;
            }
            splitTextResponse.setError_msg_(str3);
            return;
        }
        throw new IllegalArgumentException("parse url occur exception");
    }

    public static void LIZJ(SplitTextRequestV2 splitTextRequestV2, SplitTextResponseV2 splitTextResponseV2) throws JSONException {
        Call<TypedInput> callDoPostInput;
        byte[] bytes;
        int i;
        List<C0UC8> listLIZ;
        JSONArray jSONArray;
        TypedInput typedInputErrorBody;
        InputStream inputStreamIn;
        String algorithms_;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair<String, String> url = UrlUtils.parseUrl(splitTextRequestV2.getUrl_(), linkedHashMap);
        StringStringMap params_map_ = splitTextRequestV2.getParams_map_();
        Intrinsics.checkNotNullExpressionValue(params_map_, "requestParams.params_map_");
        for (Map.Entry<String, String> entry : params_map_.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "it.key");
            String value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "it.value");
            linkedHashMap.put(key, value);
        }
        if (url != null) {
            String str = (String) url.first;
            String str2 = (String) url.second;
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC8 = ILASDKImpl.LJIIJJI;
            if (c1775490wC8 != null) {
                int iSwigValue = LogSeverity.kLogInfo.swigValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request url = ");
                sb.append((Object) str);
                sb.append((Object) str2);
                c1775490wC8.print(iSwigValue, "ILA-Network", StringBuilderCache.release(sb));
            }
            NetWorkApi netWorkApi = (NetWorkApi) RetrofitUtils.createSsService(str, NetWorkApi.class);
            RequestContext requestContext = new RequestContext();
            requestContext.timeout_connect = 15000L;
            requestContext.timeout_read = 15000L;
            requestContext.timeout_write = 15000L;
            ArrayList arrayList = new ArrayList();
            StringStringMap header_map_ = splitTextRequestV2.getHeader_map_();
            Intrinsics.checkNotNullExpressionValue(header_map_, "requestParams.header_map_");
            for (Map.Entry<String, String> entry2 : header_map_.entrySet()) {
                arrayList.add(new Header(entry2.getKey(), entry2.getValue()));
            }
            FormBody formBodyBuild = null;
            if (splitTextRequestV2.getText_() != null) {
                if (ABSettingManager.instance().EnableTopicFollowCode()) {
                    algorithms_ = splitTextRequestV2.getAlgorithms_();
                    Intrinsics.checkNotNullExpressionValue(algorithms_, "requestParams.algorithms_");
                } else if (ABSettingManager.instance().EnableC1500()) {
                    algorithms_ = "query_analysis_c1500";
                } else {
                    algorithms_ = "query_analysis";
                }
                FormBody.Builder builder = new FormBody.Builder();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("text", splitTextRequestV2.getText_());
                jSONObject.put("local_time", splitTextRequestV2.getLocal_time_());
                jSONObject.put("use_gpt", splitTextRequestV2.getUse_gpt_());
                jSONObject.put("exclude_subjective", splitTextRequestV2.getExclude_subjective_());
                builder.add("conf", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                builder.add("algorithms", algorithms_);
                formBodyBuild = builder.build();
            }
            if (splitTextRequestV2.getHttpType_() == HTTPType.GET) {
                if (formBodyBuild == null) {
                    callDoPostInput = netWorkApi.doGetInput(false, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, requestContext);
                } else {
                    callDoPostInput = netWorkApi.doGetInput(false, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, formBodyBuild, requestContext);
                }
            } else if (formBodyBuild == null) {
                callDoPostInput = netWorkApi.doPostInput(UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, requestContext);
            } else {
                callDoPostInput = netWorkApi.doPostInput(UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap, arrayList, formBodyBuild, requestContext);
            }
            Request request = callDoPostInput.request();
            ILASDKImpl.LIZIZ.getClass();
            C1775490wC8 c1775490wC82 = ILASDKImpl.LJIIJJI;
            if (c1775490wC82 != null) {
                int iSwigValue2 = LogSeverity.kLogInfo.swigValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request url: ");
                sb2.append((Object) request.getUrl());
                sb2.append(" \n");
                c1775490wC82.print(iSwigValue2, "ILA-Network", StringBuilderCache.release(sb2));
            }
            SsResponse<TypedInput> ssResponseExecute = callDoPostInput.execute();
            int use_gpt_ = splitTextRequestV2.getUse_gpt_();
            if (ssResponseExecute == null || (ssResponseExecute.code() != 200 ? ssResponseExecute == null || (typedInputErrorBody = ssResponseExecute.errorBody()) == null : ssResponseExecute == null || (typedInputErrorBody = ssResponseExecute.body()) == null) || (inputStreamIn = typedInputErrorBody.in()) == null || (bytes = ByteStreamsKt.readBytes(inputStreamIn)) == null) {
                bytes = new byte[0];
            }
            C01OA c01oa = (C01OA) GsonProtectorUtils.fromJson(new Gson(), new String(bytes, Charsets.UTF_8), C01OA.class);
            Integer numLIZIZ = c01oa.LIZIZ();
            String str3 = "";
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                C365801Nl c365801NlLIZ = c01oa.LIZ();
                if (c365801NlLIZ != null && (listLIZ = c365801NlLIZ.LIZ()) != null) {
                    if (!listLIZ.isEmpty()) {
                        String strLIZ = ((C0UC8) CollectionsKt___CollectionsKt.first((List) listLIZ)).LIZ();
                        if (strLIZ != null) {
                            JSONObject jSONObject2 = new JSONObject(strLIZ);
                            new JSONArray();
                            if (!ABSettingManager.instance().EnableC1500() && use_gpt_ != 1) {
                                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "c300_tags");
                                Intrinsics.checkNotNullExpressionValue(jSONArray, "json.getJSONArray(\"c300_tags\")");
                            } else {
                                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "target_tags");
                                Intrinsics.checkNotNullExpressionValue(jSONArray, "json.getJSONArray(\"target_tags\")");
                            }
                            int size = JsonExtKt.toList(jSONArray).size();
                            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "dates");
                            Intrinsics.checkNotNullExpressionValue(jSONArray2, "json.getJSONArray(\"dates\")");
                            List<Object> list = JsonExtKt.toList(jSONArray2);
                            JSONArray jSONArray3 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "locations");
                            Intrinsics.checkNotNullExpressionValue(jSONArray3, "json.getJSONArray(\"locations\")");
                            List<Object> list2 = JsonExtKt.toList(jSONArray3);
                            JSONArray jSONArray4 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "functions");
                            Intrinsics.checkNotNullExpressionValue(jSONArray4, "json.getJSONArray(\"functions\")");
                            List<Object> list3 = JsonExtKt.toList(jSONArray4);
                            JSONArray jSONArray5 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "keywords");
                            Intrinsics.checkNotNullExpressionValue(jSONArray5, "json.getJSONArray(\"keywords\")");
                            List<Object> list4 = JsonExtKt.toList(jSONArray5);
                            ILATagsResponseVector iLATagsResponseVector = new ILATagsResponseVector();
                            int i2 = 0;
                            while (i2 < size) {
                                int i3 = i2 + 1;
                                JSONArray jSONArray6 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i2);
                                String string = JSONArrayProtectorUtils.getString(jSONArray6, 0);
                                double d = JSONArrayProtectorUtils.getDouble(jSONArray6, 1);
                                ILATagsResponse iLATagsResponse = new ILATagsResponse();
                                iLATagsResponse.setName_(string);
                                iLATagsResponse.setScore_((float) d);
                                iLATagsResponseVector.add(iLATagsResponse);
                                i2 = i3;
                            }
                            splitTextResponseV2.setTarget_tags_(iLATagsResponseVector);
                            splitTextResponseV2.setDates_(new StringVector(list));
                            splitTextResponseV2.setLocations_(new StringVector(list2));
                            splitTextResponseV2.setFunctions_(new StringVector(list3));
                            splitTextResponseV2.setKeywords_(new StringVector(list4));
                        }
                        splitTextResponseV2.setError_code_(0);
                        splitTextResponseV2.setError_msg_("");
                        splitTextResponseV2.setRequest_action_(RequestAction.SUCCESS);
                        i = -1;
                    } else {
                        i = -1;
                        splitTextResponseV2.setError_code_(-1);
                        splitTextResponseV2.setError_msg_("未解析出关键词");
                        splitTextResponseV2.setRequest_action_(RequestAction.SUCCESS);
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                } else {
                    i = -1;
                }
                splitTextResponseV2.setError_code_(i);
                splitTextResponseV2.setError_msg_("未解析出关键词");
                splitTextResponseV2.setRequest_action_(RequestAction.SUCCESS);
                return;
            }
            splitTextResponseV2.setError_code_(C1775970wCu.LIZ(c01oa.LIZIZ()));
            String strLIZJ = c01oa.LIZJ();
            if (strLIZJ != null) {
                str3 = strLIZJ;
            }
            splitTextResponseV2.setError_msg_(str3);
            return;
        }
        throw new IllegalArgumentException("parse url occur exception");
    }
}
