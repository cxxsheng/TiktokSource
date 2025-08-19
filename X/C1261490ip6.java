package X;

import Y.ARunnableS41S0201000_27;
import android.os.Handler;
import com.bytedance.jarvis.experiencemap.config.Config;
import com.bytedance.jarvis.experiencemap.config.impl.ElseConfig;
import com.bytedance.jarvis.experiencemap.config.impl.InteractConfig;
import com.bytedance.jarvis.experiencemap.config.impl.VisionConfig;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0ip6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261490ip6 {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static volatile Config LIZIZ;

    public static void LIZ(Config config) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Handler handler;
        if (!LIZ.get()) {
            return;
        }
        LIZIZ = config;
        C1261340ior c1261340ior = C1261340ior.LJIIJ;
        c1261340ior.LJII = config;
        if (config != null) {
            Random random = new Random();
            InteractConfig interact = config.getInteract();
            if (interact != null && interact.isOpen() && C1261510ip8.LIZ(random, interact.getClickSamplingRate())) {
                z = true;
            } else {
                z = false;
            }
            C1261510ip8.LIZ = z;
            if (interact != null && interact.isOpen() && C1261510ip8.LIZ(random, interact.getClickTextSamplingRate())) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1261510ip8.LIZJ = z2;
            if (interact != null && interact.isOpen() && C1261510ip8.LIZ(random, interact.getScrollSamplingRate())) {
                z3 = true;
            } else {
                z3 = false;
            }
            C1261510ip8.LIZIZ = z3;
            VisionConfig vision = config.getVision();
            if (vision != null && vision.isOpen() && C1261510ip8.LIZ(random, vision.getPageSamplingRate())) {
                z4 = true;
            } else {
                z4 = false;
            }
            C1261510ip8.LIZLLL = z4;
            if (vision != null && vision.isOpen() && C1261510ip8.LIZ(random, vision.getFloatingSamplingRate())) {
                z5 = true;
            } else {
                z5 = false;
            }
            C1261510ip8.LJ = z5;
            if (vision != null && vision.isOpen() && C1261510ip8.LIZ(random, vision.getFeedSamplingRate())) {
                z6 = true;
            } else {
                z6 = false;
            }
            C1261510ip8.LJFF = z6;
            ElseConfig other = config.getOther();
            if (other != null && other.isOpen() && C1261510ip8.LIZ(random, other.getInflateSamplingRate())) {
                z7 = true;
            } else {
                z7 = false;
            }
            C1261510ip8.LJI = z7;
            if (other != null && other.isOpen() && C1261510ip8.LIZ(random, other.getFpsSceneSamplingRate())) {
                z8 = true;
            } else {
                z8 = false;
            }
            C1261510ip8.LJII = z8;
            C1261470ip4.LIZLLL.LIZJ = config.getCpuLight();
            C1262330iqS.LJ.LIZJ = config.getMemoryLight();
            C1282080jMJ.LJIIJ.LIZJ = config.getCpu();
            C1263280irz.LIZLLL.LIZJ = config.getGc();
            C1263850isu.LJIIJJI.LIZJ = config.getMemory();
            C0HSZ.LIZLLL.LIZJ = config.getTraffic();
            if (config.getIntervalTime() > 0) {
                c1261340ior.LJFF.getClass();
                if (RunnableC1261360iot.b == null) {
                    RunnableC1261360iot.b = C440490H8y.LIZIZ();
                }
                RunnableC1261360iot runnableC1261360iot = c1261340ior.LJFF;
                int intervalTime = config.getIntervalTime();
                runnableC1261360iot.getClass();
                int iMax = Math.max(intervalTime, 1000);
                Config config2 = c1261340ior.LJII;
                if (config2 != null && config2.getIntervalTime() > 0 && (handler = RunnableC1261360iot.b) != null) {
                    QmiHandler.postAtFrontOfQueue2(handler, new ARunnableS41S0201000_27(runnableC1261360iot, iMax, runnableC1261360iot, 0));
                    return;
                }
                return;
            }
        } else {
            C1261510ip8.LIZ = false;
            C1261510ip8.LIZJ = false;
            C1261510ip8.LIZIZ = false;
            C1261510ip8.LIZLLL = false;
            C1261510ip8.LJ = false;
            C1261510ip8.LJFF = false;
            C1261510ip8.LJI = false;
            C1261510ip8.LJII = false;
            C1261470ip4.LIZLLL.LIZJ = null;
            C1262330iqS.LJ.LIZJ = null;
            C1282080jMJ.LJIIJ.LIZJ = null;
            C1263280irz.LIZLLL.LIZJ = null;
            C1263850isu.LJIIJJI.LIZJ = null;
            C0HSZ.LIZLLL.LIZJ = null;
        }
        RunnableC1261360iot runnableC1261360iot2 = c1261340ior.LJFF;
        runnableC1261360iot2.getClass();
        Handler handler2 = RunnableC1261360iot.b;
        if (handler2 == null) {
            return;
        }
        QmiHandler.removeCallbacks2(handler2, runnableC1261360iot2);
    }
}
