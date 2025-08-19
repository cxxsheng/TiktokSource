package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528870pmM {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final Transformer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1528870pmM)) {
            return false;
        }
        C1528870pmM c1528870pmM = (C1528870pmM) obj;
        return Intrinsics.areEqual(this.LIZ, c1528870pmM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1528870pmM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1528870pmM.LIZJ) && Float.compare(this.LIZLLL, c1528870pmM.LIZLLL) == 0 && Float.compare(this.LJ, c1528870pmM.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c1528870pmM.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        Transformer transformer = this.LJFF;
        return iHashCode3 + (transformer != null ? transformer.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxImageInfo(context=");
        sb.append(this.LIZ);
        sb.append(", cacheKey=");
        sb.append(this.LIZIZ);
        sb.append(", src=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(", transformer=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1528870pmM(Context context, String str, String str2, float f, float f2, Transformer transformer) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = transformer;
    }
}
