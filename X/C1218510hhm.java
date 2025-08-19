package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.optimize.statistics.IMonitorHookV2;
import com.optimize.statistics.ImageTraceListener;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0hhm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218510hhm implements ImageTraceListener, IMonitorHookV2 {
    public static boolean LIZJ;
    public static final C1218510hhm LIZ = new C1218510hhm();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"poi_head_image", "trip_poi_head_image", "poi_coi_grid_image", "poi_coi_single_feed_image", "poi_coi_dynamic_icon_image", "poi_ugc_flow_feed_photo", "poi_city_feed"});
    public static final ConcurrentHashMap<String, C0E4F> LIZLLL = new ConcurrentHashMap<>();

    @Override // com.optimize.statistics.ImageTraceListener
    public final void imageNetCallBack(long j, long j2, String str, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject) {
    }

    public static String LIZ(String str, String str2) {
        List<String> listEmptyList;
        if (str != null && str.length() != 0) {
            for (String str3 : LIZIZ) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str3, false, 2, (Object) null)) {
                    return str3;
                }
            }
        }
        String queryParameter = Uri.parse(str2).getQueryParameter("biz_tag");
        if (!TextUtils.isEmpty(queryParameter)) {
            C780230UcM c780230UcM = (C780230UcM) SettingsManager.getInstance().getValueSafely("poi_image_settings", C780230UcM.class, null);
            if (c780230UcM == null || (listEmptyList = c780230UcM.LIZ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<String> it = listEmptyList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(queryParameter, it.next())) {
                    return queryParameter;
                }
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    @Override // com.optimize.statistics.ImageTraceListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onImageLoaded(boolean r15, java.lang.String r16, org.json.JSONObject r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1218510hhm.onImageLoaded(boolean, java.lang.String, org.json.JSONObject):void");
    }

    @Override // com.optimize.statistics.IMonitorHookV2
    public final Pair<Boolean, Map<String, Object>> onMonitorCompleted(ImageRequest imageRequest, Object obj, String str, JSONObject jSONObject, boolean z, boolean z2) {
        String str2;
        View view;
        boolean z3 = false;
        if (jSONObject != null && true == jSONObject.optBoolean("is_request_network", false)) {
            z3 = true;
        }
        if (!z3) {
            return new Pair<>(Boolean.FALSE, null);
        }
        if (imageRequest != null && z) {
            if (str == null) {
                return new Pair<>(Boolean.FALSE, null);
            }
            if (obj instanceof String) {
                str2 = (String) obj;
            } else {
                str2 = null;
            }
            C1141340fhJ sizeDeterminer = imageRequest.getSizeDeterminer();
            if (sizeDeterminer != null && (view = sizeDeterminer.getView()) != null) {
                String string = imageRequest.getSourceUri().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (TextUtils.isEmpty(string)) {
                    return new Pair<>(Boolean.FALSE, null);
                }
                String string2 = imageRequest.getSourceUri().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                String strLIZ = LIZ(str2, string2);
                if (TextUtils.isEmpty(strLIZ)) {
                    return new Pair<>(Boolean.FALSE, null);
                }
                ConcurrentHashMap<String, C0E4F> concurrentHashMap = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('-');
                sb.append(string);
                concurrentHashMap.put(StringBuilderCache.release(sb), new C0E4F(strLIZ, new WeakReference(view), 6));
                return new Pair<>(Boolean.FALSE, null);
            }
            return new Pair<>(Boolean.FALSE, null);
        }
        return new Pair<>(Boolean.FALSE, null);
    }
}
