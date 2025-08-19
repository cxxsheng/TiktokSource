package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542910LAw {
    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VESDK-");
        sb.append(str);
        StringBuilderCache.release(sb);
    }
}
