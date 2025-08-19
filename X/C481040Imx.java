package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.filesystem.LinkFile;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Imx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481040Imx {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public File LJ;
    public LinkFile LJFF;

    public final LinkFile LIZJ() {
        if (this.LJFF == null) {
            this.LJFF = new LinkFile(this.LIZJ);
        }
        LinkFile linkFile = this.LJFF;
        if (linkFile != null) {
            return linkFile;
        }
        throw new AssertionError("Initialize link file failed");
    }

    public final File LIZLLL() {
        if (this.LJ == null) {
            this.LJ = new File(this.LIZ, this.LIZIZ);
        }
        File file = this.LJ;
        if (file != null) {
            return file;
        }
        throw new AssertionError("Initialize ori file failed");
    }

    public final boolean LJ() {
        if (LIZJ().exists() && TextUtils.equals(LIZJ().getCanonicalPath(), LIZLLL().getCanonicalPath())) {
            String str = this.LIZIZ;
            String path = LIZJ().getPath();
            Intrinsics.checkNotNullExpressionValue(path, "linkFile.path");
            LIZ(str, path);
            return true;
        }
        return false;
    }

    public static void LIZ(String sourceFileMD5, String linkPath) {
        SharedPreferences sharedPreferences = C472390IXq.LIZ;
        Intrinsics.checkNotNullParameter(sourceFileMD5, "sourceFileMD5");
        Intrinsics.checkNotNullParameter(linkPath, "linkPath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Calling insertIfNotExisted ");
        sb.append(sourceFileMD5);
        sb.append(", ");
        sb.append(linkPath);
        BdpLogger.i("StarkFileLinksDatabase", StringBuilderCache.release(sb));
        ArrayList arrayListLIZ = C472390IXq.LIZ(sourceFileMD5);
        if (arrayListLIZ == null) {
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(linkPath);
            ((HashMap) C472390IXq.LIZJ).put(sourceFileMD5, arrayList);
            C472390IXq.LIZLLL(sourceFileMD5, arrayList);
            return;
        }
        int size = arrayListLIZ.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(arrayListLIZ.get(i), linkPath)) {
                return;
            }
        }
        arrayListLIZ.add(linkPath);
        C472390IXq.LIZLLL(sourceFileMD5, arrayListLIZ);
    }

    public static void LIZIZ(String sourceFileMD5, String linkPath) {
        SharedPreferences sharedPreferences = C472390IXq.LIZ;
        Intrinsics.checkNotNullParameter(sourceFileMD5, "sourceFileMD5");
        Intrinsics.checkNotNullParameter(linkPath, "linkPath");
        boolean z = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Calling delete ");
        sb.append(sourceFileMD5);
        sb.append(", ");
        sb.append(linkPath);
        BdpLogger.i("StarkFileLinksDatabase", StringBuilderCache.release(sb));
        ArrayList arrayListLIZ = C472390IXq.LIZ(sourceFileMD5);
        if (arrayListLIZ != null) {
            int size = arrayListLIZ.size() - 1;
            while (true) {
                if (-1 < size) {
                    if (Intrinsics.areEqual(arrayListLIZ.get(size), linkPath)) {
                        arrayListLIZ.remove(size);
                        break;
                    }
                    size--;
                } else {
                    z = false;
                    break;
                }
            }
            if (arrayListLIZ.size() == 0) {
                ((HashMap) C472390IXq.LIZJ).remove(sourceFileMD5);
                C472390IXq.LIZLLL(sourceFileMD5, null);
            } else {
                if (!z) {
                    return;
                }
                C472390IXq.LIZLLL(sourceFileMD5, arrayListLIZ);
            }
        }
    }

    public C481040Imx(String originFileParentDir, String sourceFileName, String newPath) {
        Intrinsics.checkNotNullParameter(originFileParentDir, "originFileParentDir");
        Intrinsics.checkNotNullParameter(sourceFileName, "sourceFileName");
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        this.LIZ = originFileParentDir;
        this.LIZIZ = sourceFileName;
        this.LIZJ = newPath;
        this.LIZLLL = "SymlinkFile";
    }
}
