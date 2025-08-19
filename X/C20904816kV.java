package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16kV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20904816kV {
    public static final String LIZ(C20931516oo c20931516oo) {
        String str = c20931516oo.LJ;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c20931516oo.LIZJ);
            sb.append('_');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return c20931516oo.LIZJ;
    }
}
