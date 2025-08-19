package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12rG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19927512rG {
    public static boolean LIZ;

    public static void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchAccount: isSwitchingAccount: ");
        sb.append(LIZ);
        sb.append(" switching=");
        sb.append(z);
        C535900KtF.LIZ("OpenAccountUtils", StringBuilderCache.release(sb));
        LIZ = z;
    }
}
