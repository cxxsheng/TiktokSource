package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lQJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361440lQJ {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final RectF LJ;
    public final String LJFF;
    public final String LJI;
    public final Iterable<List<Float>> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1361440lQJ)) {
            return false;
        }
        C1361440lQJ c1361440lQJ = (C1361440lQJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1361440lQJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1361440lQJ.LIZIZ) && this.LIZJ == c1361440lQJ.LIZJ && this.LIZLLL == c1361440lQJ.LIZLLL && Intrinsics.areEqual(this.LJ, c1361440lQJ.LJ) && Intrinsics.areEqual(this.LJFF, c1361440lQJ.LJFF) && Intrinsics.areEqual(this.LJI, c1361440lQJ.LJI) && Intrinsics.areEqual(this.LJII, c1361440lQJ.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        RectF rectF = this.LJ;
        int iHashCode3 = (iHashCode2 + (rectF == null ? 0 : rectF.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Iterable<List<Float>> iterable = this.LJII;
        return iHashCode5 + (iterable != null ? iterable.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateSetData(effectId=");
        sb.append(this.LIZ);
        sb.append(", resourceId=");
        sb.append(this.LIZIZ);
        sb.append(", inPixelTemplate=");
        sb.append(this.LIZJ);
        sb.append(", originLayer=");
        sb.append(this.LIZLLL);
        sb.append(", templateLocationRect=");
        sb.append(this.LJ);
        sb.append(", defaultText=");
        sb.append(this.LJFF);
        sb.append(", tabId=");
        sb.append(this.LJI);
        sb.append(", boundingBox=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1361440lQJ(String str, String str2, boolean z, int i, RectF rectF, String str3, String str4, Iterable<? extends List<Float>> iterable) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = rectF;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = iterable;
    }
}
