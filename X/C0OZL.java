package X;

import com.ss.avframework.livestreamv2.LiveStream;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0OZL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZL implements C0OZO {
    public static final String LJ = C0OZL.class.getSimpleName();
    public final WeakReference<LiveStream> LIZ;
    public final C0OZP LIZIZ;
    public int LIZJ;
    public final StringBuilder LIZLLL = new StringBuilder();

    public final LiveStream LIZLLL() {
        WeakReference<LiveStream> weakReference = this.LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public C0OZL(LiveStream liveStream) {
        this.LIZ = new WeakReference<>(liveStream);
        C0OZP pushBase = liveStream.getLiveStreamBuilder().getPushBase();
        this.LIZIZ = pushBase;
        this.LIZJ = pushBase.fps;
    }

    public static double LIZIZ(double d) {
        int i = 2;
        int i2 = 1;
        while (true) {
            int i3 = i - 1;
            if (i > 0) {
                i2 *= 10;
                i = i3;
            } else {
                return (Math.round(d * r4) * 1.0d) / i2;
            }
        }
    }

    @Override // X.C0OZO
    public final void LIZ(List<C0OZN> list) {
        if (!this.LIZIZ.liveFallbackFps) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        LiveStream liveStreamLIZLLL = LIZLLL();
        int i = this.LIZIZ.fps;
        String str = LJ;
        if (liveStreamLIZLLL != null && size >= 3) {
            if (i > 15) {
                double[] dArr = {0.1d, 0.3d, 0.6d};
                double d = 0.0d;
                int i2 = 0;
                double d2 = 0.0d;
                double d3 = 0.0d;
                double d4 = 0.0d;
                do {
                    double d5 = ((C0OZN) arrayList.get((size - 3) + i2)).LIZ;
                    double d6 = dArr[i2];
                    d += d5 * d6;
                    d2 += r11.LIZIZ * d6;
                    d4 += r11.LIZJ * d6;
                    d3 += r11.LIZLLL * d6;
                    i2++;
                } while (i2 < 3);
                double d7 = d4 / d3;
                this.LIZLLL.setLength(0);
                StringBuilder sb = this.LIZLLL;
                sb.append("Summaries of last 3 minutes: weightedAvgPreviewFps ");
                sb.append(LIZIZ(d));
                sb.append(", minus1FpsRatio ");
                sb.append(LIZIZ(d2 / d3));
                sb.append(", minus3FpsRatio ");
                sb.append(LIZIZ(d7));
                AVLog.iod(str, this.LIZLLL.toString());
                if (d < i - 2 || d7 > 0.5d) {
                    int i3 = this.LIZIZ.fps;
                    int i4 = ((i3 - 1) / 5) * 5;
                    if (i4 < i3) {
                        int iMax = Math.max(i4, 15);
                        this.LIZLLL.setLength(0);
                        StringBuilder sb2 = this.LIZLLL;
                        sb2.append("downgrade fps: ");
                        sb2.append(i3);
                        sb2.append(" -> ");
                        sb2.append(iMax);
                        AVLog.iow(str, this.LIZLLL.toString());
                        LIZJ(i3, iMax, "performance");
                        return;
                    }
                    return;
                }
            } else if (liveStreamLIZLLL == null) {
                return;
            }
            if (size >= 10 && i < this.LIZJ) {
                for (int i5 = size - 1; i5 >= size - 10 && i5 >= 0; i5--) {
                    if (((C0OZN) arrayList.get(i5)).LIZ + 0.2d < i) {
                        return;
                    }
                }
                int i6 = this.LIZIZ.fps;
                int i7 = ((i6 / 5) + 1) * 5;
                if (i7 > i6) {
                    int iMin = Math.min(i7, this.LIZJ);
                    this.LIZLLL.setLength(0);
                    StringBuilder sb3 = this.LIZLLL;
                    sb3.append("upgrade fps: ");
                    sb3.append(iMin);
                    sb3.append(" -> ");
                    sb3.append(iMin);
                    AVLog.iow(str, this.LIZLLL.toString());
                    LIZJ(i6, iMin, "performance");
                }
            }
        }
    }

    public final void LIZJ(int i, int i2, String str) {
        LiveStream liveStreamLIZLLL = LIZLLL();
        if (liveStreamLIZLLL != null) {
            if (liveStreamLIZLLL.getRcFpsEntrance() > 0 && !str.equals("checkFpsFallback") && !str.equals("rate-control")) {
                return;
            }
            TEBundle tEBundle = new TEBundle();
            tEBundle.setInt("fps", i2);
            if (liveStreamLIZLLL.getLiveStreamBuilder().isNetFpsAdaptiveEnable()) {
                tEBundle.setInt("maxFps", i2);
            }
            tEBundle.setString("from", str);
            liveStreamLIZLLL.updateSdkParams(tEBundle);
            liveStreamLIZLLL.reportFpsAdjust(i, i2, str);
            tEBundle.release();
        }
    }
}
