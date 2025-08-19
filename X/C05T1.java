package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05T1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05T1 {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05T1)) {
            return false;
        }
        C05T1 c05t1 = (C05T1) obj;
        return this.LIZ == c05t1.LIZ && Intrinsics.areEqual(this.LIZIZ, c05t1.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReeditStates(reeditFromDraft=");
        sb.append(this.LIZ);
        sb.append(", reeditTips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05T1(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
