package X;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375940lnh {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final C1375920lnf LIZLLL;
    public final C1375900lnd LJ;
    public final C1375910lne LJFF;
    public final C1375960lnj LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1375940lnh)) {
            return false;
        }
        C1375940lnh c1375940lnh = (C1375940lnh) obj;
        return Intrinsics.areEqual(this.LIZ, c1375940lnh.LIZ) && this.LIZIZ == c1375940lnh.LIZIZ && this.LIZJ == c1375940lnh.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1375940lnh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1375940lnh.LJ) && Intrinsics.areEqual(this.LJFF, c1375940lnh.LJFF) && Intrinsics.areEqual(this.LJI, c1375940lnh.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        C1375900lnd c1375900lnd = this.LJ;
        int iHashCode2 = (iHashCode + (c1375900lnd == null ? 0 : c1375900lnd.hashCode())) * 31;
        C1375910lne c1375910lne = this.LJFF;
        return ((iHashCode2 + (c1375910lne != null ? c1375910lne.hashCode() : 0)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        String str;
        Size size;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EraseOperateNode] isMaskType: ");
        sb.append(this.LIZIZ);
        sb.append(", tabType: ");
        sb.append(this.LIZJ);
        sb.append(", sourceInfo -> sourceMapMosaicUUID: ");
        sb.append(this.LIZLLL.LJIIJ);
        sb.append(", sourcePath: ");
        sb.append(this.LIZLLL.LIZJ);
        sb.append(", autoSplitResult -> uuid: ");
        C1375900lnd c1375900lnd = this.LJ;
        String str3 = null;
        if (c1375900lnd != null) {
            str = c1375900lnd.LIZJ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", size: ");
        C1375900lnd c1375900lnd2 = this.LJ;
        if (c1375900lnd2 != null) {
            size = c1375900lnd2.LIZ;
        } else {
            size = null;
        }
        sb.append(size);
        sb.append(", mosaicInfo -> uuid: ");
        C1375910lne c1375910lne = this.LJFF;
        if (c1375910lne != null) {
            str2 = c1375910lne.LIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", path: ");
        C1375910lne c1375910lne2 = this.LJFF;
        if (c1375910lne2 != null) {
            str3 = c1375910lne2.LIZIZ;
        }
        sb.append(str3);
        sb.append(", selectRegion: ");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public C1375940lnh(String uuid, boolean z, int i, C1375920lnf sourceInfo, C1375900lnd c1375900lnd, C1375910lne c1375910lne, C1375960lnj selectRegion) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(selectRegion, "selectRegion");
        this.LIZ = uuid;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = sourceInfo;
        this.LJ = c1375900lnd;
        this.LJFF = c1375910lne;
        this.LJI = selectRegion;
    }
}
