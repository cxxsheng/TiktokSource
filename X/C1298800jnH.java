package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298800jnH {
    public static final Map<String, C1696230u8I> LIZ = new LinkedHashMap();
    public static final C1696230u8I LIZIZ = new C1696230u8I();

    public static C1696230u8I LIZIZ(String str, String str2) {
        if (str != null && (!TextUtils.isEmpty(str))) {
            if (str2 != null && (!TextUtils.isEmpty(str2))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('+');
                sb.append(str2);
                C1696230u8I c1696230u8I = (C1696230u8I) ((LinkedHashMap) LIZ).get(StringBuilderCache.release(sb));
                if (c1696230u8I == null) {
                    return LIZIZ;
                }
                return c1696230u8I;
            }
            return LIZIZ;
        }
        return LIZIZ;
    }

    public static C1696230u8I LIZ(String str, String str2) {
        if (str != null && (!TextUtils.isEmpty(str))) {
            if ((!TextUtils.isEmpty(str2)) && str2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('+');
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                Map<String, C1696230u8I> map = LIZ;
                if (((LinkedHashMap) map).get(strRelease) != null) {
                    map.remove(strRelease);
                }
                C1696230u8I c1696230u8I = new C1696230u8I();
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c1696230u8I.LIZ = str2;
                c1696230u8I.LIZIZ = str;
                map.put(strRelease, c1696230u8I);
                return c1696230u8I;
            }
            return LIZIZ;
        }
        return LIZIZ;
    }
}
