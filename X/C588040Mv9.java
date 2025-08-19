package X;

import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.homepage.tools.NativeMallGeckoHelper;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Mv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588040Mv9 {
    public static String LIZ() {
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIIZ()) {
            return "hybrid://lynxview?surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall_cards_dylite%2Fcards%2Fpage_card%2Ftemplate.js&enable_js_runtime=true&enable_code_cache=1";
        }
        if (HybridAppInfoService.LJIIIIZZ()) {
            String strLIZIZ = NativeMallGeckoHelper.LIZ.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hybrid://lynxview?surl=https%3A%2F%2Flf-ecom-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fecom%2Flynx%2F");
            sb.append(strLIZIZ);
            sb.append("%2Fcards%2Fpage_card%2Ftemplate.js&enable_js_runtime=true&enable_code_cache=1");
            return StringBuilderCache.release(sb);
        }
        return null;
    }
}
