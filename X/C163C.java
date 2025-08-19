package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.163C, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163C {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(DitoViewModel ditoViewModel) {
        if (C163D.LIZIZ(ditoViewModel)) {
            if (C163D.LIZ(ditoViewModel)) {
                return "personal_homepage";
            }
            return "others_homepage";
        }
        return "life_personal_favourite_page";
    }

    public static String LJ(DitoViewModel ditoViewModel) {
        String str;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Object obj = null;
        if (ditoViewModel != null && (concurrentHashMap = ditoViewModel.z) != null) {
            obj = concurrentHashMap.get("enter_from");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "";
        }
        return str;
    }

    public static String LJFF(DitoViewModel ditoViewModel) {
        String str;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        Object obj = null;
        if (ditoViewModel != null && (concurrentHashMap = ditoViewModel.z) != null) {
            obj = concurrentHashMap.get("enter_method");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "";
        }
        return str;
    }

    public static boolean LJIIJ(DitoViewModel ditoViewModel) {
        Bundle bundleLIZLLL;
        String string;
        String strOptString = null;
        if (ditoViewModel != null && (bundleLIZLLL = C207528162p.LIZLLL(ditoViewModel)) != null && (string = bundleLIZLLL.getString("ditom_extra_biz_params")) != null) {
            try {
                strOptString = new JSONObject(string).optString("is_nearby_guide_style");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.uti.col10", "gexbizpar", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return Intrinsics.areEqual(strOptString, ProfileManager.VERSION);
    }

    public static String LJI(Activity activity, VideoItemParams videoItemParams) {
        return LIZLLL("life_enter_method", activity, videoItemParams);
    }

    public static void LIZIZ(DitoViewModel ditoViewModel, PoiBundle poiBundle) {
        Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        poiBundle.previousEnterFrom = LJ(ditoViewModel);
        poiBundle.previousEnterMethod = LJFF(ditoViewModel);
    }

    public static void LIZ(JSONObject lifeExtraInfo, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(lifeExtraInfo, "lifeExtraInfo");
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        try {
            if (C163D.LIZIZ(ditoViewModel)) {
                if (!C163D.LIZ(ditoViewModel)) {
                    lifeExtraInfo.put("personal_enter_page", LJ(ditoViewModel));
                    return;
                }
                return;
            }
            lifeExtraInfo.put("life_personal_favourite_enter_from", LJ(ditoViewModel));
            lifeExtraInfo.put("life_personal_favourite_enter_method", LJFF(ditoViewModel));
            lifeExtraInfo.put("from_life_personal_favourite", ProfileManager.VERSION);
            String str = ditoViewModel.y.get("life_extra_info");
            if (str != null) {
                LJIIJJI(str, lifeExtraInfo);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.uti.CollectMobUtil", "fillLifeExtraParam", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static String LJIIIZ(String str, boolean z) {
        if (Intrinsics.areEqual("poi_collect_video_like_tab", str)) {
            return "aweme";
        }
        if (z) {
            if (str == null) {
                return "collection_poi";
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1073383128) {
                if (iHashCode != -381108983) {
                    if (iHashCode != 2065177653 || !str.equals("groupon_collection_tab")) {
                        return "collection_poi";
                    }
                    return "groupon";
                }
                if (!str.equals("poi_collection_tab")) {
                    return "collection_poi";
                }
                return "poi";
            }
            if (!str.equals("poi_collect_mix_tab")) {
                return "collection_poi";
            }
            return "all";
        }
        if (str == null) {
            return "collection_poi";
        }
        return str;
    }

    public static void LJIIJJI(String jsonStr, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jsonObject.put(next, jSONObject.get(next));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col.uti.CollectMobUtil", "mertjobj", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIL(String jsonStr, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    map.put(next, strOptString);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col.uti.CollectMobUtil", "mertma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIILIIL(String jsonStr, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    ((HashMap) map).put(next, strOptString);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col.uti.CollectMobUtil", "mergeToMapWithValueNullable", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static String LIZLLL(String str, Activity activity, VideoItemParams videoItemParams) {
        FeedParam feedParamLJJ;
        HashMap<String, String> map;
        String str2;
        Intent intent;
        Bundle extras;
        String string;
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (string = extras.getString(str)) != null) {
            return string;
        }
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (map = feedParamLJJ.logExtra) != null && (str2 = map.get(str)) != null) {
            return str2;
        }
        return null;
    }

    public static String LJII(Activity activity, Aweme aweme, String str) {
        String string;
        Intent intent;
        Bundle extras;
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("life_extra_info");
        } else {
            string = null;
        }
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        boolean zLLIIIJ = c2401111IsM.LLIIIJ(aweme, str);
        if ((string == null || string.length() == 0) && !zLLIIIJ) {
            return c2401111IsM.LJIJJLI().LIZJ(aweme);
        }
        return string;
    }

    public static String LJIIIIZZ(Activity activity, Aweme aweme, String str) {
        String string;
        Intent intent;
        Bundle extras;
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("life_track_params");
        } else {
            string = null;
        }
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        boolean zLLIIIJ = c2401111IsM.LLIIIJ(aweme, str);
        if ((string == null || string.length() == 0) && !zLLIIIJ) {
            return c2401111IsM.LJIJJLI().injectLifeExtraInfo();
        }
        return string;
    }
}
