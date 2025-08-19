package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318771Fiq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318771Fiq)) {
            return false;
        }
        C2318771Fiq c2318771Fiq = (C2318771Fiq) obj;
        return Intrinsics.areEqual(this.LIZ, c2318771Fiq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2318771Fiq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2318771Fiq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2318771Fiq.LIZLLL) && Intrinsics.areEqual(this.LJ, c2318771Fiq.LJ) && this.LJFF == c2318771Fiq.LJFF;
    }

    public final int hashCode() {
        return (((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadParam(url='");
        sb.append(this.LIZ);
        sb.append("', fileName='");
        sb.append(this.LIZJ);
        sb.append("', savepath = ");
        sb.append(this.LIZIZ);
        sb.append(", saveName='");
        sb.append(this.LIZLLL);
        sb.append("', mimeType='");
        sb.append(this.LJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C2318771Fiq(String url, String savePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        this.LIZ = url;
        this.LIZIZ = savePath;
        this.LIZJ = "r_accessibility.txt";
        this.LIZLLL = "r_accessibility.txt.zip";
        this.LJ = "application/zip";
        this.LJFF = false;
    }
}
