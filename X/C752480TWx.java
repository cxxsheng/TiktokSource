package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752480TWx {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C752480TWx)) {
            return false;
        }
        C752480TWx c752480TWx = (C752480TWx) obj;
        return this.LIZ == c752480TWx.LIZ && this.LIZIZ == c752480TWx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c752480TWx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c752480TWx.LIZLLL) && Intrinsics.areEqual(this.LJ, c752480TWx.LJ) && Intrinsics.areEqual(this.LJFF, c752480TWx.LJFF) && this.LJI == c752480TWx.LJI && this.LJII == c752480TWx.LJII;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvDownloadParams(shootDuration=");
        sb.append(this.LIZ);
        sb.append(", auditionDuration=");
        sb.append(this.LIZIZ);
        sb.append(", originalPath=");
        sb.append(this.LIZJ);
        sb.append(", accompanimentPath=");
        sb.append(this.LIZLLL);
        sb.append(", lyricPath=");
        sb.append(this.LJ);
        sb.append(", tuningMidiPath=");
        sb.append(this.LJFF);
        sb.append(", fullSongDuration=");
        sb.append(this.LJI);
        sb.append(", supportFullSong=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C752480TWx(String str, String str2, int i, int i2, int i3, String str3, String str4, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = i3;
        this.LJII = z;
    }
}
