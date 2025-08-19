package X;

import com.bytedance.android.shopping.collect.container.CollectYataViewModel;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357100DsX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String type, Map params, CollectYataViewModel viewModel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        linkedHashMap.put("query_type", type);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collect_list_page_monitor_");
        sb.append(type);
        viewModel.Yk1("collect_list_page_monitor", StringBuilderCache.release(sb), linkedHashMap);
    }

    public static void LIZIZ(CollectParams collectParams, int i, CollectYataViewModel viewModel, String str) {
        String previousPage;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String str2 = "personal_homepage";
        if (collectParams != null) {
            String previousPage2 = collectParams.getPreviousPage();
            if (previousPage2 == null || previousPage2.length() == 0) {
                previousPage = "personal_homepage";
            } else {
                previousPage = collectParams.getPreviousPage();
                if (previousPage != null) {
                }
            }
            str2 = previousPage;
        }
        viewModel.Yk1("collect_list_page_show", str, MapsKt__MapsKt.mapOf(TuplesKt.to("product_num", Integer.valueOf(i)), TuplesKt.to("previous_page", str2)));
    }
}
