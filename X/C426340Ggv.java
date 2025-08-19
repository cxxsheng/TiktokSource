package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ggv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426340Ggv {
    public final int LIZ;
    public final CreationData LIZIZ;
    public final String LIZJ;

    public C426340Ggv() {
        this(0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C426340Ggv)) {
            return false;
        }
        C426340Ggv c426340Ggv = (C426340Ggv) obj;
        return this.LIZ == c426340Ggv.LIZ && Intrinsics.areEqual(this.LIZIZ, c426340Ggv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c426340Ggv.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        CreationData creationData = this.LIZIZ;
        int iHashCode = (i + (creationData == null ? 0 : creationData.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniDraftCheck(code=");
        sb.append(this.LIZ);
        sb.append(", creationData=");
        sb.append(this.LIZIZ);
        sb.append(", message=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C426340Ggv(int i, int i2) {
        this(null, (i2 & 1) != 0 ? 0 : i, null);
    }

    public C426340Ggv(CreationData creationData, int i, String str) {
        this.LIZ = i;
        this.LIZIZ = creationData;
        this.LIZJ = str;
    }
}
