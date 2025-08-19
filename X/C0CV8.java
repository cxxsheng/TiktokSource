package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CV8, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CV8 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CV8)) {
            return false;
        }
        C0CV8 c0cv8 = (C0CV8) obj;
        return Intrinsics.areEqual(this.LIZ, c0cv8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cv8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cv8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cv8.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrootInfoStickerData(portraitUrl=");
        sb.append(this.LIZ);
        sb.append(", chineseName=");
        sb.append(this.LIZIZ);
        sb.append(", latinName=");
        sb.append(this.LIZJ);
        sb.append(", speciesName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CV8() {
        this("", "", "", "");
    }

    public C0CV8(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
