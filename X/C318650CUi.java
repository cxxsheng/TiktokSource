package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318650CUi extends AbstractC318580CUb {
    public final int LIZ;
    public final String LIZIZ;

    public C318650CUi() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318650CUi)) {
            return false;
        }
        C318650CUi c318650CUi = (C318650CUi) obj;
        return this.LIZ == c318650CUi.LIZ && Intrinsics.areEqual(this.LIZIZ, c318650CUi.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateModelNullError(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318650CUi(int i) {
        this.LIZ = -9;
        this.LIZIZ = "template model is null";
    }
}
