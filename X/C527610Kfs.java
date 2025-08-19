package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcFileUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527610Kfs {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final File LJI;

    public C527610Kfs() {
        this(NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527610Kfs)) {
            return false;
        }
        C527610Kfs c527610Kfs = (C527610Kfs) obj;
        return Intrinsics.areEqual(this.LIZ, c527610Kfs.LIZ) && this.LIZIZ == c527610Kfs.LIZIZ && this.LIZJ == c527610Kfs.LIZJ && this.LIZLLL == c527610Kfs.LIZLLL && this.LJ == c527610Kfs.LJ && this.LJFF == c527610Kfs.LJFF && Intrinsics.areEqual(this.LJI, c527610Kfs.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcDownloadConfig(mobEnterFrom=");
        sb.append(this.LIZ);
        sb.append(", checkNet=");
        sb.append(this.LIZIZ);
        sb.append(", showDialog=");
        sb.append(this.LIZJ);
        sb.append(", autoRetryOnce=");
        sb.append(this.LIZLLL);
        sb.append(", copyToMedia=");
        sb.append(this.LJ);
        sb.append(", exitManageModel=");
        sb.append(this.LJFF);
        sb.append(", saveDir=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C527610Kfs(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        File file;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 32) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((i & 64) != 0) {
            file = new File(EcFileUtils.LIZJ(EcFileUtils.WorkspaceDir.DOWNLOADS));
        } else {
            file = null;
        }
        this(null, z, z2, false, z3, z4, file);
    }

    public C527610Kfs(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, File saveDir) {
        Intrinsics.checkNotNullParameter(saveDir, "saveDir");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = saveDir;
    }
}
