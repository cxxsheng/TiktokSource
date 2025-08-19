package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318640CUh extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318640CUh() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318640CUh)) {
            return false;
        }
        C318640CUh c318640CUh = (C318640CUh) obj;
        return this.LIZ == c318640CUh.LIZ && Intrinsics.areEqual(this.LIZIZ, c318640CUh.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TarotTemplateModelNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318640CUh(int i) {
        this.LIZ = -25;
        this.LIZIZ = "tarot template model is null";
    }
}
