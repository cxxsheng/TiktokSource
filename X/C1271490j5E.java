package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import kotlin.jvm.internal.Intrinsics;

@Owner("yangliang.0")
@TestUrl("snssdk1128://search?keyword=抖音商城&enter_from=lahuo&gd_label=click_schema_lhft_gdt_pr_dy_yh_dpa_dianshang_2_lxhb_x_10004")
@Title("打开搜索结果页")
/* renamed from: X.0j5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271490j5E extends AbstractC1270940j4L {
    @Override // X.AbstractC1270940j4L
    public final String name() {
        return "SearchResultCommand";
    }

    @Override // X.AbstractC1270940j4L
    public final boolean match(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        if (Intrinsics.areEqual(host, "search")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(host);
            sb.append(path);
            if (!Intrinsics.areEqual(StringBuilderCache.release(sb), "search/photo")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(host);
                sb2.append(path);
                if (!Intrinsics.areEqual(StringBuilderCache.release(sb2), "search/visual")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(host);
                    sb3.append(path);
                    if (!Intrinsics.areEqual(StringBuilderCache.release(sb3), "search/aigc")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1270940j4L
    public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) this, (Context) activity, uri, host, path, fromTokenType, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x01a5  */
    @Override // X.AbstractC1270940j4L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent buildIntent(android.content.Context r14, android.net.Uri r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1271490j5E.buildIntent(android.content.Context, android.net.Uri, java.lang.String, java.lang.String, java.lang.String, boolean):android.content.Intent");
    }
}
