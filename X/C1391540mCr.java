package X;

import com.ss.android.ugc.aweme.data.ItemBeautyDownloadState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391540mCr {
    public boolean LIZ;
    public boolean LIZIZ;
    public final long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C698400RKx LJII;
    public ItemBeautyDownloadState LJIIIIZZ;

    public C1391540mCr() {
        this(false, false, false, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391540mCr) {
            return CheckNpe.checkEqual(((C1391540mCr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKItemBeautyUIState:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1391540mCr(boolean z, boolean z2, boolean z3, boolean z4, C698400RKx intensity, ItemBeautyDownloadState downloadState, int i) {
        z = (i & 2) != 0 ? true : z;
        boolean z5 = (i & 8) != 0;
        z2 = (i & 16) != 0 ? false : z2;
        z3 = (i & 32) != 0 ? false : z3;
        z4 = (i & 64) != 0 ? false : z4;
        intensity = (i & 128) != 0 ? new C698400RKx(0) : intensity;
        downloadState = (i & 256) != 0 ? ItemBeautyDownloadState.NOT_DOWNLOADED : downloadState;
        Intrinsics.checkNotNullParameter(intensity, "intensity");
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        this.LIZ = false;
        this.LIZIZ = z;
        this.LIZJ = 0L;
        this.LIZLLL = z5;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = intensity;
        this.LJIIIIZZ = downloadState;
    }
}
