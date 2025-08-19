package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0NTR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NTR {
    public static String LIZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        if (ECAppInfoService.INSTANCE.isSaas()) {
            str = "isaas.ecombdapi.com";
        } else {
            str = "lianmengapi.snssdk.com";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        if (ECAppInfoService.INSTANCE.isSaas()) {
            str = "isaas.ecombdapi.com";
        } else {
            str = "ecom.snssdk.com";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
