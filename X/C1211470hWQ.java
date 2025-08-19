package X;

import android.view.View;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211470hWQ {
    public static int LIZ = -1;
    public static final Map<String, Map<String, String>> LIZIZ = new LinkedHashMap();

    public static Map LIZ(View view, String enterFrom) {
        List<C1211480hWR> listLIZ;
        BcmRawChain bcmRawChainLIZ;
        String pageId;
        BcmRawChain.Item.Content content;
        BcmParams page;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append('_');
        sb.append(enterFrom);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, Map<String, String>> map = LIZIZ;
        if (map.containsKey(strRelease)) {
            return (Map) ((LinkedHashMap) map).get(strRelease);
        }
        C0UVC c0uvc = (C0UVC) SettingsManager.getInstance().getValueSafely("ecom_search_bcm_whilte_list", C0UVC.class, null);
        if (c0uvc == null || (listLIZ = c0uvc.LIZ()) == null) {
            return null;
        }
        for (C1211480hWR c1211480hWR : listLIZ) {
            String strLIZ = c1211480hWR.LIZ();
            if (strLIZ != null && Intrinsics.areEqual(strLIZ, enterFrom)) {
                C1211490hWS c1211490hWSLIZIZ = c1211480hWR.LIZIZ();
                if (c1211490hWSLIZIZ == null || c1211490hWSLIZIZ.LIZIZ() == null || c1211490hWSLIZIZ.LIZJ() == null || c1211490hWSLIZIZ.LIZ() == null || (bcmRawChainLIZ = BcmSDK.LIZ(PageFinder.via(view), CollectionsKt__CollectionsKt.arrayListOf(c1211490hWSLIZIZ.LIZIZ()), 20)) == null) {
                    return null;
                }
                for (BcmRawChain.Item item : bcmRawChainLIZ.getList()) {
                    if (BtmSDK.INSTANCE.removeBcmChainPageId()) {
                        pageId = BtmExtKt.getBtmABC0D0(item.getBtm());
                    } else {
                        pageId = item.getPageId();
                    }
                    if (pageId != null && Intrinsics.areEqual(pageId, c1211490hWSLIZIZ.LIZJ()) && (content = item.getContent()) != null && (page = content.getPage()) != null) {
                        Map<String, Map<String, String>> map2 = LIZIZ;
                        map2.put(strRelease, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(c1211490hWSLIZIZ.LIZ(), page.toString())));
                        return (Map) ((LinkedHashMap) map2).get(strRelease);
                    }
                }
                return null;
            }
        }
        return null;
    }
}
