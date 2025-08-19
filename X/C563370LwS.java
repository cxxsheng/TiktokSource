package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563370LwS {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableBuildTag=");
        sb.append(LIZ);
        sb.append(" \n isReleaseMode=");
        sb.append(LIZIZ);
        sb.append(" \n isDynamicAddOnGlobalLayoutListener=");
        sb.append(LIZJ);
        return StringBuilderCache.release(sb);
    }
}
