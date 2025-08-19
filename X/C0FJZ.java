package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FJZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJZ {
    public static final int LIZ = 66305;

    public static String LIZ(int i) {
        boolean z;
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LineBreak(strategy=");
        int i2 = i & 255;
        if (i2 == 1) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "Invalid";
        if (z) {
            str = "Strategy.Simple";
        } else if (i2 == 2) {
            str = "Strategy.HighQuality";
        } else if (i2 == 3) {
            str = "Strategy.Balanced";
        } else if (i2 != 0) {
            str = "Invalid";
        } else {
            str = "Strategy.Unspecified";
        }
        sb.append((Object) str);
        sb.append(", strictness=");
        int i3 = (i >> 8) & 255;
        if (i3 == 1) {
            str2 = "Strictness.None";
        } else if (i3 == 2) {
            str2 = "Strictness.Loose";
        } else if (i3 == 3) {
            str2 = "Strictness.Normal";
        } else if (i3 == 4) {
            str2 = "Strictness.Strict";
        } else if (i3 != 0) {
            str2 = "Invalid";
        } else {
            str2 = "Strictness.Unspecified";
        }
        sb.append((Object) str2);
        sb.append(", wordBreak=");
        int i4 = (i >> 16) & 255;
        if (i4 == 1) {
            str3 = "WordBreak.None";
        } else if (i4 == 2) {
            str3 = "WordBreak.Phrase";
        } else if (i4 == 0) {
            str3 = "WordBreak.Unspecified";
        }
        sb.append((Object) str3);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
