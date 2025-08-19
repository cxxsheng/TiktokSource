package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313081FZf {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;
    public final String LJFF;
    public final String LJI;
    public final List<String> LJII;
    public final long LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2313081FZf) {
            return CheckNpe.checkEqual(((C2313081FZf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCDownloadInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2313081FZf(String taskId, String savePath, String videoName, String videoUrl, List<String> videoBackupUrls, String imageName, String imageUrl, List<String> imageBackupUrls, long j) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(videoName, "videoName");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(videoBackupUrls, "videoBackupUrls");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imageBackupUrls, "imageBackupUrls");
        this.LIZ = taskId;
        this.LIZIZ = savePath;
        this.LIZJ = videoName;
        this.LIZLLL = videoUrl;
        this.LJ = videoBackupUrls;
        this.LJFF = imageName;
        this.LJI = imageUrl;
        this.LJII = imageBackupUrls;
        this.LJIIIIZZ = j;
    }
}
