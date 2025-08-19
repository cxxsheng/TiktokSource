package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.performance.LiveDegradeThresholdSetting;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2377971Hw8 {
    public int LIZ;
    public int LIZJ;
    public boolean LJFF;
    public boolean LJI;
    public final LiveDegradeThresholdSetting.AnchorDegradeSetting LJII;
    public long LIZIZ = -1;
    public long LIZLLL = -1;
    public double LJ = -1.0d;

    public C2377971Hw8(LiveDegradeThresholdSetting.AnchorDegradeSetting anchorDegradeSetting) {
        this.LJII = anchorDegradeSetting;
    }

    public final boolean LIZ(double d) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前性能数据： previewFps = ");
        sb.append(d);
        ALogger.d("IPerformanceStrategyManager", StringBuilderCache.release(sb));
        if (this.LJ < 0.0d) {
            this.LJ = d;
            this.LJFF = false;
            return false;
        }
        LiveDegradeThresholdSetting.AnchorDegradeSetting anchorDegradeSetting = this.LJII;
        long jMax = 60000;
        float fMax = 1.0f;
        if (anchorDegradeSetting != null) {
            jMax = Math.max(anchorDegradeSetting.previewFpsDuration, 60000L);
            fMax = Math.max(this.LJII.previewFpsDeviation, 1.0f);
        }
        if (this.LIZLLL > 0 && System.currentTimeMillis() - this.LIZLLL > jMax) {
            this.LIZLLL = -1L;
            this.LJ = d;
            this.LJFF = false;
            return this.LJI;
        }
        if (Math.abs(d - this.LJ) > fMax) {
            if (this.LIZLLL > 0) {
                this.LIZ = 2;
                this.LJFF = true;
                return true;
            }
            this.LIZLLL = System.currentTimeMillis();
        }
        return this.LJI;
    }

    public final boolean LIZIZ(double d, float f) {
        int iMax;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前性能数据： temperature = ");
        sb.append(f);
        sb.append(" ; seriousStallRate = ");
        sb.append(d);
        ALogger.d("IPerformanceStrategyManager", StringBuilderCache.release(sb));
        if (d > 0.0d && d < 1.0d) {
            this.LIZJ++;
            LiveDegradeThresholdSetting.AnchorDegradeSetting anchorDegradeSetting = this.LJII;
            if (anchorDegradeSetting != null) {
                iMax = Math.max(anchorDegradeSetting.uiStallSeriousCount, 2);
            } else {
                iMax = 2;
            }
            if (this.LIZJ >= iMax) {
                this.LIZ = 2;
                this.LIZJ = 0;
                this.LJI = true;
                return true;
            }
        }
        this.LIZJ = 0;
        this.LJI = false;
        if (this.LJFF) {
            return true;
        }
        LiveDegradeThresholdSetting.AnchorDegradeSetting anchorDegradeSetting2 = this.LJII;
        long jMax = 60000;
        float fMax = 38.0f;
        if (anchorDegradeSetting2 != null) {
            fMax = Math.max(anchorDegradeSetting2.temperatureAnchor, 38.0f);
            jMax = Math.max(this.LJII.temperatureDuration, 60000L);
        }
        if (f > fMax && System.currentTimeMillis() - this.LIZIZ >= jMax) {
            this.LIZ = 1;
            return true;
        }
        this.LIZIZ = -1L;
        return false;
    }
}
