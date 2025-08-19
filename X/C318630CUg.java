package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318630CUg extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318630CUg() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318630CUg)) {
            return false;
        }
        C318630CUg c318630CUg = (C318630CUg) obj;
        return this.LIZ == c318630CUg.LIZ && Intrinsics.areEqual(this.LIZIZ, c318630CUg.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TarotPackNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318630CUg(int i) {
        this.LIZ = -27;
        this.LIZIZ = "tarot pack is null";
    }
}
