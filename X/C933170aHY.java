package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933170aHY {
    public final C933190aHa LIZ;
    public final C932890aH6 LIZIZ;
    public final C932910aH8 LIZJ;
    public final C932900aH7 LIZLLL;
    public final C0APH LJ;
    public final int LJFF;
    public final C932920aH9 LJI;
    public final boolean LJII;
    public final C932930aHA LJIIIIZZ;

    public C933170aHY() {
        this(null, null, null, null, null, 0, null, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C933170aHY)) {
            return false;
        }
        C933170aHY c933170aHY = (C933170aHY) obj;
        return Intrinsics.areEqual(this.LIZ, c933170aHY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c933170aHY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c933170aHY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c933170aHY.LIZLLL) && Intrinsics.areEqual(this.LJ, c933170aHY.LJ) && this.LJFF == c933170aHY.LJFF && Intrinsics.areEqual(this.LJI, c933170aHY.LJI) && this.LJII == c933170aHY.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c933170aHY.LJIIIIZZ);
    }

    public final int hashCode() {
        C933190aHa c933190aHa = this.LIZ;
        int iHashCode = (c933190aHa == null ? 0 : c933190aHa.hashCode()) * 31;
        C932890aH6 c932890aH6 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c932890aH6 == null ? 0 : c932890aH6.hashCode())) * 31;
        C932910aH8 c932910aH8 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c932910aH8 == null ? 0 : c932910aH8.hashCode())) * 31;
        C932900aH7 c932900aH7 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c932900aH7 == null ? 0 : c932900aH7.hashCode())) * 31;
        C0APH c0aph = this.LJ;
        int iHashCode5 = (((iHashCode4 + (c0aph == null ? 0 : c0aph.hashCode())) * 31) + this.LJFF) * 31;
        C932920aH9 c932920aH9 = this.LJI;
        int iHashCode6 = (((iHashCode5 + (c932920aH9 == null ? 0 : c932920aH9.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        C932930aHA c932930aHA = this.LJIIIIZZ;
        return iHashCode6 + (c932930aHA != null ? c932930aHA.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTabFeedChannelLocalData(previewData=");
        sb.append(this.LIZ);
        sb.append(", componentOftenWatchData=");
        sb.append(this.LIZIZ);
        sb.append(", componentPasterData=");
        sb.append(this.LIZJ);
        sb.append(", componentTabData=");
        sb.append(this.LIZLLL);
        sb.append(", curTabItem=");
        sb.append(this.LJ);
        sb.append(", watchLayer=");
        sb.append(this.LJFF);
        sb.append(", componentAppointmentData=");
        sb.append(this.LJI);
        sb.append(", needPin=");
        sb.append(this.LJII);
        sb.append(", componentOperationData=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C933170aHY(C933190aHa c933190aHa, C932890aH6 c932890aH6, C932910aH8 c932910aH8, C932900aH7 c932900aH7, C0APH c0aph, int i, C932920aH9 c932920aH9, boolean z, C932930aHA c932930aHA, int i2) {
        c933190aHa = (i2 & 1) != 0 ? null : c933190aHa;
        c932890aH6 = (i2 & 2) != 0 ? null : c932890aH6;
        c932910aH8 = (i2 & 4) != 0 ? null : c932910aH8;
        c932900aH7 = (i2 & 8) != 0 ? null : c932900aH7;
        c0aph = (i2 & 16) != 0 ? null : c0aph;
        i = (i2 & 32) != 0 ? -1 : i;
        c932920aH9 = (i2 & 64) != 0 ? null : c932920aH9;
        z = (i2 & 128) != 0 ? false : z;
        c932930aHA = (i2 & 256) != 0 ? null : c932930aHA;
        this.LIZ = c933190aHa;
        this.LIZIZ = c932890aH6;
        this.LIZJ = c932910aH8;
        this.LIZLLL = c932900aH7;
        this.LJ = c0aph;
        this.LJFF = i;
        this.LJI = c932920aH9;
        this.LJII = z;
        this.LJIIIIZZ = c932930aHA;
    }
}
