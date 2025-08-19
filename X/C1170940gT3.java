package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170940gT3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list) {
        SearchAggregateCommodity searchAggregateCommodity;
        SearchCommodityDynamicPatch dynamicPatch;
        String schema;
        if (CollectionUtils.isEmpty(list) || list == null || (searchAggregateCommodity = (SearchAggregateCommodity) list.get(0)) == null || (dynamicPatch = searchAggregateCommodity.getDynamicPatch()) == null || (schema = dynamicPatch.getSchema()) == null || !StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "ecom_recom_after_pay", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
