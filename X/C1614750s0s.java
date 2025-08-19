package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614750s0s extends AbstractC1614710s0o {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1614750s0s)) {
            return false;
        }
        C1614750s0s c1614750s0s = (C1614750s0s) obj;
        return Intrinsics.areEqual(this.LIZ, c1614750s0s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1614750s0s.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadUrlViewState(originUrl=");
        sb.append(this.LIZ);
        sb.append(", finalUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1614750s0s(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
