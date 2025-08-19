package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653380PdF {
    public final String LIZ;
    public final List<C0AJX> LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C653380PdF)) {
            return false;
        }
        C653380PdF c653380PdF = (C653380PdF) obj;
        return Intrinsics.areEqual(this.LIZ, c653380PdF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c653380PdF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c653380PdF.LIZJ) && this.LIZLLL == c653380PdF.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C0AJX> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MvInfoServiceData(vid=");
        sb.append(this.LIZ);
        sb.append(", colorList=");
        sb.append(this.LIZIZ);
        sb.append(", mvFilePath=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C653380PdF(long j, List list, String vid, String str) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        this.LIZ = vid;
        this.LIZIZ = list;
        this.LIZJ = str;
        this.LIZLLL = j;
    }
}
