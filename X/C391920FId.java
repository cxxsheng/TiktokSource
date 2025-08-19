package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391920FId {
    public final boolean LIZ = false;
    public final int LIZIZ = 0;

    static {
        new C391920FId();
    }

    public C391920FId() {
    }

    public final int hashCode() {
        int i;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return (i * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlatformParagraphStyle(includeFontPadding=");
        sb.append(this.LIZ);
        sb.append(", emojiSupportMatch=");
        sb.append((Object) C391940FIf.LIZ(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C391920FId(int i) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C391920FId)) {
            return false;
        }
        C391920FId c391920FId = (C391920FId) obj;
        if (this.LIZ == c391920FId.LIZ && this.LIZIZ == c391920FId.LIZIZ) {
            return true;
        }
        return false;
    }
}
