package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.11To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19548911To {
    public static final String LIZIZ(String str) {
        try {
            if (UtilsKt.LIZIZ(str)) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String string = LIZ(uri).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.SchemaParamHelperKt", "addCommonParamsToSchema", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public static final Uri LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String queryParameter = uri.getQueryParameter("enable_font_scale");
        if (queryParameter == null || queryParameter.length() == 0) {
            linkedHashMap.put("enable_font_scale", ProfileManager.VERSION);
        }
        if (!linkedHashMap.isEmpty()) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        return uri;
    }

    public static Map LJ(String str) {
        Uri uri;
        Set<String> queryParameterNames;
        List excludeList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(excludeList, "excludeList");
        HashMap map = new HashMap();
        if (str != null && str.length() != 0 && (queryParameterNames = (uri = Uri.parse(str)).getQueryParameterNames()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                if (!excludeList.contains(obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String queryParameter = uri.getQueryParameter(str2);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                map.put(str2, queryParameter);
            }
        }
        return map;
    }

    public static final String LJFF(String reportParams) {
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        if (new SettingKey<Integer>() { // from class: X.0Fpu
        }.getValue().intValue() < reportParams.length()) {
            GameCPLogger.LIZJ("SchemaParamHelper", "reportParams length exceed limit");
            try {
                if (StringsKt__StringsKt.contains$default((CharSequence) reportParams, (CharSequence) "potential_support_pkg", false, 2, (Object) null)) {
                    JsonObject jsonObjectLJI = C637502Ty.LJI(reportParams);
                    JsonObject asJsonObject = jsonObjectLJI.getAsJsonObject("dygame_track_context");
                    JsonObject jsonObjectLJI2 = C637502Ty.LJI(asJsonObject.get("game_info").getAsString());
                    Iterator<String> it = jsonObjectLJI2.keySet().iterator();
                    while (it.hasNext()) {
                        jsonObjectLJI2.getAsJsonObject(it.next()).remove("potential_support_pkg");
                    }
                    asJsonObject.remove("game_info");
                    asJsonObject.addProperty("game_info", jsonObjectLJI2.toString());
                    String string = jsonObjectLJI.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    reportParams = string;
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return reportParams;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.SchemaParamHelperKt", "limitReportParamsLength", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return reportParams;
    }

    public static final String LIZJ(String schema, Map<String, String> newParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        Uri uri = Uri.parse(schema);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Uri.Builder builderClearQuery = builderBuildUpon.clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str : uri.getQueryParameterNames()) {
            if (!newParams.containsKey(str)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        for (Map.Entry<String, String> entry : newParams.entrySet()) {
            builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZLLL(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = "";
        if (str == null) {
            return "";
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uriLIZ = LIZ(uri);
        Uri.Builder builderBuildUpon = LJII(uriLIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "fallback_url"})).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        String queryParameter = uriLIZ.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        builderBuildUpon.appendQueryParameter("url", LJI(queryParameter, params));
        String queryParameter2 = uriLIZ.getQueryParameter("fallback_url");
        if (!TextUtils.isEmpty(queryParameter2)) {
            Uri uri2 = Uri.parse(queryParameter2);
            Intrinsics.checkNotNull(uri2);
            Uri.Builder builderBuildUpon2 = LJII(uri2, CollectionsKt__CollectionsJVMKt.listOf("url")).buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon2, "buildUpon(...)");
            String queryParameter3 = uri2.getQueryParameter("url");
            if (queryParameter3 != null) {
                str2 = queryParameter3;
            }
            builderBuildUpon2.appendQueryParameter("url", LJI(str2, params));
            builderBuildUpon.appendQueryParameter("fallback_url", builderBuildUpon2.toString());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final Uri LJII(Uri uri, List<String> list) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        ArrayList arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            if (!list.contains(obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final String LJI(String str, Map<String, String> map) {
        Long lValueOf;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Pair[] pairArr = new Pair[3];
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        String ownerUserId = null;
        if (roomLIZJ != null) {
            lValueOf = Long.valueOf(roomLIZJ.getId());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        Room roomLIZJ2 = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ2 != null) {
            ownerUserId = roomLIZJ2.getOwnerUserId();
        }
        pairArr[1] = TuplesKt.to("anchor_id", String.valueOf(ownerUserId));
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        currentUserId.toString();
        pairArr[2] = TuplesKt.to("user_id", currentUserId);
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(pairArr).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry2.getKey(), entry2.getValue());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
