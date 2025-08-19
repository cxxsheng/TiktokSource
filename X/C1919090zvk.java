package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919090zvk {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final CharSequence LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919090zvk)) {
            return false;
        }
        C1919090zvk c1919090zvk = (C1919090zvk) obj;
        return this.LIZ == c1919090zvk.LIZ && this.LIZIZ == c1919090zvk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1919090zvk.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        CharSequence charSequence = this.LIZJ;
        return i + (charSequence == null ? 0 : charSequence.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RichTitle(canShow=");
        sb.append(this.LIZ);
        sb.append(", isDegrade=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append((Object) this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1919090zvk(CharSequence charSequence, boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = charSequence;
    }
}
