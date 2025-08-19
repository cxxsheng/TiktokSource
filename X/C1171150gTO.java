package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.common.virtualwords.MaskedSearchEcomEvent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171150gTO {
    public static final C1171150gTO LIZ = new C1171150gTO();
    public static final ConcurrentHashMap<String, ArrayList<C1171170gTQ>> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZ(C1171160gTP params) {
        ArrayList<C1171170gTQ> arrayList;
        Intrinsics.checkNotNullParameter(params, "params");
        if (SettingsManager.getInstance().getIntValue("enable_ecom_search_virtual_words", 1) == 1) {
            String str = params.LJIIIZ;
            HashMap map = new HashMap();
            Iterator<Map.Entry<String, ArrayList<C1171170gTQ>>> it = LIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (key.length() != 0 && (arrayList = LIZIZ.get(key)) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strLIZ = C21689519nm.LIZ.LIZ();
                    long intValue = jCurrentTimeMillis - (SettingsManager.getInstance().getIntValue("ecom_search_virtual_words_valid_time", 600) * 1000);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<C1171170gTQ> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1171170gTQ next = it2.next();
                        if (Intrinsics.areEqual(next.LIZ, AccountProxyService.userService().getCurUserId()) && next.LIZLLL.contains(str)) {
                            if (Intrinsics.areEqual(key, "masked_ecom_special_card")) {
                                if (next.LIZJ > intValue) {
                                    arrayList2.addAll(next.LIZIZ);
                                }
                            } else if (Intrinsics.areEqual(next.LJ, strLIZ)) {
                                arrayList2.addAll(next.LIZIZ);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        map.put(key, arrayList2);
                    }
                }
            }
            if (map.isEmpty()) {
                return;
            }
            String stringValue = SettingsManager.getInstance().getStringValue("ecom_virtual_words_support_enter_method_list_settings", "normal_search,search_history,search_sug");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) stringValue, (CharSequence) params.LIZJ, false, 2, (Object) null)) {
                return;
            }
            String strLIZ2 = C21689519nm.LIZ.LIZ();
            MaskedSearchEcomEvent maskedSearchEcomEvent = new MaskedSearchEcomEvent();
            maskedSearchEcomEvent.LJJIJIIJI(params.LIZ);
            maskedSearchEcomEvent.LJJJLL(params.LIZIZ);
            maskedSearchEcomEvent.LJJJLZIJ(params.LIZJ);
            maskedSearchEcomEvent.LJJJ(params.LIZLLL);
            maskedSearchEcomEvent.LJLIIIL(params.LJ);
            maskedSearchEcomEvent.LJJI("ecommerce_subtab_name", params.LJFF);
            maskedSearchEcomEvent.LJJI("app_session_id", strLIZ2);
            maskedSearchEcomEvent.LJJLL(params.LJI);
            maskedSearchEcomEvent.LJJZ(params.LJII);
            maskedSearchEcomEvent.LJJIJIL(params.LJIIIIZZ);
            String reportType = params.LJIIIZ;
            Intrinsics.checkNotNullParameter(reportType, "reportType");
            maskedSearchEcomEvent.LJJI("report_type", reportType);
            Set<Map.Entry> setEntrySet = map.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            for (Map.Entry entry : setEntrySet) {
                Object key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                maskedSearchEcomEvent.LJJI((String) key2, FormatExtensionKtKt.toJSONString(entry.getValue()));
            }
            maskedSearchEcomEvent.post();
        }
    }

    public final void LIZIZ(String scene, List<String> reportTypeList, List<String> words) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(reportTypeList, "reportTypeList");
        Intrinsics.checkNotNullParameter(words, "words");
        if (SettingsManager.getInstance().getIntValue("enable_ecom_search_virtual_words", 1) == 1 && scene.length() != 0 && words.size() != 0) {
            ConcurrentHashMap<String, ArrayList<C1171170gTQ>> concurrentHashMap = LIZIZ;
            ArrayList<C1171170gTQ> arrayList = concurrentHashMap.get(scene);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            C1171170gTQ c1171170gTQ = new C1171170gTQ();
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            c1171170gTQ.LIZ = curUserId;
            c1171170gTQ.LIZJ = System.currentTimeMillis();
            c1171170gTQ.LIZIZ.addAll(words);
            c1171170gTQ.LIZLLL.addAll(reportTypeList);
            String strLIZ = C21689519nm.LIZ.LIZ();
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            c1171170gTQ.LJ = strLIZ;
            arrayList.add(c1171170gTQ);
            concurrentHashMap.put(scene, arrayList);
        }
    }
}
