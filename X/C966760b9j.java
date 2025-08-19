package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966760b9j {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String[] LIZLLL;
    public final String[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966760b9j)) {
            return false;
        }
        C966760b9j c966760b9j = (C966760b9j) obj;
        return this.LIZ == c966760b9j.LIZ && this.LIZIZ == c966760b9j.LIZIZ && this.LIZJ == c966760b9j.LIZJ && Intrinsics.areEqual(this.LIZLLL, c966760b9j.LIZLLL) && Intrinsics.areEqual(this.LJ, c966760b9j.LJ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String[] strArr = this.LIZLLL;
        int iHashCode = (i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.LJ;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadSwitch(enableOnPoiPath=");
        sb.append(this.LIZ);
        sb.append(", enableOnLivePath=");
        sb.append(this.LIZIZ);
        sb.append(", enableOnGoodsDetailPath=");
        sb.append(this.LIZJ);
        sb.append(", preloadSchemaList=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", preloadSchemaListV2=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966760b9j(boolean z, boolean z2, boolean z3, String[] strArr, String[] strArr2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = strArr;
        this.LJ = strArr2;
    }
}
