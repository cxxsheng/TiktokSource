package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0iRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246930iRc {
    public static final String LIZ(C1246920iRb c1246920iRb) {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = c1246920iRb.LJ;
        if (objArr != null) {
            if (objArr.length != 0) {
                for (Object obj : objArr) {
                    if ((obj instanceof String) || (obj instanceof Number)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('-');
                        sb2.append(obj);
                        sb.append(StringBuilderCache.release(sb2));
                    }
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c1246920iRb.LIZIZ);
        sb3.append('-');
        sb3.append(c1246920iRb.LIZJ);
        sb3.append((Object) sb);
        return StringBuilderCache.release(sb3);
    }
}
