package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.ICrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.LifeMallSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.NormalCrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.search.history.SearchFrequentHistoryHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.settings.SearchMiddleDualLinesSettings;
import com.ss.android.ugc.aweme.settings.SearchLifeHistorySettings;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0gN2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167210gN2 {
    public final JSONObject LIZ(SearchEnterParam searchEnterParam, JSONObject jSONObject, ISearchHistoryManager iSearchHistoryManager) {
        List<Object> list;
        String enterFromSecond;
        boolean z;
        String strOptString = jSONObject.optString("uid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("include_type_list");
        List<Object> list2 = null;
        if (jSONArrayOptJSONArray != null) {
            list = JsonExtKt.toList(jSONArrayOptJSONArray);
        } else {
            list = null;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("exclude_type_list");
        if (jSONArrayOptJSONArray2 != null) {
            list2 = JsonExtKt.toList(jSONArrayOptJSONArray2);
        }
        int iOptInt = jSONObject.optInt("max_number");
        int iOptInt2 = jSONObject.optInt("response_history_type");
        if (searchEnterParam == null || (enterFromSecond = searchEnterParam.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(this, iSearchHistoryManager, strOptString, Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt), list, list2, enterFromSecond, searchEnterParam, false, 256);
        if (jSONObjectLIZIZ.has("history_array")) {
            if (JSONObjectProtectorUtils.getJSONArray(jSONObjectLIZIZ, "history_array").length() == 0) {
                z = true;
            } else {
                z = false;
            }
            iSearchHistoryManager.LJII(strOptString, z);
        }
        return jSONObjectLIZIZ;
    }

    public final JSONObject LJFF(SearchEnterParam searchEnterParam, JSONObject params, ISearchHistoryManager manager) {
        List<Object> list;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager instanceof ICrossDeviceSearchHistoryManager) {
            ICrossDeviceSearchHistoryManager iCrossDeviceSearchHistoryManager = (ICrossDeviceSearchHistoryManager) manager;
            boolean z = false;
            if (params.optInt("is_cross_device") == 1) {
                int iOptInt = params.optInt("offset");
                int iOptInt2 = params.optInt("num");
                JSONArray jSONArrayOptJSONArray = params.optJSONArray("exclude_type_list");
                if (jSONArrayOptJSONArray != null) {
                    list = JsonExtKt.toList(jSONArrayOptJSONArray);
                } else {
                    list = null;
                }
                if (params.optInt("distinct_by_date") == 1) {
                    z = true;
                }
                return SearchHistoryHelper.LIZJ(iCrossDeviceSearchHistoryManager, z, list, iOptInt, iOptInt2);
            }
            return LJ(searchEnterParam, params, iCrossDeviceSearchHistoryManager);
        }
        return LJ(searchEnterParam, params, manager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Type inference failed for: r5v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, org.json.JSONArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJ(com.ss.android.ugc.aweme.search.model.SearchEnterParam r13, org.json.JSONObject r14, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1167210gN2.LJ(com.ss.android.ugc.aweme.search.model.SearchEnterParam, org.json.JSONObject, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager):org.json.JSONObject");
    }

    @JvmStatic
    public static JSONArray LIZJ(ISearchHistoryManager model, String str, Integer num, Integer num2, List list, List list2, SearchEnterParam searchEnterParam, boolean z, boolean z2) {
        int size;
        List<SearchHistory> listLIZJ;
        boolean z3;
        String string;
        Intrinsics.checkNotNullParameter(model, "model");
        if (num2 != null) {
            size = num2.intValue();
        } else {
            size = 0;
        }
        ArrayList arrayList = new ArrayList();
        boolean z4 = model instanceof PersonalSearchHistoryManager;
        if (z4) {
            PersonalSearchHistoryManager personalSearchHistoryManager = (PersonalSearchHistoryManager) model;
            if (str == null) {
                str = "";
            }
            arrayList.addAll(personalSearchHistoryManager.LJIILL(str));
        } else {
            if ((model instanceof LifeMallSearchHistoryManager) && SearchLifeHistorySettings.LIZ()) {
                LifeMallSearchHistoryManager lifeMallSearchHistoryManager = (LifeMallSearchHistoryManager) model;
                if (lifeMallSearchHistoryManager != null) {
                    listLIZJ = lifeMallSearchHistoryManager.LJJIIJ(searchEnterParam);
                } else {
                    listLIZJ = ((NormalSearchHistoryManager) model).LIZJ();
                    Intrinsics.checkNotNullExpressionValue(listLIZJ, "getSearchHistory(...)");
                }
            } else {
                listLIZJ = model.LIZJ();
                Intrinsics.checkNotNull(listLIZJ);
            }
            arrayList.addAll(listLIZJ);
        }
        JSONArray jSONArray = new JSONArray();
        if (!z4 && num != null && num.intValue() != 0) {
            if (num.intValue() == 1) {
                if (size == 0) {
                    if (z && ((Number) SearchMiddleDualLinesSettings.LIZ.getValue()).intValue() != 3) {
                        return jSONArray;
                    }
                    size = arrayList.size();
                }
                if (SearchLiveStatusTouchPrefetch.LIZ() && z2 && (model instanceof NormalCrossDeviceSearchHistoryManager)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                HashSet hashSet = new HashSet();
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    SearchHistory searchHistory = (SearchHistory) it.next();
                    if (i == size) {
                        break;
                    }
                    String strLJII = searchHistory.LJII();
                    if (strLJII == null) {
                        strLJII = "normal_search";
                    }
                    if ((CollectionUtils.isEmpty(list) && CollectionUtils.isEmpty(list2)) || ((!CollectionUtils.isEmpty(list) && list != null && list.contains(strLJII)) || (CollectionUtils.isEmpty(list) && !CollectionUtils.isEmpty(list2) && list2 != null && !list2.contains(strLJII)))) {
                        String strLIZLLL = searchHistory.LIZLLL();
                        if (strLIZLLL != null && strLIZLLL.length() != 0) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("word", searchHistory.LIZLLL());
                            jSONObject.put("type", strLJII);
                            jSONObject.put("word_type", searchHistory.LJIIL());
                            Lazy lazy = SearchFrequentHistoryHelper.LIZ;
                            jSONObject.put("is_frequent_hist", SearchFrequentHistoryHelper.LIZJ(searchHistory.LIZLLL()));
                            jSONObject.put("word_reason", searchHistory.LJIIJJI());
                            jSONObject.put("timeStamp", searchHistory.LJIIJ());
                            jSONObject.put("deep_think", searchHistory.LIZ());
                            Lazy lazy2 = SearchWordTypeManager.LIZ;
                            String strLIZLLL2 = searchHistory.LIZLLL();
                            if (strLIZLLL2 != null && SearchWordTypeManager.LIZ().contains(strLIZLLL2) && (string = SearchWordTypeManager.LIZ().getString(strLIZLLL2, "")) != null && (!StringsKt__StringsKt.isBlank(string))) {
                                jSONObject.put("recommend_word_type", string);
                            }
                            if ((model instanceof LifeMallSearchHistoryManager) && SearchLifeHistorySettings.LIZ()) {
                                String strLJI = searchHistory.LJI();
                                if (strLJI == null) {
                                    strLJI = "aweme_lifeservice_mall";
                                }
                                jSONObject.put("history_source", strLJI);
                            }
                            if (!SearchLiveStatusTouchPrefetch.LIZ() || !z3 || !CollectionsKt___CollectionsKt.contains(hashSet, searchHistory.LIZLLL())) {
                                jSONArray.put(jSONObject);
                                i++;
                                String strLIZLLL3 = searchHistory.LIZLLL();
                                if (strLIZLLL3 != null) {
                                    hashSet.add(strLIZLLL3);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jSONArray.put(((SearchHistory) it2.next()).LIZLLL());
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZIZ(C1167210gN2 c1167210gN2, ISearchHistoryManager model, String str, Integer num, Integer num2, List list, List list2, String str2, SearchEnterParam searchEnterParam, boolean z, int i) {
        boolean z2 = z;
        SearchEnterParam searchEnterParam2 = searchEnterParam;
        String enterFromSecond = str2;
        if ((i & 64) != 0) {
            enterFromSecond = "";
        }
        if ((i & 128) != 0) {
            searchEnterParam2 = null;
        }
        if ((i & 256) != 0) {
            z2 = false;
        }
        c1167210gN2.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("history_array", LIZJ(model, str, num, num2, list, list2, searchEnterParam2, false, z2));
            if (SearchLifeHistorySettings.LIZ()) {
                jSONObject.put("enterFromSecond", enterFromSecond);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea.j.bul.get31", "gjres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }
}
