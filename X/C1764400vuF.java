package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764400vuF extends AbstractC1764420vuH {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1764400vuF)) {
            return false;
        }
        C1764400vuF c1764400vuF = (C1764400vuF) obj;
        return this.LIZ == c1764400vuF.LIZ && Intrinsics.areEqual(this.LIZIZ, c1764400vuF.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeInitState(ret=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1764400vuF(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
