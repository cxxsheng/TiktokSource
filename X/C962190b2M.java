package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962190b2M {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962190b2M)) {
            return false;
        }
        C962190b2M c962190b2M = (C962190b2M) obj;
        return this.LIZ == c962190b2M.LIZ && Intrinsics.areEqual(this.LIZIZ, c962190b2M.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SameEmojiData(count=");
        sb.append(this.LIZ);
        sb.append(", emojiStr=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C962190b2M() {
        this(0, null);
    }

    public C962190b2M(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
