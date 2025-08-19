package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1276, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1276 extends AbstractC197518129p {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1276)) {
            return false;
        }
        AnonymousClass1276 anonymousClass1276 = (AnonymousClass1276) obj;
        return this.LIZ == anonymousClass1276.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass1276.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenAdPageFail(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1276(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
