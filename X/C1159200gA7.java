package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0gA7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1159200gA7 {
    public static void LIZ(String str, String str2) {
        C1158720g9L c1158720g9L = C1159550gAg.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyCatPedometerALog:");
        sb.append(str);
        c1158720g9L.onALogEvent(4, StringBuilderCache.release(sb), str2);
    }
}
