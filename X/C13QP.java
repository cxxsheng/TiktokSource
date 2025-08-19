package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13QP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QP {
    public static boolean LIZJ(C13QJ c13qj) {
        if (c13qj.LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(C13QJ c13qj) {
        if (c13qj.LIZIZ() == c13qj.LIZJ() && c13qj.LIZIZ() > 0) {
            return true;
        }
        return false;
    }

    public static float LIZ(C13QJ c13qj) {
        if (c13qj.LIZJ() > 0 && c13qj.LIZIZ() > 0) {
            if (c13qj.LIZIZ() >= c13qj.LIZJ()) {
                return 1.0f;
            }
            return (c13qj.LIZIZ() * 1.0f) / c13qj.LIZJ();
        }
        return 0.0f;
    }

    public static String LIZLLL(C13QJ c13qj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(c13qj.key());
        sb.append(" -> cache: ");
        sb.append(c13qj.LIZIZ());
        sb.append('/');
        sb.append(c13qj.LIZJ());
        sb.append(", children: ");
        sb.append(c13qj.children().size());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
