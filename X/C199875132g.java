package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.132g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199875132g {
    public static final Aweme LIZ(SmartInputData smartInputData) {
        Intrinsics.checkNotNullParameter(smartInputData, "<this>");
        Object obj = smartInputData.LJII;
        if (obj != null && (obj instanceof Aweme)) {
            return (Aweme) obj;
        }
        return null;
    }

    public static final Aweme LIZJ(SmartInputData smartInputData) {
        Intrinsics.checkNotNullParameter(smartInputData, "<this>");
        Object obj = smartInputData.LJII;
        if (obj != null && (obj instanceof List)) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) obj);
            if (objFirstOrNull instanceof Aweme) {
                return (Aweme) objFirstOrNull;
            }
            return null;
        }
        return null;
    }

    public static final String LJ(SmartSceneConfig smartSceneConfig) {
        Intrinsics.checkNotNullParameter(smartSceneConfig, "<this>");
        SmartSdkConfig sdkConfig = smartSceneConfig.getSdkConfig();
        if (sdkConfig != null && sdkConfig.getPitayaMlConfig() != null) {
            return "pitaya-ml";
        }
        SmartSdkConfig sdkConfig2 = smartSceneConfig.getSdkConfig();
        if (sdkConfig2 != null && sdkConfig2.getMlSdkConfig() != null) {
            return "mlsdk";
        }
        SmartSdkConfig sdkConfig3 = smartSceneConfig.getSdkConfig();
        if (sdkConfig3 != null && sdkConfig3.getPitayaConfig() != null) {
            return "pitaya";
        }
        return null;
    }

    public static final String LJIIJ(SmartInputData smartInputData) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(smartInputData, "<this>");
        String str5 = smartInputData.LIZ;
        if (str5 != null) {
            return str5;
        }
        Aweme awemeLIZ = LIZ(smartInputData);
        if (awemeLIZ != null) {
            String aid = awemeLIZ.getAid();
            if (aid == null) {
                return "";
            }
            return aid;
        }
        Map<String, Object> map = smartInputData.LJ;
        if (map != null) {
            HashMap map2 = (HashMap) map;
            if (map2.containsKey("product_id")) {
                Object obj = map2.get("product_id");
                if (!(obj instanceof String) || (str4 = (String) obj) == null) {
                    return "";
                }
                return str4;
            }
            if (map2.containsKey("room_id")) {
                Object obj2 = map2.get("room_id");
                if (!(obj2 instanceof String) || (str3 = (String) obj2) == null) {
                    return "";
                }
                return str3;
            }
        }
        Map<String, Object> map3 = smartInputData.LIZLLL;
        if (map3 != null) {
            if (map3.containsKey("product_id")) {
                Object obj3 = map3.get("product_id");
                if (!(obj3 instanceof String) || (str2 = (String) obj3) == null) {
                    return "";
                }
                return str2;
            }
            if (map3.containsKey("room_id")) {
                Object obj4 = map3.get("room_id");
                if ((obj4 instanceof String) && (str = (String) obj4) != null) {
                    return str;
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIIZ(com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig r13) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r3 = LJ(r13)
            r1 = 0
            if (r3 == 0) goto L37
            int r2 = r3.hashCode()
            r0 = -987979858(0xffffffffc51c9fae, float:-2505.98)
            if (r2 == r0) goto L38
            r0 = 103994939(0x632d63b, float:3.363547E-35)
            if (r2 == r0) goto L51
            r0 = 502976542(0x1dfad01e, float:6.6389637E-21)
            if (r2 != r0) goto Lbe
            java.lang.String r0 = "pitaya-ml"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lbe
            com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig r0 = r13.getSdkConfig()
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.ml.infra.PitayaMlConfig r0 = r0.getPitayaMlConfig()
            if (r0 == 0) goto L37
            java.lang.String r1 = r0.getBusinessName()
        L37:
            return r1
        L38:
            java.lang.String r0 = "pitaya"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lbe
            com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig r0 = r13.getSdkConfig()
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.ml.infra.PitayaConfig r0 = r0.getPitayaConfig()
            if (r0 == 0) goto L37
            java.lang.String r1 = r0.getBusinessName()
            return r1
        L51:
            java.lang.String r0 = "mlsdk"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lbe
            com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig r0 = r13.getSdkConfig()
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.ml.infra.MlSdkConfig r0 = r0.getMlSdkConfig()
            if (r0 == 0) goto L69
            java.lang.String r1 = r0.getPackageUrl()
        L69:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r4 = "substring(...)"
            r3 = -1
            java.lang.String r7 = ""
            if (r0 != 0) goto La2
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> L96
            r0.<init>(r1)     // Catch: java.net.MalformedURLException -> L96
            java.lang.String r8 = r0.getPath()     // Catch: java.net.MalformedURLException -> L96
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.net.MalformedURLException -> L96
            r9 = 47
            r10 = 0
            r12 = 6
            r13 = 0
            r11 = r10
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r8, r9, r10, r11, r12, r13)     // Catch: java.net.MalformedURLException -> L96
            if (r0 == r3) goto La2
            int r0 = r0 + 1
            java.lang.String r8 = r8.substring(r0)     // Catch: java.net.MalformedURLException -> L96
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r4)     // Catch: java.net.MalformedURLException -> L96
            goto La3
        L96:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.aw.ml.com.mla2"
            java.lang.String r2 = "gna"
            java.lang.String r1 = "java/net/MalformedURLException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
        La2:
            r8 = r7
        La3:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto Lbd
            java.lang.String r9 = "."
            r10 = 0
            r12 = 6
            r13 = 0
            r11 = r10
            int r0 = kotlin.text.StringsKt.indexOf$default(r8, r9, r10, r11, r12, r13)
            if (r0 == r3) goto Lbd
            java.lang.String r1 = r8.substring(r10, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            return r1
        Lbd:
            return r7
        Lbe:
            java.lang.String r1 = "unknown"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199875132g.LJIIIZ(com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3 A[Catch: Exception -> 0x00bd, TryCatch #0 {Exception -> 0x00bd, blocks: (B:23:0x0048, B:25:0x004c, B:27:0x0050, B:29:0x0054, B:30:0x0058, B:32:0x005f, B:33:0x0060, B:35:0x0064, B:37:0x006d, B:39:0x0075, B:41:0x007f, B:42:0x0081, B:43:0x0083, B:47:0x008a, B:48:0x008b, B:49:0x008c, B:51:0x00a1, B:53:0x00a9, B:55:0x00b3, B:56:0x00b5, B:57:0x00b7, B:31:0x0059), top: B:116:0x0048, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig LJIIJJI(com.ss.ugc.clientai.core.api.SmartServiceConfig r9) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199875132g.LJIIJJI(com.ss.ugc.clientai.core.api.SmartServiceConfig):com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig");
    }

    public static final Aweme LIZIZ(SmartInputData smartInputData, int i) {
        Intrinsics.checkNotNullParameter(smartInputData, "<this>");
        Object obj = smartInputData.LJII;
        if (obj != null && (obj instanceof List)) {
            Object orNull = CollectionsKt___CollectionsKt.getOrNull((List) obj, i);
            if (orNull instanceof Aweme) {
                return (Aweme) orNull;
            }
            return null;
        }
        return null;
    }

    public static final SmartInputData LJFF(Object obj, String str) {
        Intrinsics.checkNotNullParameter(SmartInputData.LJIIIZ, "<this>");
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        smartInputData.LJII = obj;
        smartInputData.LIZIZ = str;
        return smartInputData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJII(String logTag, SmartInputData smartInputData) {
        String str;
        String simpleName;
        Intrinsics.checkNotNullParameter(smartInputData, "<this>");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Map<String, Object> map = smartInputData.LJ;
        if (map != null) {
            Map<String, Object> mapLIZLLL = smartInputData.LIZLLL();
            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                if (!(entry.getValue() instanceof Aweme) && !(entry.getValue() instanceof User)) {
                    mapLIZLLL.put(entry.getKey(), entry.getValue());
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fillFeatures ignore important, key:");
                    sb.append((String) entry.getKey());
                    sb.append(" value:");
                    Object value = entry.getValue();
                    if (value != null) {
                        simpleName = value.getClass().getSimpleName();
                    } else {
                        simpleName = null;
                    }
                    sb.append(simpleName);
                    StringBuilderCache.release(sb);
                }
            }
        }
        Map<String, Object> map2 = smartInputData.LIZLLL;
        if (map2 != null && !map2.containsKey("enter_type") && (str = smartInputData.LIZIZ) != null) {
            map2.put("enter_type", str);
        }
    }

    public static final void LJIIIIZZ(SmartOutputData smartOutputData, String multiName, SmartOutputData multiResult) {
        Intrinsics.checkNotNullParameter(smartOutputData, "<this>");
        Intrinsics.checkNotNullParameter(multiName, "multiName");
        Intrinsics.checkNotNullParameter(multiResult, "multiResult");
        Map<String, Object> map = multiResult.LIZLLL;
        boolean z = false;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof SmartOutputData) {
                    String key = entry.getKey();
                    if (smartOutputData.getExtData(key) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(key);
                        sb.append('.');
                        sb.append(multiName);
                        key = StringBuilderCache.release(sb);
                    }
                    smartOutputData.LIZLLL(value, key);
                    z = true;
                }
            }
            if (z) {
                return;
            }
        }
        smartOutputData.LIZLLL(multiResult, multiName);
    }

    public static final JSONObject LIZLLL(SmartInputData smartInputData, String logTag, InputFeaturesConfig inputFeaturesConfig) throws JSONException {
        boolean ignoreZeroOrEmpty;
        Set<String> featureFilterKeySet;
        Float fValueOf;
        Object obj;
        Number number;
        Intrinsics.checkNotNullParameter(smartInputData, "<this>");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Object jSONObject = smartInputData.LJII;
        if (!(jSONObject instanceof JSONObject) || jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (inputFeaturesConfig != null) {
            ignoreZeroOrEmpty = inputFeaturesConfig.getIgnoreZeroOrEmpty();
            featureFilterKeySet = inputFeaturesConfig.getFeatureFilterKeySet();
        } else {
            ignoreZeroOrEmpty = false;
            featureFilterKeySet = null;
        }
        Map<String, Object> map = smartInputData.LIZLLL;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (!(value instanceof Aweme) && !(value instanceof User)) {
                    if (ignoreZeroOrEmpty) {
                        if ((value instanceof Number) && (number = (Number) value) != null) {
                            fValueOf = Float.valueOf(number.floatValue());
                        } else {
                            fValueOf = null;
                        }
                        if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                            if (value instanceof String) {
                                obj = value;
                            } else {
                                obj = null;
                            }
                            if (Intrinsics.areEqual(obj, "")) {
                            }
                        }
                    }
                    if (featureFilterKeySet == null || featureFilterKeySet.contains(entry.getKey())) {
                        if (value != null) {
                            if (C19940112tI.LIZLLL(value)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("dataToJson isNaNorInfiniteNumber featureName:");
                                sb.append(entry.getKey());
                                sb.append(", value:");
                                sb.append(value);
                                StringBuilderCache.release(sb);
                            } else {
                                ((JSONObject) jSONObject).putOpt(entry.getKey(), JSONObject.wrap(value));
                            }
                        }
                    }
                }
            }
        }
        float[] fArr = smartInputData.LJFF;
        if (fArr != null) {
            JSONArray jSONArray = new JSONArray();
            for (float f : fArr) {
                jSONArray.put(Float.valueOf(f));
            }
            ((JSONObject) jSONObject).putOpt("inputParams", jSONArray);
        }
        return (JSONObject) jSONObject;
    }

    public static final JSONObject LJIIL(SmartOutputData smartOutputData, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        SmartOutputData smartOutputData2;
        float fFloatValue;
        Object obj;
        float fFloatValue2;
        Intrinsics.checkNotNullParameter(smartOutputData, "<this>");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        String label = smartOutputData.getLabel();
        if (label != null) {
            jSONObject.putOpt("s_result", label);
            Float fLIZ = smartOutputData.LIZ();
            if (fLIZ != null) {
                fFloatValue2 = fLIZ.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            jSONObject.putOpt("label_score", Float.valueOf(fFloatValue2));
        }
        Float value = smartOutputData.getValue();
        if (value != null || (value = smartOutputData.LIZ()) != null) {
            jSONObject.putOpt("f_result", Float.valueOf(value.floatValue()));
        }
        Map<String, Float> map = smartOutputData.LIZIZ;
        if (map != null) {
            for (Map.Entry<String, Float> entry : map.entrySet()) {
                jSONObject2.putOpt(entry.getKey(), entry.getValue());
            }
        }
        Map<String, Object> map2 = smartOutputData.LIZLLL;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                Object value2 = entry2.getValue();
                if ((value2 instanceof SmartOutputData) && (smartOutputData2 = (SmartOutputData) value2) != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putOpt("error_code", Integer.valueOf(smartOutputData2.getErrorCode()));
                    Map<String, Object> map3 = smartOutputData2.LIZLLL;
                    if (map3 != null && (obj = map3.get("target")) != null) {
                        jSONObject3.putOpt("target", obj);
                    }
                    Float value3 = smartOutputData2.getValue();
                    if (value3 != null) {
                        jSONObject3.putOpt("value", Float.valueOf(value3.floatValue()));
                    }
                    String label2 = smartOutputData2.getLabel();
                    if (label2 != null) {
                        jSONObject3.putOpt("label", label2);
                        Float fLIZ2 = smartOutputData2.LIZ();
                        if (fLIZ2 != null) {
                            fFloatValue = fLIZ2.floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        jSONObject3.putOpt("label_score", Float.valueOf(fFloatValue));
                    }
                    Map<String, Float> map4 = smartOutputData2.LIZIZ;
                    if (map4 != null) {
                        for (Map.Entry<String, Float> entry3 : map4.entrySet()) {
                            jSONObject3.putOpt(entry3.getKey(), entry3.getValue());
                        }
                    }
                    jSONObject2.putOpt(entry2.getKey(), jSONObject3);
                } else if (entry2.getValue() != null) {
                    jSONObject2.putOpt(entry2.getKey(), JSONObject.wrap(entry2.getValue()));
                }
            }
        }
        if (jSONObject2.length() > 0) {
            jSONObject.putOpt("ext_data", jSONObject2);
        }
        return jSONObject;
    }
}
