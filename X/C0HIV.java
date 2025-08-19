package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HIV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HIV {
    public static final int LIZ(char c) {
        int iDigit = Character.digit(c, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid Hexadecimal Character: ");
        sb.append(c);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
