package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FG5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FG5 extends C0FG7 {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FG5)) {
            return false;
        }
        C0FG5 c0fg5 = (C0FG5) obj;
        return Intrinsics.areEqual(this.LIZ, c0fg5.LIZ) && this.LIZIZ == c0fg5.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HideCard(cardId=");
        sb.append(this.LIZ);
        sb.append(", isAutoHide=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FG5(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
