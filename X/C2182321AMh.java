package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1AMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182321AMh {
    public final HashMap<String, Float> LIZ = new HashMap<>();
    public final HashMap<String, Float> LIZIZ = new HashMap<>();
    public long LIZJ;
    public long LIZLLL;
    public float LJ;
    public long LJFF;
    public float LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final float LJIIIZ;
    public boolean LJIIJ;

    public C2182321AMh(List<VideoSegment> list, float f) {
        this.LJIIIZ = f;
        for (VideoSegment videoSegment : list) {
            this.LIZ.put(videoSegment.LJI(true), Float.valueOf(videoSegment.LJII()));
        }
    }

    public final void LIZIZ(float f, List list) {
        long j;
        int size;
        if (C410370FwG.LIZ(list)) {
            CukaieManifest.LJFF().w("videoSegmentList is empty");
            j = 0;
        } else {
            Iterator it = list.iterator();
            float fLJ = 0.0f;
            while (it.hasNext()) {
                VideoSegment videoSegment = (VideoSegment) it.next();
                if (!videoSegment.j) {
                    fLJ += (videoSegment.LJ() - videoSegment.LJIIIIZZ()) / (videoSegment.LJII() * f);
                }
            }
            j = (long) fLJ;
        }
        this.LIZJ = j;
        this.LJFF = C2182331AMi.LIZJ(j);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoMultiDur: ");
        sb.append(this.LIZJ);
        sb.append(" maxCutDuration is ");
        sb.append(this.LJFF);
        sb.append(" videoSize is ");
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb.append(size);
        interfaceC699930RQuLJFF.w(StringBuilderCache.release(sb));
        long j2 = this.LJII;
        if (j2 > 0) {
            if (this.LJIIJ) {
                this.LJFF = j2;
            } else {
                this.LJFF = Math.min(this.LIZJ, j2);
            }
        }
        float f2 = this.LJFF / this.LJIIIZ;
        this.LJ = f2;
        this.LJI = (AVViewConfig.LIZ().LIZJ * 1.0f) / f2;
        long j3 = this.LJIIIIZZ;
        if (j3 > 0) {
            this.LJI = j3 / this.LJ;
        }
        for (Map.Entry<String, Float> entry : this.LIZ.entrySet()) {
            this.LIZIZ.put(entry.getKey(), Float.valueOf(this.LJ * entry.getValue().floatValue() * f));
        }
    }

    public static long LIZ(List list, float f, float f2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!((VideoSegment) list.get(i2)).j) {
                arrayList.add(list.get(i2));
            }
        }
        long jLJIIIIZZ = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= arrayList.size()) {
                break;
            }
            long jLJ = (long) ((r9.LJ() - r9.LJIIIIZZ()) / (((VideoSegment) arrayList.get(i3)).LJII() * f2));
            float f3 = jLJ;
            if (f <= f3) {
                i = i3;
                break;
            }
            jLJIIIIZZ += jLJ;
            f -= f3;
            i3++;
        }
        if (i3 == arrayList.size()) {
            return jLJIIIIZZ;
        }
        if (i != 0 || ((VideoSegment) arrayList.get(i)).LJII() == 0.0f) {
            jLJIIIIZZ += ((VideoSegment) arrayList.get(i)).LJIIIIZZ();
        }
        return (long) (jLJIIIIZZ + f);
    }

    public final void LIZJ(int i, long j, float f, String str) {
        long j2 = (long) (j / f);
        this.LIZLLL = j2;
        this.LJFF = C2182331AMi.LIZJ(j2);
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path: ");
        sb.append(str);
        sb.append(" maxCutDuration is ");
        sb.append(this.LJFF);
        interfaceC699930RQuLJFF.w(StringBuilderCache.release(sb));
        long j3 = this.LJII;
        if (j3 > 0) {
            if (this.LJIIJ) {
                this.LJFF = j3;
            } else {
                this.LJFF = Math.min(this.LIZLLL, j3);
            }
        }
        float f2 = this.LJFF / this.LJIIIZ;
        this.LJ = f2;
        if (i == 0) {
            this.LJI = (AVViewConfig.LIZ().LIZJ * 1.0f) / f2;
        } else {
            this.LJI = 500.0f / f2;
        }
        long j4 = this.LJIIIIZZ;
        if (j4 > 0) {
            this.LJI = j4 / this.LJ;
        }
        this.LIZIZ.put(str, Float.valueOf(this.LJ * f));
    }
}
