package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLR {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;

    public C0PLR() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PLR)) {
            return false;
        }
        C0PLR c0plr = (C0PLR) obj;
        return Intrinsics.areEqual(this.LIZ, c0plr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0plr.LIZIZ) && this.LIZJ == c0plr.LIZJ && this.LIZLLL == c0plr.LIZLLL && Intrinsics.areEqual(this.LJ, c0plr.LJ) && Intrinsics.areEqual(this.LJFF, c0plr.LJFF) && Intrinsics.areEqual(this.LJI, c0plr.LJI) && Intrinsics.areEqual(this.LJII, c0plr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0plr.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraConnectConfig(rtmpUrl=");
        sb.append(this.LIZ);
        sb.append(", resolution=");
        sb.append(this.LIZIZ);
        sb.append(", fps=");
        sb.append(this.LIZJ);
        sb.append(", bps=");
        sb.append(this.LIZLLL);
        sb.append(", cameraName=");
        sb.append(this.LJ);
        sb.append(", cameraModel=");
        sb.append(this.LJFF);
        sb.append(", cameraSource=");
        sb.append(this.LJI);
        sb.append(", connectStatus=");
        sb.append(this.LJII);
        sb.append(", shootingMood=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0PLR(int i) {
        this(0, 0, "", "", null, null, null, null, "");
    }

    public C0PLR(int i, int i2, String rtmpUrl, String resolution, String str, String str2, String str3, Integer num, String str4) {
        Intrinsics.checkNotNullParameter(rtmpUrl, "rtmpUrl");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.LIZ = rtmpUrl;
        this.LIZIZ = resolution;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = num;
        this.LJIIIIZZ = str4;
    }

    public static C0PLR LIZ(C0PLR c0plr, String str, String str2, int i, String str3, String str4, String str5, Integer num, int i2) {
        int i3;
        String str6;
        Integer num2 = num;
        String str7 = str5;
        String str8 = str3;
        int i4 = i;
        String resolution = str2;
        String str9 = str4;
        String rtmpUrl = str;
        if ((i2 & 1) != 0) {
            rtmpUrl = c0plr.LIZ;
        }
        if ((i2 & 2) != 0) {
            resolution = c0plr.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            i4 = c0plr.LIZJ;
        }
        if ((i2 & 8) != 0) {
            i3 = c0plr.LIZLLL;
        } else {
            i3 = 0;
        }
        if ((i2 & 16) != 0) {
            str8 = c0plr.LJ;
        }
        if ((i2 & 32) != 0) {
            str9 = c0plr.LJFF;
        }
        if ((i2 & 64) != 0) {
            str7 = c0plr.LJI;
        }
        if ((i2 & 128) != 0) {
            num2 = c0plr.LJII;
        }
        if ((i2 & 256) != 0) {
            str6 = c0plr.LJIIIIZZ;
        } else {
            str6 = null;
        }
        c0plr.getClass();
        Intrinsics.checkNotNullParameter(rtmpUrl, "rtmpUrl");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return new C0PLR(i4, i3, rtmpUrl, resolution, str8, str9, str7, num2, str6);
    }
}
