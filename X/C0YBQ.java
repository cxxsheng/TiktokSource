package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YBQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YBQ {
    public static final Map<String, String> LIZJ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object string = jSONObject.get(next);
            if (!(string instanceof String)) {
                string = string.toString();
            }
            map.put(next, string);
        }
        return map;
    }

    public static final void LIZ(JSONObject jSONObject, Function2<? super String, ? super String, Unit> block) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        for (Map.Entry entry : ((HashMap) LIZJ(jSONObject)).entrySet()) {
            if (entry.getValue() instanceof String) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                block.invoke(key, value);
            } else {
                Object key2 = entry.getKey();
                String str = (String) entry.getValue();
                str.toString();
                block.invoke(key2, str);
            }
        }
    }

    public static final ItemMobParam LIZIZ(SearchLiveStruct searchLiveStruct, SearchCommonMobParam searchCommonMobParam, String str, SearchEnterParam searchEnterParam) {
        String str2;
        String str3;
        LogPbBean logPbBean;
        String ecomSceneId;
        String str4 = "";
        if (searchCommonMobParam == null) {
            str2 = "";
            str3 = "";
        } else {
            str3 = searchCommonMobParam.LIZ;
            str2 = searchCommonMobParam.LIZIZ;
        }
        if (searchLiveStruct == null || (logPbBean = searchLiveStruct.getLogPbBean()) == null) {
            logPbBean = new LogPbBean();
        }
        if (logPbBean.getImprId() == null) {
            logPbBean.setImprId("");
        }
        String imprId = logPbBean.getImprId();
        if (imprId != null) {
            str4 = imprId;
        }
        String strLJFF = C1972707hK.LIZ.LJFF(str4);
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(9);
        ISearchContext.LIZ.getClass();
        String strLIZ2 = C0YET.LIZ(9);
        String str5 = "search_order_center_ecom_live_channel";
        if (TextUtils.equals(str, "search_order_center_ecom_live_channel")) {
            if (searchEnterParam != null) {
                ecomSceneId = searchEnterParam.getEcomSceneId();
            }
            ItemMobParam.LJLIL.getClass();
            ItemMobParam itemMobParam = new ItemMobParam();
            itemMobParam.LJII = str5;
            itemMobParam.LIZ = false;
            itemMobParam.LJIIZILJ(str3);
            itemMobParam.LJIILJJIL = str4;
            Intrinsics.checkNotNull(strLJFF);
            itemMobParam.LJIILL(strLJFF);
            itemMobParam.LJIILL = logPbBean;
            itemMobParam.LJIJ(str2);
            itemMobParam.LIZIZ = 9;
            itemMobParam.LJJ(strLIZ);
            itemMobParam.LJIJI(strLIZ2);
            itemMobParam.LJJJZ = ecomSceneId;
            return itemMobParam;
        }
        str5 = "search_result_live";
        ecomSceneId = null;
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam2 = new ItemMobParam();
        itemMobParam2.LJII = str5;
        itemMobParam2.LIZ = false;
        itemMobParam2.LJIIZILJ(str3);
        itemMobParam2.LJIILJJIL = str4;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam2.LJIILL(strLJFF);
        itemMobParam2.LJIILL = logPbBean;
        itemMobParam2.LJIJ(str2);
        itemMobParam2.LIZIZ = 9;
        itemMobParam2.LJJ(strLIZ);
        itemMobParam2.LJIJI(strLIZ2);
        itemMobParam2.LJJJZ = ecomSceneId;
        return itemMobParam2;
    }
}
