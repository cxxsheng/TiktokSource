package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21475018uH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final C21474118u8 LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;

    public C21475018uH() {
        this(null, null, null, null, false, false, null, 0, 0, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21475018uH)) {
            return false;
        }
        C21475018uH c21475018uH = (C21475018uH) obj;
        return Intrinsics.areEqual(this.LIZ, c21475018uH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21475018uH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21475018uH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21475018uH.LIZLLL) && Intrinsics.areEqual(this.LJ, c21475018uH.LJ) && this.LJFF == c21475018uH.LJFF && this.LJI == c21475018uH.LJI && Intrinsics.areEqual(this.LJII, c21475018uH.LJII) && this.LJIIIIZZ == c21475018uH.LJIIIIZZ && this.LJIIIZ == c21475018uH.LJIIIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        boolean z = this.LJFF;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (((iHashCode3 + i) * 31) + (this.LJI ? 1 : 0)) * 31;
        C21474118u8 c21474118u8 = this.LJII;
        return ((((i2 + (c21474118u8 != null ? c21474118u8.hashCode() : 0)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdVideoEntity(videoId=");
        sb.append(this.LIZ);
        sb.append(", videoModel=");
        sb.append(this.LIZIZ);
        sb.append(", videoUrl=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(", subTag=");
        sb.append(this.LJ);
        sb.append(", autoPlay=");
        sb.append(this.LJFF);
        sb.append(", defaultMute=");
        sb.append(this.LJI);
        sb.append(", expectConfig=");
        sb.append(this.LJII);
        sb.append(", sourceWidth=");
        sb.append(this.LJIIIIZZ);
        sb.append(", sourceHeight=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21475018uH(String str, String str2, String tag, String subTag, boolean z, boolean z2, C21474118u8 c21474118u8, int i, int i2, int i3) {
        str = (i3 & 1) != 0 ? null : str;
        str2 = (i3 & 2) != 0 ? null : str2;
        tag = (i3 & 8) != 0 ? "ad" : tag;
        subTag = (i3 & 16) != 0 ? "ad" : subTag;
        z = (i3 & 32) != 0 ? true : z;
        z2 = (i3 & 64) != 0 ? false : z2;
        c21474118u8 = (i3 & 128) != 0 ? null : c21474118u8;
        i = (i3 & 256) != 0 ? 0 : i;
        i2 = (i3 & 512) != 0 ? 0 : i2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = null;
        this.LIZLLL = tag;
        this.LJ = subTag;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = c21474118u8;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
    }
}
