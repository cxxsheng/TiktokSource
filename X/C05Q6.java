package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Q6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05Q6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05Q6)) {
            return false;
        }
        C05Q6 c05q6 = (C05Q6) obj;
        return Intrinsics.areEqual(this.LIZ, c05q6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c05q6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c05q6.LIZJ) && this.LIZLLL == c05q6.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoCreatorItemData(mainTile=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", tag=");
        sb.append(this.LIZJ);
        sb.append(", hasSelected=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05Q6() {
        this(null, null, null, false);
    }

    public C05Q6(String str, String str2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
    }
}
