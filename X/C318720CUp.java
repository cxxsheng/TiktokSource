package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318720CUp extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318720CUp() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318720CUp)) {
            return false;
        }
        C318720CUp c318720CUp = (C318720CUp) obj;
        return this.LIZ == c318720CUp.LIZ && Intrinsics.areEqual(this.LIZIZ, c318720CUp.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadTemplateResourceError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318720CUp(String str, int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = -6;
        } else {
            i2 = 0;
        }
        str = (i & 2) != 0 ? "" : str;
        this.LIZ = i2;
        this.LIZIZ = str;
    }
}
