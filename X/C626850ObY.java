package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.opengl.VideoColorRange;
import com.ss.avframework.utils.AVLog;
import java.nio.ByteBuffer;

/* renamed from: X.0ObY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C626850ObY {
    public long LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public int LIZ = -1;
    public int LJ = -1;

    public final synchronized void LIZ(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = this.LIZ;
        if (i3 != 0 && this.LIZJ < 10) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.LIZIZ < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return;
            }
            this.LIZIZ = jCurrentTimeMillis;
            int iCheckYuvFrameColorRange = VideoColorRange.checkYuvFrameColorRange(byteBuffer, i, i2);
            if (iCheckYuvFrameColorRange == 0 || iCheckYuvFrameColorRange == 1) {
                this.LIZ = iCheckYuvFrameColorRange;
            }
            this.LIZJ++;
            this.LIZLLL += System.currentTimeMillis() - jCurrentTimeMillis;
            return;
        }
        if (this.LJ != i3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remote yuv color range ");
            sb.append(this.LJ);
            sb.append(" maybe error, change to ");
            sb.append(this.LIZ);
            AVLog.logKibana(5, "RemoteYuvColorRangeReporter", StringBuilderCache.release(sb), null);
            this.LJ = this.LIZ;
        }
    }
}
