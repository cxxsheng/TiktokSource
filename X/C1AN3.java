package X;

import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1AN3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AN3 {
    public float LIZ;
    public long LIZIZ;
    public final float LIZJ;
    public long LIZLLL;

    public C1AN3(float f) {
        this.LIZJ = f;
    }

    public final void LIZJ(long j) {
        long jMin = Math.min(this.LIZIZ, j);
        this.LIZIZ = jMin;
        this.LIZ = jMin / this.LIZJ;
    }

    public final void LIZLLL(float f, long j) {
        long jMin = Math.min(Math.min(this.LIZIZ, (long) (j / f)), this.LIZLLL);
        this.LIZIZ = jMin;
        this.LIZ = jMin / this.LIZJ;
    }

    @JvmStatic
    public static final long LIZ(float f, List videoSegmentList) {
        Intrinsics.checkNotNullParameter(videoSegmentList, "videoSegmentList");
        if (Lists.isEmpty(videoSegmentList)) {
            return 0L;
        }
        Iterator it = videoSegmentList.iterator();
        float f2 = 0.0f;
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            if (!videoSegment.j) {
                f2 += (videoSegment.e - videoSegment.d) / (videoSegment.f * f);
            }
        }
        return (long) f2;
    }

    @JvmStatic
    public static final Pair LIZIZ(long j, int i, float f, List videoList) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Iterator it = videoList.iterator();
        float f2 = 0.0f;
        int iRoundToInt = 0;
        float f3 = 0.0f;
        while (it.hasNext()) {
            VideoSegment videoSegment = (VideoSegment) it.next();
            if (!videoSegment.j) {
                float f4 = j;
                if (f4 < f2) {
                    break;
                }
                float f5 = f2 + ((videoSegment.e - videoSegment.d) / videoSegment.f);
                if (f4 >= f5) {
                    iRoundToInt += MathKt__MathJVMKt.roundToInt((float) Math.ceil(r1 / f));
                } else {
                    float f6 = f4 - f2;
                    int i2 = (int) (f6 / f);
                    iRoundToInt += i2;
                    f3 = ((f6 - (i2 * f)) / f) * i;
                }
                f2 = f5;
            }
        }
        return new Pair(Integer.valueOf(iRoundToInt), Float.valueOf(f3));
    }
}
