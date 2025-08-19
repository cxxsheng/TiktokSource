package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import java.util.List;

/* renamed from: X.13Oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20044813Oh {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final long LJII;
    public final SimVideoExtra LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJIILIIL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final SimVideoExtra LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LJIIL;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final boolean LJIIIIZZ() {
        if (this.LJIIIZ == 3) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        int i = this.LJIIIZ;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BitRateInfo{bitRate=");
        sb.append(this.LIZ);
        sb.append(", gearName='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", qualityType=");
        sb.append(this.LIZJ);
        sb.append(", isBytevc1=");
        sb.append(this.LIZLLL);
        sb.append(", urlKey='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", urlList=");
        sb.append(this.LJFF);
        sb.append(", checkSum='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", size=");
        sb.append(this.LJII);
        sb.append(", hdrType=");
        sb.append(this.LJIIIZ);
        sb.append(", hdrBit=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20044813Oh(int i, String str, int i2, int i3, String str2, List<String> list, String str3, long j, SimVideoExtra simVideoExtra, int i4, int i5, long j2, int i6, int i7) {
        this.LJIIJ = 8;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
        this.LJFF = list;
        this.LJI = str3;
        this.LJII = j;
        this.LJIIIIZZ = simVideoExtra;
        this.LJIIIZ = i4;
        this.LJIIJ = i5;
        this.LJIIJJI = j2;
        this.LJIIL = i6;
        this.LJIILIIL = i7;
    }
}
