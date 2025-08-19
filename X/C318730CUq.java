package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318730CUq extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318730CUq() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318730CUq)) {
            return false;
        }
        C318730CUq c318730CUq = (C318730CUq) obj;
        return this.LIZ == c318730CUq.LIZ && Intrinsics.areEqual(this.LIZIZ, c318730CUq.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TarotTemplateApplyError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318730CUq(String str, int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = -26;
        } else {
            i2 = 0;
        }
        str = (i & 2) != 0 ? "tarot template apply fail" : str;
        this.LIZ = i2;
        this.LIZIZ = str;
    }
}
