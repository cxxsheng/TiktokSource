package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0gCA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160470gCA {
    public static void LIZ(String str, String str2) {
        C1160560gCJ c1160560gCJ = C1160500gCD.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyCatPedometerALog:");
        sb.append(str);
        c1160560gCJ.onALogEvent(4, StringBuilderCache.release(sb), str2);
    }
}
