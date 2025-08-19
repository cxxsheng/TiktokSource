package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857420XdZ {
    public final CharSequence LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C857420XdZ)) {
            return false;
        }
        C857420XdZ c857420XdZ = (C857420XdZ) obj;
        return Intrinsics.areEqual(this.LIZ, c857420XdZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c857420XdZ.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DppPauseBottomWord(uiText=");
        sb.append((Object) this.LIZ);
        sb.append(", query=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C857420XdZ(CharSequence uiText, String str) {
        Intrinsics.checkNotNullParameter(uiText, "uiText");
        this.LIZ = uiText;
        this.LIZIZ = str;
    }
}
