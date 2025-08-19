package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766240Tut {
    public final boolean LIZ;
    public final C766170Tum LIZIZ;
    public final C766230Tus LIZJ;
    public final Bitmap LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final List<C766180Tun> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C766240Tut)) {
            return false;
        }
        C766240Tut c766240Tut = (C766240Tut) obj;
        return this.LIZ == c766240Tut.LIZ && Intrinsics.areEqual(this.LIZIZ, c766240Tut.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c766240Tut.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c766240Tut.LIZLLL) && Float.compare(this.LJ, c766240Tut.LJ) == 0 && this.LJFF == c766240Tut.LJFF && Intrinsics.areEqual(this.LJI, c766240Tut.LJI);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C766170Tum c766170Tum = this.LIZIZ;
        int iHashCode = (i + (c766170Tum == null ? 0 : c766170Tum.hashCode())) * 31;
        C766230Tus c766230Tus = this.LIZJ;
        int iHashCode2 = (iHashCode + (c766230Tus == null ? 0 : c766230Tus.hashCode())) * 31;
        Bitmap bitmap = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Float.floatToIntBits(this.LJ)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<C766180Tun> list = this.LJI;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSelectorOperateState(changeVisible=");
        sb.append(this.LIZ);
        sb.append(", adapter=");
        sb.append(this.LIZIZ);
        sb.append(", updateSelectorInfo=");
        sb.append(this.LIZJ);
        sb.append(", setAlbumDrawable=");
        sb.append(this.LIZLLL);
        sb.append(", updateVideoCoverXWithPercent=");
        sb.append(this.LJ);
        sb.append(", cancelAllSelectStatus=");
        sb.append(this.LJFF);
        sb.append(", updateRecommendCoverLayoutResult=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C766240Tut(boolean z, C766170Tum c766170Tum, C766230Tus c766230Tus, Bitmap bitmap, float f, boolean z2, List<C766180Tun> list) {
        this.LIZ = z;
        this.LIZIZ = c766170Tum;
        this.LIZJ = c766230Tus;
        this.LIZLLL = bitmap;
        this.LJ = f;
        this.LJFF = z2;
        this.LJI = list;
    }

    public static C766240Tut LIZ(C766240Tut c766240Tut, C766170Tum c766170Tum, C766230Tus c766230Tus, Bitmap bitmap, float f, List list, int i) {
        boolean z;
        float f2 = f;
        Bitmap bitmap2 = bitmap;
        List list2 = list;
        C766230Tus c766230Tus2 = c766230Tus;
        C766170Tum c766170Tum2 = c766170Tum;
        boolean z2 = false;
        if ((i & 1) != 0) {
            z = c766240Tut.LIZ;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            c766170Tum2 = c766240Tut.LIZIZ;
        }
        if ((i & 4) != 0) {
            c766230Tus2 = c766240Tut.LIZJ;
        }
        if ((i & 8) != 0) {
            bitmap2 = c766240Tut.LIZLLL;
        }
        if ((i & 16) != 0) {
            f2 = c766240Tut.LJ;
        }
        if ((i & 32) != 0) {
            z2 = c766240Tut.LJFF;
        }
        if ((i & 64) != 0) {
            list2 = c766240Tut.LJI;
        }
        c766240Tut.getClass();
        return new C766240Tut(z, c766170Tum2, c766230Tus2, bitmap2, f2, z2, list2);
    }
}
