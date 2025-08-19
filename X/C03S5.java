package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.MimeOverridingTypedOutputGenerator;
import com.bytedance.retrofit2.RequestBuilder;
import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.mime.AbsTypedOutput;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.ab.MimeOverridingTypedOutputOptAB;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03S5, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03S5 {
    public static TypedOutput LIZJ(String str, String str2) {
        TypedOutput typedOutputConvert = Utils.convert(RequestBody.create(MediaType.parse(str), str2));
        Intrinsics.checkNotNullExpressionValue(typedOutputConvert, "convert(...)");
        return typedOutputConvert;
    }

    public static TypedOutput LIZLLL(TypedOutput typedOutput, String str) {
        if (typedOutput instanceof TypedByteArray) {
            AbsTypedOutput absTypedOutput = (AbsTypedOutput) typedOutput;
            String strMimeType = absTypedOutput.mimeType();
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new TypedByteArray(strMimeType, bytes, absTypedOutput.fileName());
        }
        if (typedOutput instanceof RequestBuilder.MimeOverridingTypedOutput) {
            if (((Boolean) MimeOverridingTypedOutputOptAB.LIZ.getValue()).booleanValue()) {
                MimeOverridingTypedOutputGenerator mimeOverridingTypedOutputGenerator = MimeOverridingTypedOutputGenerator.INSTANCE;
                RequestBuilder.MimeOverridingTypedOutput mimeOverridingTypedOutput = (RequestBuilder.MimeOverridingTypedOutput) typedOutput;
                TypedOutput delegate = mimeOverridingTypedOutput.getDelegate();
                Intrinsics.checkNotNullExpressionValue(delegate, "getDelegate(...)");
                TypedOutput typedOutputLIZLLL = LIZLLL(delegate, str);
                String strMimeType2 = mimeOverridingTypedOutput.mimeType();
                Intrinsics.checkNotNullExpressionValue(strMimeType2, "mimeType(...)");
                return mimeOverridingTypedOutputGenerator.createMimeOverridingTypedOutput(typedOutputLIZLLL, strMimeType2);
            }
            String strMimeType3 = ((AbsTypedOutput) typedOutput).mimeType();
            Intrinsics.checkNotNullExpressionValue(strMimeType3, "mimeType(...)");
            return LIZJ(strMimeType3, str);
        }
        String strMimeType4 = typedOutput.mimeType();
        Intrinsics.checkNotNullExpressionValue(strMimeType4, "mimeType(...)");
        return LIZJ(strMimeType4, str);
    }

    public static TypedOutput LJ(TypedOutput typedOutput, Map map) throws IOException {
        if (typedOutput instanceof FormUrlEncodedTypedOutput) {
            FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                formUrlEncodedTypedOutput.addField((String) entry.getKey(), false, (String) entry.getValue(), false);
            }
            return formUrlEncodedTypedOutput;
        }
        Intrinsics.checkNotNullParameter(map, "<this>");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) entry2.getKey());
            sb.append('=');
            sb.append((String) entry2.getValue());
            arrayList.add(StringBuilderCache.release(sb));
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null);
        String strMimeType = typedOutput.mimeType();
        Intrinsics.checkNotNullExpressionValue(strMimeType, "mimeType(...)");
        return LIZJ(strMimeType, strJoinToString$default);
    }

    public static void LIZ(JSONObject jSONObject, FreeRideApiConfig freeRideApiConfig, Map map, Map map2) throws JSONException {
        JSONObject jSONObject2;
        List list;
        try {
            String paramsKey = freeRideApiConfig.getParamsKey();
            if (paramsKey == null) {
                return;
            }
            String strOptString = jSONObject.optString(paramsKey);
            Intrinsics.checkNotNull(strOptString);
            if (!StringsKt__StringsKt.isBlank(strOptString) && !freeRideApiConfig.getReWriteField()) {
                jSONObject2 = new JSONObject(strOptString);
            } else {
                jSONObject2 = new JSONObject();
            }
            if (Intrinsics.areEqual(freeRideApiConfig.getValueChangeType(), "V_String")) {
                map = C03S6.LIZJ(map);
            }
            for (Map.Entry entry : map.entrySet()) {
                if (map2 != null) {
                    list = (List) map2.get(entry.getKey());
                } else {
                    list = null;
                }
                C03S6.LIZ(jSONObject2, list, entry);
            }
            String url = freeRideApiConfig.getUrl();
            if (url == null) {
                return;
            }
            List<String> reportTimestampPath = C03B4.LIZ().getReportTimestampPath();
            if (reportTimestampPath != null && reportTimestampPath.contains(url)) {
                jSONObject2.put("report_timestamp", String.valueOf(System.currentTimeMillis()));
            }
            Object obj = jSONObject2;
            if (Intrinsics.areEqual(freeRideApiConfig.getChangeType(), "String")) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                obj = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            jSONObject.put(paramsKey, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.co.ne.bod", "appendJsonField", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(Map map, FreeRideApiConfig freeRideApiConfig, Map map2, Map map3) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject;
        List list;
        String strDecode;
        String paramsKey = freeRideApiConfig.getParamsKey();
        if (paramsKey == null) {
            return;
        }
        try {
            if (freeRideApiConfig.getUrlencodedSingleParams()) {
                String strEncode = URLEncoder.encode(paramsKey, "UTF-8");
                if (strEncode != null) {
                    paramsKey = strEncode;
                }
                String str = (String) ((LinkedHashMap) map).get(paramsKey);
                if (str == null || StringsKt__StringsKt.isBlank(str) || (strDecode = URLDecoder.decode(str, "UTF-8")) == null) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(strDecode);
                }
                for (Map.Entry entry : map2.entrySet()) {
                    if (map3 != null) {
                        list = (List) map3.get(entry.getKey());
                    } else {
                        list = null;
                    }
                    C03S6.LIZ(jSONObject, list, entry);
                }
                List<String> reportTimestampPath = C03B4.LIZ().getReportTimestampPath();
                if (reportTimestampPath != null && CollectionsKt___CollectionsKt.contains(reportTimestampPath, freeRideApiConfig.getUrl())) {
                    jSONObject.put("report_timestamp", String.valueOf(System.currentTimeMillis()));
                }
                map.put(paramsKey, URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8"));
                return;
            }
            for (Map.Entry entry2 : ((LinkedHashMap) C03S6.LIZIZ(map2)).entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
            List<String> reportTimestampPath2 = C03B4.LIZ().getReportTimestampPath();
            if (reportTimestampPath2 != null && CollectionsKt___CollectionsKt.contains(reportTimestampPath2, freeRideApiConfig.getUrl())) {
                map.put("report_timestamp", String.valueOf(System.currentTimeMillis()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.co.ne.bod", "appendUrlEncodeField", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
