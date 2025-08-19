package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515730K4i {
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C515730K4i)) {
            return false;
        }
        C515730K4i c515730K4i = (C515730K4i) obj;
        return Intrinsics.areEqual(this.LIZ, c515730K4i.LIZ) && this.LIZIZ == c515730K4i.LIZIZ && this.LIZJ == c515730K4i.LIZJ && Intrinsics.areEqual(this.LIZLLL, c515730K4i.LIZLLL) && this.LJ == c515730K4i.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImLivePhotoEncodeResult(outPath=");
        sb.append(this.LIZ);
        sb.append(", hasSaveToAlbum=");
        sb.append(this.LIZIZ);
        sb.append(", retCode=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(", encodeDuration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C515730K4i(int i, List outPath, long j, boolean z, String str) {
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        this.LIZ = outPath;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = j;
    }
}
