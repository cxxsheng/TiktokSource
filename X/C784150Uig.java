package X;

import android.net.Uri;
import com.bytedance.locallife.aweme.groupon.basic.cacheability.GrouponCacheAbilityImpl;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCacheEnableConfig;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCacheEnableExp;
import com.ss.android.ugc.aweme.basic.experiment.Item;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784150Uig {
    public static Map LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        List<Item> enableList = ((GrouponCacheEnableConfig) GrouponCacheEnableExp.LIZIZ.getValue()).getEnableList();
        if (enableList != null) {
            for (Item item : enableList) {
                if (Intrinsics.areEqual(uri.getQueryParameter("channel"), item.getChannel()) && Intrinsics.areEqual(uri.getQueryParameter("bundle"), item.getBundle())) {
                    String strLIZJ = GrouponCacheAbilityImpl.LIZ.LIZJ(url);
                    if (C0G0F.LIZ(strLIZJ)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (C547560LSt.LIZLLL(item.getInjectSchema(), true)) {
                            linkedHashMap.put("life_mall_cache_schema", url);
                        }
                        if (strLIZJ == null) {
                            strLIZJ = "{}";
                        }
                        linkedHashMap.put("raw_data", strLIZJ);
                        return linkedHashMap;
                    }
                }
            }
            return null;
        }
        return null;
    }
}
