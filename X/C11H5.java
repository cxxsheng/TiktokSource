package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11H5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11H5 {
    public final boolean LIZ;
    public final String LIZIZ;

    public C11H5() {
        this(false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11H5)) {
            return false;
        }
        C11H5 c11h5 = (C11H5) obj;
        return this.LIZ == c11h5.LIZ && Intrinsics.areEqual(this.LIZIZ, c11h5.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GPTrackShowConfig(needReportFirstShow=");
        sb.append(this.LIZ);
        sb.append(", firstShowTag=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11H5(boolean z, int i) {
        this.LIZ = (i & 1) != 0 ? false : z;
        this.LIZIZ = null;
    }
}
