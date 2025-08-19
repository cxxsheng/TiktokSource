package X;

import com.vivo.media.common.motionphoto.MotionPhotoMetadata;
import java.util.List;

/* renamed from: X.1A2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177231A2s {
    public final long LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final List<C2177261A2v> LJFF;

    public final String toString() {
        return "MotionPhotoDescription{photoPresentationTimestampUs=" + this.LIZ + ", isMotionPhoto=" + this.LIZIZ + ", vMotionPhotoVersion=" + this.LIZJ + ", vMotionPhotoSource=" + this.LIZLLL + ", items=" + this.LJFF + '}';
    }

    public final MotionPhotoMetadata LIZ(long j) {
        long j2;
        if (this.LJFF.size() < 2) {
            return null;
        }
        int size = this.LJFF.size() - 1;
        long j3 = -1;
        long j4 = -1;
        long j5 = -1;
        long j6 = -1;
        boolean z = false;
        while (true) {
            if (size < 0) {
                break;
            }
            C2177261A2v c2177261A2v = this.LJFF.get(size);
            boolean zEquals = "video/mp4".equals(c2177261A2v.LIZ) | z;
            if (size == 0) {
                j -= c2177261A2v.LIZLLL;
                j2 = 0;
            } else {
                j2 = j - c2177261A2v.LIZJ;
            }
            long j7 = j;
            j = j2;
            if (zEquals && j != j7) {
                j6 = j7 - j;
                j5 = j;
                z = false;
            } else {
                z = zEquals;
            }
            if (size == 0) {
                j3 = j;
                j4 = j7;
                break;
            }
            size--;
        }
        if (j5 == -1 || j6 == -1 || j3 == -1 || j4 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j3, j4, this.LIZ, j5, j6, this.LIZJ, this.LIZLLL, this.LJ, this.LIZIZ);
    }

    public C2177231A2s(int i, String str, int i2, List list, long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
        this.LJFF = list;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
    }
}
