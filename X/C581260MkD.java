package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581260MkD {
    public CharSequence LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581260MkD)) {
            return false;
        }
        C581260MkD c581260MkD = (C581260MkD) obj;
        return Intrinsics.areEqual(this.LIZ, c581260MkD.LIZ) && this.LIZIZ == c581260MkD.LIZIZ;
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        return ((charSequence == null ? 0 : charSequence.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BelowMsgTipsInfo(tips=");
        sb.append((Object) this.LIZ);
        sb.append(", showIcon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C581260MkD(int i, CharSequence charSequence) {
        this.LIZ = charSequence;
        this.LIZIZ = i;
    }
}
