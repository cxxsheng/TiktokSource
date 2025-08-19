package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2077607yF {
    public final int LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public final String toString() {
        int i = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PointerKeyboardModifiers(packedValue=");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        int i = this.LIZ;
        if (!(obj instanceof C2077607yF) || i != ((C2077607yF) obj).LIZ) {
            return false;
        }
        return true;
    }
}
