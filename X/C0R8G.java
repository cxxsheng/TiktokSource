package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8G, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R8G {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Bitmap LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final boolean LJI;
    public String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0R8G(int i, int i2, String localPath, Bitmap bitmap, String fromScene, int i3) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(fromScene, "fromScene");
        String str = null;
        this(i, i2, localPath, bitmap, fromScene, i3, false, str, str, str, 960);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R8G)) {
            return false;
        }
        C0R8G c0r8g = (C0R8G) obj;
        return this.LIZ == c0r8g.LIZ && this.LIZIZ == c0r8g.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0r8g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0r8g.LIZLLL) && Intrinsics.areEqual(this.LJ, c0r8g.LJ) && this.LJFF == c0r8g.LJFF && this.LJI == c0r8g.LJI && Intrinsics.areEqual(this.LJII, c0r8g.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0r8g.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0r8g.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        Bitmap bitmap = this.LIZLLL;
        int iHashCode2 = (((((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoResult(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", localPath=");
        sb.append(this.LIZJ);
        sb.append(", bitmap=");
        sb.append(this.LIZLLL);
        sb.append(", fromScene=");
        sb.append(this.LJ);
        sb.append(", ret=");
        sb.append(this.LJFF);
        sb.append(", needTaskExtraNoEffectPhoto=");
        sb.append(this.LJI);
        sb.append(", shootBy=");
        sb.append(this.LJII);
        sb.append(", textureDesc=");
        sb.append(this.LJIIIIZZ);
        sb.append(", shootFor=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R8G(int i, int i2, String localPath, Bitmap bitmap, String fromScene, int i3, boolean z, String shootBy, String str, String str2) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(fromScene, "fromScene");
        Intrinsics.checkNotNullParameter(shootBy, "shootBy");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = localPath;
        this.LIZLLL = bitmap;
        this.LJ = fromScene;
        this.LJFF = i3;
        this.LJI = z;
        this.LJII = shootBy;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0R8G(int i, int i2, String str, Bitmap bitmap, String str2, int i3, boolean z, String str3, String str4, String str5, int i4) {
        String str6 = str4;
        this(i, i2, str, bitmap, (i4 & 16) != 0 ? LiveAudienceAvatarConfig.DEFAULT : str2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? false : z, (i4 & 128) == 0 ? str3 : LiveAudienceAvatarConfig.DEFAULT, (i4 & 256) != 0 ? null : str6, (i4 & 512) == 0 ? str5 : null);
    }
}
