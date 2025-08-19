package X;

import android.text.Spanned;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835060Wib {
    public final Spanned LIZ;
    public final Spanned LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C835060Wib)) {
            return false;
        }
        C835060Wib c835060Wib = (C835060Wib) obj;
        return Intrinsics.areEqual(this.LIZ, c835060Wib.LIZ) && Intrinsics.areEqual(this.LIZIZ, c835060Wib.LIZIZ);
    }

    public final int hashCode() {
        Spanned spanned = this.LIZ;
        int iHashCode = (spanned == null ? 0 : spanned.hashCode()) * 31;
        Spanned spanned2 = this.LIZIZ;
        return iHashCode + (spanned2 != null ? spanned2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeftExtendData(title=");
        sb.append((Object) this.LIZ);
        sb.append(", content=");
        sb.append((Object) this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C835060Wib(Spanned spanned, Spanned spanned2) {
        this.LIZ = spanned;
        this.LIZIZ = spanned2;
    }
}
