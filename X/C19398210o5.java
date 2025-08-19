package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19398210o5 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19398210o5)) {
            return false;
        }
        C19398210o5 c19398210o5 = (C19398210o5) obj;
        return Intrinsics.areEqual(this.LIZ, c19398210o5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19398210o5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardEntryDotInfo(uid=");
        sb.append(this.LIZ);
        sb.append(", cardId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19398210o5(String str, String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        this.LIZ = str;
        this.LIZIZ = cardId;
    }
}
