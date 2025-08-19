package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.091P, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C091P {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C091P)) {
            return false;
        }
        C091P c091p = (C091P) obj;
        return this.LIZ == c091p.LIZ && Intrinsics.areEqual(this.LIZIZ, c091p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c091p.LIZJ) && this.LIZLLL == c091p.LIZLLL && Intrinsics.areEqual(this.LJ, c091p.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTSResult(success=");
        sb.append(this.LIZ);
        sb.append(", filePath=");
        sb.append(this.LIZIZ);
        sb.append(", keyUUID=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C091P(int i, String filePath, String keyUUID, String str, boolean z) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(keyUUID, "keyUUID");
        this.LIZ = z;
        this.LIZIZ = filePath;
        this.LIZJ = keyUUID;
        this.LIZLLL = i;
        this.LJ = str;
    }
}
