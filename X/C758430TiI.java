package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0TiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758430TiI {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C758430TiI)) {
            return false;
        }
        C758430TiI c758430TiI = (C758430TiI) obj;
        return Intrinsics.areEqual(this.LIZ, c758430TiI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c758430TiI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c758430TiI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c758430TiI.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            url: ");
        sb.append(this.LIZ);
        sb.append("\n            saveDir: ");
        sb.append(this.LIZIZ);
        sb.append("\n            fileName: ");
        sb.append(this.LIZJ);
        sb.append("\n            downloadPath: ");
        sb.append(this.LJ);
        sb.append("\n            downloadPathU: ");
        sb.append(this.LJFF);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public C758430TiI(String url, String saveDir, String fileName, String fileNameWithOutSuffix) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(saveDir, "saveDir");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileNameWithOutSuffix, "fileNameWithOutSuffix");
        this.LIZ = url;
        this.LIZIZ = saveDir;
        this.LIZJ = fileName;
        this.LIZLLL = fileNameWithOutSuffix;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(saveDir);
        String str = File.separator;
        sb.append(str);
        sb.append(fileName);
        this.LJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(saveDir);
        sb2.append(str);
        sb2.append(fileNameWithOutSuffix);
        sb2.append("_U.mp4");
        this.LJFF = StringBuilderCache.release(sb2);
        this.LJI = url.length() > 0 && saveDir.length() > 0 && fileName.length() > 0;
    }
}
