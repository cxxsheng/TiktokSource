package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391940FIf {
    public static final /* synthetic */ int LIZIZ = 0;
    public final int LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public final String toString() {
        return LIZ(this.LIZ);
    }

    public final boolean equals(Object obj) {
        int i = this.LIZ;
        if (!(obj instanceof C391940FIf) || i != ((C391940FIf) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LIZ(int i) {
        if (i == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i == 1) {
            return "EmojiSupportMatch.None";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid(value=");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
