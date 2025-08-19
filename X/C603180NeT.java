package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603180NeT {
    public static HashMap LIZ(TabKitRouterParams tabKitRouterParams) {
        Map<String, Object> apiParams;
        HashMap<String, String> paramsMap;
        List<String> apiParamsKeyList;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.removeSurrounding(ECSettingKeys.getEC_TAB_KIT_ROUTER_PARAMS(), (CharSequence) "[", (CharSequence) "]"), "\"", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
        if (tabKitRouterParams != null && (apiParamsKeyList = tabKitRouterParams.getApiParamsKeyList()) != null) {
            mutableList.addAll(apiParamsKeyList);
        }
        HashMap map = new HashMap();
        if (tabKitRouterParams != null && (paramsMap = tabKitRouterParams.getParamsMap()) != null) {
            map.putAll(paramsMap);
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (!mutableList.contains(((Map.Entry) next).getKey())) {
                it.remove();
            }
        }
        if (tabKitRouterParams != null && (apiParams = tabKitRouterParams.getApiParams()) != null) {
            map.putAll(apiParams);
        }
        return map;
    }
}
