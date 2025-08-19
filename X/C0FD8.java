package X;

import android.graphics.ColorFilter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;

/* renamed from: X.0FD8, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FD8 extends C0FD9 {
    public final long LIZJ;
    public final int LIZLLL;

    public final int hashCode() {
        long j = this.LIZJ;
        int i = C0FBA.LJIIIIZZ;
        return (ULong.m2052hashCodeimpl(j) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlendModeColorFilter(color=");
        sb.append((Object) C0FBA.LJII(this.LIZJ));
        sb.append(", blendMode=");
        sb.append((Object) C0FDA.LIZ(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FD8)) {
            return false;
        }
        long j = this.LIZJ;
        C0FD8 c0fd8 = (C0FD8) obj;
        long j2 = c0fd8.LIZJ;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && this.LIZLLL == c0fd8.LIZLLL) {
            return true;
        }
        return false;
    }

    public C0FD8(long j, int i, ColorFilter colorFilter) {
        super(colorFilter);
        this.LIZJ = j;
        this.LIZLLL = i;
    }
}
