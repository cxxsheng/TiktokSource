package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811430x86 {
    public final int LIZ;
    public final C1824700xTV LIZIZ;
    public int LIZJ = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1811430x86)) {
            return false;
        }
        C1811430x86 c1811430x86 = (C1811430x86) obj;
        return this.LIZ == c1811430x86.LIZ && Intrinsics.areEqual(this.LIZIZ, c1811430x86.LIZIZ) && this.LIZJ == c1811430x86.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1824700xTV c1824700xTV = this.LIZIZ;
        return ((i + (c1824700xTV == null ? 0 : c1824700xTV.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrParticipantModel(type=");
        sb.append(this.LIZ);
        sb.append(", userModel=");
        sb.append(this.LIZIZ);
        sb.append(", volume=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1811430x86(int i, C1824700xTV c1824700xTV) {
        this.LIZ = i;
        this.LIZIZ = c1824700xTV;
    }
}
