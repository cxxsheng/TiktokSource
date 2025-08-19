package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470520oGF {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final ImageModel LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1470520oGF() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1470520oGF)) {
            return false;
        }
        C1470520oGF c1470520oGF = (C1470520oGF) obj;
        return this.LIZ == c1470520oGF.LIZ && this.LIZIZ == c1470520oGF.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1470520oGF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1470520oGF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1470520oGF.LJ) && Intrinsics.areEqual(this.LJFF, c1470520oGF.LJFF) && Intrinsics.areEqual(this.LJI, c1470520oGF.LJI) && Intrinsics.areEqual(this.LJII, c1470520oGF.LJII) && this.LJIIIIZZ == c1470520oGF.LJIIIIZZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageModel imageModel = this.LJ;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainCardInfo(cardId=");
        sb.append(this.LIZ);
        sb.append(", titleType=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", cover=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(", appName=");
        sb.append(this.LJFF);
        sb.append(", btnText=");
        sb.append(this.LJI);
        sb.append(", topIcon=");
        sb.append(this.LJII);
        sb.append(", showDuration=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1470520oGF LIZ(C1470520oGF c1470520oGF, String str, String str2, int i) {
        long j;
        int i2;
        ImageModel imageModel;
        String str3;
        String str4;
        int i3;
        String str5 = str2;
        String str6 = str;
        if ((i & 1) != 0) {
            j = c1470520oGF.LIZ;
        } else {
            j = 0;
        }
        if ((i & 2) != 0) {
            i2 = c1470520oGF.LIZIZ;
        } else {
            i2 = 0;
        }
        if ((i & 4) != 0) {
            str6 = c1470520oGF.LIZJ;
        }
        if ((i & 8) != 0) {
            str5 = c1470520oGF.LIZLLL;
        }
        String str7 = null;
        if ((i & 16) != 0) {
            imageModel = c1470520oGF.LJ;
        } else {
            imageModel = null;
        }
        if ((i & 32) != 0) {
            str3 = c1470520oGF.LJFF;
        } else {
            str3 = null;
        }
        if ((i & 64) != 0) {
            str4 = c1470520oGF.LJI;
        } else {
            str4 = null;
        }
        if ((i & 128) != 0) {
            str7 = c1470520oGF.LJII;
        }
        if ((i & 256) != 0) {
            i3 = c1470520oGF.LJIIIIZZ;
        } else {
            i3 = 0;
        }
        return new C1470520oGF(j, i2, str6, str5, imageModel, str3, str4, str7, i3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1470520oGF(String str, String str2, ImageModel imageModel, String str3, String str4, int i) {
        C1470440oG7 value;
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        ImageModel imageModel2 = imageModel;
        String strLJIILIIL = null;
        String str8 = (i & 4) != 0 ? null : str;
        str7 = (i & 8) != 0 ? null : str7;
        imageModel2 = (i & 16) != 0 ? null : imageModel2;
        str6 = (i & 32) != 0 ? null : str6;
        str5 = (i & 64) != 0 ? null : str5;
        if ((i & 128) != 0 && (value = C1470590oGM.LIZ.getValue()) != null) {
            strLJIILIIL = value.LJIILIIL();
        }
        this(0L, 0, str8, str7, imageModel2, str6, str5, strLJIILIIL, 0);
    }

    public C1470520oGF(long j, int i, String str, String str2, ImageModel imageModel, String str3, String str4, String str5, int i2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = imageModel;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = i2;
    }
}
