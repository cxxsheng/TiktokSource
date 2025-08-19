package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Iva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486390Iva {
    public static String LIZ(String str, C486300IvR c486300IvR) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c486300IvR.LIZ);
        sb.append("@");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(c486300IvR.LIZLLL);
        sb.append(C0HV1.LIZIZ(StringBuilderCache.release(sb2)));
        return StringBuilderCache.release(sb);
    }
}
