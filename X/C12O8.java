package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12O8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12O8 {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C19815912Yg LJFF;

    public C12O8() {
        this(null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12O8)) {
            return false;
        }
        C12O8 c12o8 = (C12O8) obj;
        return Intrinsics.areEqual(this.LIZ, c12o8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c12o8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c12o8.LIZJ) && this.LIZLLL == c12o8.LIZLLL && this.LJ == c12o8.LJ && Intrinsics.areEqual(this.LJFF, c12o8.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C19815912Yg c19815912Yg = this.LJFF;
        return iHashCode3 + (c19815912Yg != null ? c19815912Yg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LegouApkInfo(monitorScene=");
        sb.append(this.LIZ);
        sb.append(", downloadLink=");
        sb.append(this.LIZIZ);
        sb.append(", backUpDownloadLink=");
        sb.append(this.LIZJ);
        sb.append(", lunaPkgFileExists=");
        sb.append(this.LIZLLL);
        sb.append(", cacheFileExists=");
        sb.append(this.LJ);
        sb.append(", complianceInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C12O8(String monitorScene, String str, List list, C19815912Yg c19815912Yg, int i) {
        monitorScene = (i & 1) != 0 ? "legou_download" : monitorScene;
        str = (i & 2) != 0 ? null : str;
        list = (i & 4) != 0 ? null : list;
        c19815912Yg = (i & 32) != 0 ? null : c19815912Yg;
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        this.LIZ = monitorScene;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = c19815912Yg;
    }
}
