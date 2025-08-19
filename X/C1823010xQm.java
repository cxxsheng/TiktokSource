package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823010xQm {
    public final long LIZ;
    public boolean LIZIZ;
    public final String LIZJ;

    public C1823010xQm() {
        this(0L, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1823010xQm)) {
            return false;
        }
        C1823010xQm c1823010xQm = (C1823010xQm) obj;
        return this.LIZ == c1823010xQm.LIZ && this.LIZIZ == c1823010xQm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1823010xQm.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerOperationExtraData(startTime=");
        sb.append(this.LIZ);
        sb.append(", needDownload=");
        sb.append(this.LIZIZ);
        sb.append(", tabName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1823010xQm(long j, int i) {
        this((i & 1) != 0 ? System.currentTimeMillis() : j, false, null);
    }

    public C1823010xQm(long j, boolean z, String str) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
