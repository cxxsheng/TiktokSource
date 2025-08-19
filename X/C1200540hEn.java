package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200540hEn {
    public static final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();

    public static int LIZ(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZ;
        Integer num = concurrentHashMap.get(str);
        int i = 0;
        if (num != null && num.intValue() == 0) {
            return 0;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "channel");
        String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "bundle");
        String cdn = ExtKt.getCDN(uri, "default_bid");
        if (strSafeGetQueryParameter != null && strSafeGetQueryParameter2 != null && cdn != null) {
            if (!GeckoUtils.checkIsExists(strSafeGetQueryParameter)) {
                i = 1;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadLynxRes: schema is invalid: ");
            sb.append(str);
            C1200500hEj.LJ("LynxResPreloader", StringBuilderCache.release(sb), null);
            if (SearchTool.LJIIJJI()) {
                SearchTool.LJIILL("预加载lynx模板失败\n请检查预加载schema！");
            }
            if (concurrentHashMap.get(str) == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error preload schema: ");
                sb2.append(str);
                SearchTool.LJIIL("SearchCommonCustomCrash", new Exception(StringBuilderCache.release(sb2)));
            }
            i = 2;
        }
        concurrentHashMap.put(str, Integer.valueOf(i));
        return i;
    }
}
