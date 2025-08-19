package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.ResourceConfig;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.0poi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530330poi {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJII(String str) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("/hunter_preload.json");
            return StringBuilderCache.release(sb);
        }
        return "hunter_preload.json";
    }

    public static Pair LIZ(String str) {
        boolean z;
        Pair pair;
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("surl");
        if (queryParameter == null || queryParameter.length() == 0) {
            queryParameter = str;
        }
        String strLIZ = C615000NxX.LIZ(queryParameter);
        if (queryParameter.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && strLIZ.length() > 0) {
            Integer numValueOf = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) queryParameter, '?', 0, false, 6, (Object) null));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                queryParameter = queryParameter.substring(0, numValueOf.intValue());
                Intrinsics.checkNotNullExpressionValue(queryParameter, "substring(...)");
            }
            Integer numValueOf2 = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) queryParameter, '#', 0, false, 6, (Object) null));
            if (numValueOf2.intValue() != -1) {
                queryParameter = queryParameter.substring(0, numValueOf2.intValue());
                Intrinsics.checkNotNullExpressionValue(queryParameter, "substring(...)");
            }
            if (!StringsKt__StringsKt.endsWith$default((CharSequence) strLIZ, '/', false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append('/');
                strLIZ = StringBuilderCache.release(sb);
            }
            Integer numValueOf3 = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) queryParameter, strLIZ, 0, false, 6, (Object) null));
            if (numValueOf3.intValue() != -1) {
                String strSubstring = queryParameter.substring(numValueOf3.intValue() + strLIZ.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Integer numValueOf4 = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, '/', 0, false, 6, (Object) null));
                if (numValueOf4.intValue() != -1) {
                    int iIntValue = numValueOf4.intValue();
                    String strSubstring2 = strSubstring.substring(0, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String strSubstring3 = strSubstring.substring(iIntValue + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    String strLJII = LJII(strSubstring3);
                    if (strLJII != null && (!StringsKt__StringsKt.isBlank(strSubstring2)) && (!StringsKt__StringsKt.isBlank(strLJII)) && (pair = TuplesKt.to(strSubstring2, strLJII)) != null) {
                        return pair;
                    }
                }
            }
        }
        String queryParameter2 = uri.getQueryParameter("channel");
        String queryParameter3 = uri.getQueryParameter("bundle");
        if (queryParameter2 == null || queryParameter2.length() == 0 || queryParameter3 == null || queryParameter3.length() == 0) {
            return null;
        }
        return TuplesKt.to(queryParameter2, LJII(queryParameter3));
    }

    public static void LIZJ(String str, JSONObject jSONObject) {
        Schedulers.io().scheduleDirect(new RunnableC2124208Dt(str, null, jSONObject));
    }

    public static Uri LJIIIIZZ(Uri uri, Map map) {
        if (uri == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (map == null) {
            return builderBuildUpon.build();
        }
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderBuildUpon.build();
    }

    public static void LJ(String str, JSONArray jSONArray) throws Throwable {
        String queryParameter;
        Forest forest = ForestLoader.INSTANCE.getDefault();
        if (forest == null || (queryParameter = Uri.parse(str).getQueryParameter("surl")) == null) {
            return;
        }
        if (jSONArray == null) {
            forest.preload(new PreloadConfig(new ResourceConfig(queryParameter, true, (Long) null, false, NetWorker.TTNet), PreloadType.LYNX, null), (String) null, (String) null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(linkedHashMap, (Map<String, Object>) 103);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            aLambdaS915S0100000_31.invoke(jSONObject);
        }
        forest.preload(new PreloadConfig(new ResourceConfig(queryParameter, true, (Long) null, false, NetWorker.TTNet), PreloadType.LYNX, linkedHashMap), (String) null, (String) null);
    }

    public static Object LIZIZ(Object obj, String str) throws JSONException {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || obj == null) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).opt(str);
        }
        if (obj instanceof JSONArray) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull == null || (iIntValue3 = intOrNull.intValue()) < 0 || iIntValue3 >= ((JSONArray) obj).length()) {
                return null;
            }
            return ((JSONArray) obj).get(iIntValue3);
        }
        if (obj instanceof Object[]) {
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull2 == null || (iIntValue2 = intOrNull2.intValue()) < 0 || iIntValue2 >= ((Object[]) obj).length) {
                return null;
            }
            return ((Object[]) obj)[iIntValue2];
        }
        if (obj instanceof List) {
            Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
            if (intOrNull3 == null || (iIntValue = intOrNull3.intValue()) < 0 || iIntValue >= ((List) obj).size()) {
                return null;
            }
            return ((List) obj).get(iIntValue);
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        if (!(obj instanceof String)) {
            return null;
        }
        Object objNextValue = new JSONTokener((String) obj).nextValue();
        if (objNextValue instanceof String) {
            return null;
        }
        return LIZIZ(objNextValue, str);
    }

    public static JSONObject LJI(String str, String str2, JSONObject jSONObject) {
        if (TextUtils.equals(str2, UGCMonitor.TYPE_VIDEO)) {
            PreloaderURLItem preloaderURLItem = new PreloaderURLItem(String.valueOf(str.hashCode()), (String) null, 5242880L, new String[]{str});
            preloaderURLItem.setPriorityLevel(0);
            preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.13Xr
                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                    Error error = preLoaderItemCallBackInfo.preloadError;
                    if (error != null) {
                        error.toString();
                    }
                }
            });
            TTVideoEngine.addTask(preloaderURLItem);
            return null;
        }
        jSONObject.put("url", str);
        return new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025c A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r22, org.json.JSONObject r23, boolean r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1530330poi.LJFF(java.lang.String, org.json.JSONObject, boolean):void");
    }

    public static void LIZLLL(String str, String str2, boolean z, JSONObject jSONObject) {
        if (str2 != null && str2.length() != 0) {
            if (str != null && str.length() != 0) {
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"surl", "channel", "bundle"});
                Uri uri = Uri.parse(str);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderBuildUpon = Uri.parse("aweme://lynxview/?").buildUpon();
                Intrinsics.checkNotNull(queryParameterNames);
                for (String str3 : queryParameterNames) {
                    if (!listListOf.contains(str3)) {
                        builderBuildUpon.appendQueryParameter(str3, uri.getQueryParameter(str3));
                    }
                }
                builderBuildUpon.appendQueryParameter("surl", str2);
                str2 = builderBuildUpon.build().toString();
            }
        } else {
            str2 = null;
        }
        LJFF(str2, jSONObject, z);
    }
}
