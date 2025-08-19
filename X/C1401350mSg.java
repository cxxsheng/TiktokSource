package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401350mSg {
    public final C1402430mUQ LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1401350mSg)) {
            return false;
        }
        C1401350mSg c1401350mSg = (C1401350mSg) obj;
        return Intrinsics.areEqual(this.LIZ, c1401350mSg.LIZ) && this.LIZIZ == c1401350mSg.LIZIZ;
    }

    public final int hashCode() {
        C1402430mUQ c1402430mUQ = this.LIZ;
        return ((c1402430mUQ == null ? 0 : c1402430mUQ.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentGaussianBlurState(momentModel=");
        sb.append(this.LIZ);
        sb.append(", gaussianBlurState=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1401350mSg(int i, C1402430mUQ c1402430mUQ) {
        this.LIZ = c1402430mUQ;
        this.LIZIZ = i;
    }
}
