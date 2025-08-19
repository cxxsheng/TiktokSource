package X;

import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429910Gmg {
    public final List<AigcSlotParams> LIZ;
    public final NPPreprocessParams LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C429910Gmg() {
        this(null, false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C429910Gmg)) {
            return false;
        }
        C429910Gmg c429910Gmg = (C429910Gmg) obj;
        return Intrinsics.areEqual(this.LIZ, c429910Gmg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c429910Gmg.LIZIZ) && this.LIZJ == c429910Gmg.LIZJ && this.LIZLLL == c429910Gmg.LIZLLL;
    }

    public final int hashCode() {
        List<AigcSlotParams> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        NPPreprocessParams nPPreprocessParams = this.LIZIZ;
        return ((((iHashCode + (nPPreprocessParams != null ? nPPreprocessParams.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreprocessResult(aigcResult=");
        sb.append(this.LIZ);
        sb.append(", preprocessParams=");
        sb.append(this.LIZIZ);
        sb.append(", isAigcFailed=");
        sb.append(this.LIZJ);
        sb.append(", isAimattingFailed=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C429910Gmg(List list, boolean z, int i) {
        list = (i & 1) != 0 ? null : list;
        z = (i & 4) != 0 ? false : z;
        this.LIZ = list;
        this.LIZIZ = null;
        this.LIZJ = z;
        this.LIZLLL = false;
    }
}
