package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133130fU4 {
    public final C1132900fTh LIZ;
    public final C1132900fTh LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final C1135130fXI LJFF;
    public final C1135130fXI LJI;
    public final View.OnClickListener LJII;
    public final View.OnClickListener LJIIIIZZ;

    public C1133130fU4() {
        this(null, null, 0, 0, 0, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133130fU4)) {
            return false;
        }
        C1133130fU4 c1133130fU4 = (C1133130fU4) obj;
        return Intrinsics.areEqual(this.LIZ, c1133130fU4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133130fU4.LIZIZ) && this.LIZJ == c1133130fU4.LIZJ && this.LIZLLL == c1133130fU4.LIZLLL && this.LJ == c1133130fU4.LJ && Intrinsics.areEqual(this.LJFF, c1133130fU4.LJFF) && Intrinsics.areEqual(this.LJI, c1133130fU4.LJI) && Intrinsics.areEqual(this.LJII, c1133130fU4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1133130fU4.LJIIIIZZ);
    }

    public final int hashCode() {
        C1132900fTh c1132900fTh = this.LIZ;
        int iHashCode = (c1132900fTh == null ? 0 : c1132900fTh.hashCode()) * 31;
        C1132900fTh c1132900fTh2 = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (c1132900fTh2 == null ? 0 : c1132900fTh2.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        C1135130fXI c1135130fXI = this.LJFF;
        int iHashCode3 = (iHashCode2 + (c1135130fXI == null ? 0 : c1135130fXI.hashCode())) * 31;
        C1135130fXI c1135130fXI2 = this.LJI;
        int iHashCode4 = (iHashCode3 + (c1135130fXI2 == null ? 0 : c1135130fXI2.hashCode())) * 31;
        View.OnClickListener onClickListener = this.LJII;
        int iHashCode5 = (iHashCode4 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        View.OnClickListener onClickListener2 = this.LJIIIIZZ;
        return iHashCode5 + (onClickListener2 != null ? onClickListener2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantExtendData(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", marginFromTitleToSubTitleDip=");
        sb.append(this.LIZJ);
        sb.append(", marginFromTitleToCenterAreaDip=");
        sb.append(this.LIZLLL);
        sb.append(", marginFromTitleToPendantEdgeDip=");
        sb.append(this.LJ);
        sb.append(", allAreaBackground=");
        sb.append(this.LJFF);
        sb.append(", centerAreaBackground=");
        sb.append(this.LJI);
        sb.append(", titleAreaClickListener=");
        sb.append(this.LJII);
        sb.append(", centerAreaClickListener=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1133130fU4(C1132900fTh c1132900fTh, C1132900fTh c1132900fTh2, int i, int i2, int i3, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, int i4) {
        c1132900fTh = (i4 & 1) != 0 ? null : c1132900fTh;
        c1132900fTh2 = (i4 & 2) != 0 ? null : c1132900fTh2;
        i = (i4 & 4) != 0 ? 0 : i;
        i2 = (i4 & 8) != 0 ? 8 : i2;
        i3 = (i4 & 16) != 0 ? 16 : i3;
        onClickListener = (i4 & 128) != 0 ? null : onClickListener;
        onClickListener2 = (i4 & 256) != 0 ? null : onClickListener2;
        this.LIZ = c1132900fTh;
        this.LIZIZ = c1132900fTh2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = onClickListener;
        this.LJIIIIZZ = onClickListener2;
    }
}
