package X;

import android.os.Handler;
import com.bytedance.jarvis.experiencemap.config.Config;
import com.bytedance.jarvis.experiencemap.constant.impl.sense.vision.Vision;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0iox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261400iox {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, boolean z) {
        Handler handler;
        Handler handler2;
        if (j == Vision.APP.getGroupId()) {
            if (z) {
                C1261570ipE.LJ(C1282220jMX.LJJ, System.currentTimeMillis(), "App", null);
            } else {
                Config config = C1261340ior.LJIIJ.LJII;
                if (config != null && config.getReportMode() >= 2) {
                    C1261570ipE.LIZJ(C1282220jMX.LJJI, System.currentTimeMillis(), "App");
                } else {
                    C1261570ipE.LJ(C1282220jMX.LJJI, System.currentTimeMillis(), "App", null);
                }
            }
            C1261340ior c1261340ior = C1261340ior.LJIIJ;
            Config config2 = c1261340ior.LJII;
            if (config2 != null && config2.getIntervalTime() > 0 && config2.getBgIntervalTime() > config2.getIntervalTime()) {
                if (z) {
                    final RunnableC1261360iot runnableC1261360iot = c1261340ior.LJFF;
                    final int bgIntervalTime = config2.getBgIntervalTime();
                    final int intervalTime = config2.getIntervalTime();
                    runnableC1261360iot.getClass();
                    Config config3 = c1261340ior.LJII;
                    if (config3 != null && config3.getIntervalTime() > 0 && (handler2 = RunnableC1261360iot.b) != null) {
                        QmiHandler.postAtFrontOfQueue2(handler2, new Runnable() { // from class: X.0ioy
                            @Override // java.lang.Runnable
                            public final void run() {
                                RunnableC1261360iot runnableC1261360iot2 = runnableC1261360iot;
                                int i = bgIntervalTime;
                                int i2 = intervalTime;
                                RunnableC1261360iot runnableC1261360iot3 = runnableC1261360iot;
                                Integer numPeek = runnableC1261360iot2.a.peek();
                                if (numPeek != null && runnableC1261360iot2.a.remove(Integer.valueOf(i))) {
                                    runnableC1261360iot2.a.offer(Integer.valueOf(i2));
                                    Integer numPeek2 = runnableC1261360iot2.a.peek();
                                    if (numPeek2 != null && !numPeek2.equals(numPeek)) {
                                        QmiHandler.removeCallbacks2(RunnableC1261360iot.b, runnableC1261360iot3);
                                        RunnableC1261360iot.b.postDelayed(runnableC1261360iot3, numPeek2.intValue());
                                    }
                                }
                            }
                        });
                    }
                } else {
                    final RunnableC1261360iot runnableC1261360iot2 = c1261340ior.LJFF;
                    final int intervalTime2 = config2.getIntervalTime();
                    final int bgIntervalTime2 = config2.getBgIntervalTime();
                    runnableC1261360iot2.getClass();
                    Config config4 = c1261340ior.LJII;
                    if (config4 != null && config4.getIntervalTime() > 0 && (handler = RunnableC1261360iot.b) != null) {
                        QmiHandler.postAtFrontOfQueue2(handler, new Runnable() { // from class: X.0ioy
                            @Override // java.lang.Runnable
                            public final void run() {
                                RunnableC1261360iot runnableC1261360iot22 = runnableC1261360iot2;
                                int i = intervalTime2;
                                int i2 = bgIntervalTime2;
                                RunnableC1261360iot runnableC1261360iot3 = runnableC1261360iot2;
                                Integer numPeek = runnableC1261360iot22.a.peek();
                                if (numPeek != null && runnableC1261360iot22.a.remove(Integer.valueOf(i))) {
                                    runnableC1261360iot22.a.offer(Integer.valueOf(i2));
                                    Integer numPeek2 = runnableC1261360iot22.a.peek();
                                    if (numPeek2 != null && !numPeek2.equals(numPeek)) {
                                        QmiHandler.removeCallbacks2(RunnableC1261360iot.b, runnableC1261360iot3);
                                        RunnableC1261360iot.b.postDelayed(runnableC1261360iot3, numPeek2.intValue());
                                    }
                                }
                            }
                        });
                    }
                }
            }
            C1261370iou.LIZIZ.LIZJ();
            return;
        }
        if (j != Vision.ACTIVITY.getGroupId() && j != Vision.FRAGMENT.getGroupId()) {
            return;
        }
        C1261380iov.LIZIZ.LIZJ();
    }
}
