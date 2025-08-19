package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.156z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205094156z {
    public static final Keva LIZ = Keva.getRepo("side_bar_notice_keva");

    public static String LIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1857550yKU.LIZIZ());
        sb.append("_key_notice_sidebar_multi_list");
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }
}
