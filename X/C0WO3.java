package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WO3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WO3 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WO3)) {
            return false;
        }
        C0WO3 c0wo3 = (C0WO3) obj;
        return this.LIZ == c0wo3.LIZ && Intrinsics.areEqual(this.LIZIZ, c0wo3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wo3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0wo3.LIZLLL) && Intrinsics.areEqual(this.LJ, c0wo3.LJ) && Intrinsics.areEqual(this.LJFF, c0wo3.LJFF) && Intrinsics.areEqual(this.LJI, c0wo3.LJI) && Intrinsics.areEqual(this.LJII, c0wo3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0wo3.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0wo3.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        String str = this.LJIIIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitUnityData(isNeedSslub=");
        sb.append(this.LIZ);
        sb.append(", libPath=");
        sb.append(this.LIZIZ);
        sb.append(", mainPath=");
        sb.append(this.LIZJ);
        sb.append(", externalFiles=");
        sb.append(this.LIZLLL);
        sb.append(", externalCache=");
        sb.append(this.LJ);
        sb.append(", filesDir=");
        sb.append(this.LJFF);
        sb.append(", cacheDir=");
        sb.append(this.LJI);
        sb.append(", packageName=");
        sb.append(this.LJII);
        sb.append(", versionType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", unityRecorderType=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0WO3(String libPath, String mainPath, String externalFiles, String externalCache, String filesDir, String cacheDir, String str) {
        Intrinsics.checkNotNullParameter(libPath, "libPath");
        Intrinsics.checkNotNullParameter(mainPath, "mainPath");
        Intrinsics.checkNotNullParameter(externalFiles, "externalFiles");
        Intrinsics.checkNotNullParameter(externalCache, "externalCache");
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        this.LIZ = true;
        this.LIZIZ = libPath;
        this.LIZJ = mainPath;
        this.LIZLLL = externalFiles;
        this.LJ = externalCache;
        this.LJFF = filesDir;
        this.LJI = cacheDir;
        this.LJII = "hamlet";
        this.LJIIIIZZ = "current";
        this.LJIIIZ = str;
    }
}
