package X;

import com.bytedance.android.shopping.mall.homepage.tools.CommonEnterFromOptions;
import com.bytedance.android.shopping.mall.homepage.tools.CommonEnterFromParams;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322341Fob {
    public static String LIZ(CommonEnterFromParams params) {
        String strRelease;
        CommonEnterFromOptions commonEnterFromOptions = new CommonEnterFromOptions(false);
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getOrder() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("order");
            sb.append(params.getOrder());
            sb.append('.');
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(params.getModuleKey());
        sb2.append(params.getModuleId());
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(params.getComponentKey());
        sb3.append(params.getComponentId());
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(params.getResourceKey());
        sb4.append(params.getResourceId());
        String strRelease4 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(params.getPageName());
        sb5.append('.');
        sb5.append(strRelease2);
        sb5.append('.');
        sb5.append(strRelease);
        sb5.append(strRelease3);
        sb5.append('.');
        sb5.append(strRelease4);
        String strRelease5 = StringBuilderCache.release(sb5);
        if (commonEnterFromOptions.getAddPreviousPage()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(params.getPreviousPage());
            sb6.append('.');
            sb6.append(strRelease5);
            return StringBuilderCache.release(sb6);
        }
        return strRelease5;
    }
}
