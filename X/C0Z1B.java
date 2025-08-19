package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.SearchJsonTypeAdapter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Z1B, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z1B {
    public static final void LIZ(JSONArray jSONArray, Function1<? super JSONObject, Unit> action) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            action.invoke(jSONObject);
        }
    }

    public static final void LIZLLL(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null) {
            try {
                if (StringExtKt.isNotNullOrEmpty(str)) {
                    LJ(jSONObject, new JSONObject(str), true);
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ut.sea83", "merf", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    public static final void LIZIZ(FragmentActivity activity, Function1<? super Map<String, Object>, Unit> block) {
        String extra;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchEnterParam searchEnterParamLJJJZ2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            new SearchJsonTypeAdapter();
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (searchEnterParamLJJJZ2 = iSearchBusinessServiceLIZIZ.LJJJZ(activity)) == null || (extra = searchEnterParamLJJJZ2.getExtra()) == null) {
                extra = "";
            }
            Map mapLIZIZ = SearchJsonTypeAdapter.LIZIZ(extra);
            if (mapLIZIZ == null) {
                mapLIZIZ = MapsKt__MapsKt.emptyMap();
            }
            block.invoke(MapsKt__MapsKt.toMutableMap(mapLIZIZ));
            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ2 != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ2.LJJJZ(activity)) != null) {
                searchEnterParamLJJJZ.setExtra(GsonUtil.toJson(mapLIZIZ));
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.sea83", "merdint7seaenex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C1181120gjT.LIZ("SearchLog", "mergeDataIntoSearchEnterExtra error, " + e);
        }
    }

    public static final void LIZJ(SearchEnterParam searchEnterParam, Function1<? super Map<String, Object>, Unit> block) {
        String extra;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            new SearchJsonTypeAdapter();
            if (searchEnterParam == null || (extra = searchEnterParam.getExtra()) == null) {
                extra = "";
            }
            Map mapLIZIZ = SearchJsonTypeAdapter.LIZIZ(extra);
            if (mapLIZIZ == null) {
                mapLIZIZ = MapsKt__MapsKt.emptyMap();
            }
            block.invoke(MapsKt__MapsKt.toMutableMap(mapLIZIZ));
            if (searchEnterParam != null) {
                searchEnterParam.setExtra(GsonUtil.toJson(mapLIZIZ));
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.sea83", "merdint7seaenex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C1181120gjT.LIZ("SearchLog", "mergeDataIntoSearchEnterExtra error, " + e);
        }
    }

    public static final void LJ(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next) || z) {
                    jSONObject.put(next, jSONObject2.get(next));
                }
            }
        }
    }
}
