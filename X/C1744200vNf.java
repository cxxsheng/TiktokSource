package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744200vNf {
    public final int LIZ;
    public final LinkScene LIZIZ;
    public final Throwable LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1744200vNf)) {
            return false;
        }
        C1744200vNf c1744200vNf = (C1744200vNf) obj;
        return this.LIZ == c1744200vNf.LIZ && this.LIZIZ == c1744200vNf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1744200vNf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1744200vNf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1744200vNf.LJ) && Intrinsics.areEqual(this.LJFF, c1744200vNf.LJFF) && Intrinsics.areEqual(this.LJI, c1744200vNf.LJI) && Intrinsics.areEqual(this.LJII, c1744200vNf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1744200vNf.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        LinkScene linkScene = this.LIZIZ;
        int iHashCode = (i + (linkScene == null ? 0 : linkScene.hashCode())) * 31;
        Throwable th = this.LIZJ;
        int iHashCode2 = (iHashCode + (th == null ? 0 : th.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendMsgCheckEvent(type=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", stack=");
        sb.append(this.LIZJ);
        sb.append(", checker=");
        sb.append(this.LIZLLL);
        sb.append(", cid=");
        sb.append(this.LJ);
        sb.append(", msgType=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(", enterMethod=");
        sb.append(this.LJII);
        sb.append(", key=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1744200vNf(int i, LinkScene linkScene, Throwable th, String str, String str2, Integer num, String str3, String str4, String str5, int i2) {
        th = (i2 & 4) != 0 ? null : th;
        str = (i2 & 8) != 0 ? null : str;
        str2 = (i2 & 16) != 0 ? null : str2;
        num = (i2 & 32) != 0 ? null : num;
        str3 = (i2 & 64) != 0 ? null : str3;
        str4 = (i2 & 128) != 0 ? null : str4;
        str5 = (i2 & 256) != 0 ? null : str5;
        this.LIZ = i;
        this.LIZIZ = linkScene;
        this.LIZJ = th;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
