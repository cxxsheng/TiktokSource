package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Coz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329420Coz extends AbstractC324250Cge {
    public final int LIZ;
    public final Bitmap LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C329420Coz)) {
            return false;
        }
        C329420Coz c329420Coz = (C329420Coz) obj;
        return this.LIZ == c329420Coz.LIZ && Intrinsics.areEqual(this.LIZIZ, c329420Coz.LIZIZ) && this.LIZJ == c329420Coz.LIZJ && Intrinsics.areEqual(this.LIZLLL, c329420Coz.LIZLLL) && this.LJ == c329420Coz.LJ && this.LJFF == c329420Coz.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuccessBitmap(index=");
        sb.append(this.LIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZIZ);
        sb.append(", isHead=");
        sb.append(this.LIZJ);
        sb.append(", uri=");
        sb.append(this.LIZLLL);
        sb.append(", imageWidth=");
        sb.append(this.LJ);
        sb.append(", imageHeight=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C329420Coz(String str, Bitmap bitmap, int i, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.LIZ = i;
        this.LIZIZ = bitmap;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
