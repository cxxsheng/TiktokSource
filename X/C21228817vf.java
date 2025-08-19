package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21228817vf {
    public final long LIZ;
    public final IText LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21228817vf)) {
            return false;
        }
        C21228817vf c21228817vf = (C21228817vf) obj;
        return this.LIZ == c21228817vf.LIZ && Intrinsics.areEqual(this.LIZIZ, c21228817vf.LIZIZ) && this.LIZJ == c21228817vf.LIZJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        IText iText = this.LIZIZ;
        int iHashCode = iText == null ? 0 : iText.hashCode();
        long j2 = this.LIZJ;
        return ((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicInfoData(showAfterTimeMs=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", durationMs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21228817vf() {
        this(0L, null, 0L);
    }

    public C21228817vf(long j, IText iText, long j2) {
        this.LIZ = j;
        this.LIZIZ = iText;
        this.LIZJ = j2;
    }
}
