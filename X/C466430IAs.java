package X;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466430IAs {
    public static String[] LIZ;
    public static boolean LIZIZ;

    public static String[] LIZ() {
        String[] strArr = LIZ;
        if (strArr != null && strArr.length > 0 && !StringUtils.isEmpty(strArr[0])) {
            return LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("ib.snssdk.com");
        sb.append("/service/2/device_register/");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("ib.snssdk.com");
        sb2.append("/service/2/device_register/");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)};
    }
}
