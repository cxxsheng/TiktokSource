package X;

import android.graphics.Path;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375960lnj {
    public final List<C1376270loE> LIZ;
    public final Path LIZIZ;
    public final C1375970lnk LIZJ;
    public final String LIZLLL;

    public C1375960lnj() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1375960lnj)) {
            return false;
        }
        C1375960lnj c1375960lnj = (C1375960lnj) obj;
        return Intrinsics.areEqual(this.LIZ, c1375960lnj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1375960lnj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1375960lnj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1375960lnj.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EraseSelectRegion] autoSelectRegions: ");
        sb.append(this.LIZ.size());
        sb.append(", mosaicSelectInfo -> mosaicUUID: ");
        sb.append(this.LIZJ.LIZ);
        sb.append(", size: ");
        sb.append(this.LIZJ.LIZIZ.size());
        sb.append("maskPath: ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1375960lnj(C1375970lnk c1375970lnk, int i) {
        ArrayList arrayList;
        Path path;
        if ((i & 1) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        if ((i & 2) != 0) {
            path = new Path();
        } else {
            path = null;
        }
        this(arrayList, path, (i & 4) != 0 ? new C1375970lnk(str, 3) : c1375970lnk, (i & 8) != 0 ? "" : null);
    }

    public C1375960lnj(List<C1376270loE> autoSelectRegions, Path autoSelectPathOp, C1375970lnk mosaicSelectInfo, String maskPath) {
        Intrinsics.checkNotNullParameter(autoSelectRegions, "autoSelectRegions");
        Intrinsics.checkNotNullParameter(autoSelectPathOp, "autoSelectPathOp");
        Intrinsics.checkNotNullParameter(mosaicSelectInfo, "mosaicSelectInfo");
        Intrinsics.checkNotNullParameter(maskPath, "maskPath");
        this.LIZ = autoSelectRegions;
        this.LIZIZ = autoSelectPathOp;
        this.LIZJ = mosaicSelectInfo;
        this.LIZLLL = maskPath;
    }
}
