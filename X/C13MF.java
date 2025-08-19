package X;

import android.app.Application;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.entry.api.sensor.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13MF, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MF {
    public static boolean LIZ;
    public static boolean LIZJ;
    public static final C1268090izk LIZIZ = new C1268090izk();
    public static boolean LIZLLL = true;

    public static float LIZJ() {
        if (LIZJ && !LIZ) {
            LIZLLL();
        }
        return LIZIZ.a;
    }

    public static int LIZ() {
        Application application = C20059413Tx.LIZ;
        int i = -1;
        if (application == null) {
            return -1;
        }
        try {
            i = 1;
            if (Settings.System.getInt(application.getContentResolver(), "screen_brightness_mode") == 1) {
                return 1;
            }
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.ut.bri1", "gautbri", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return i;
        }
    }

    public static int LIZIZ() {
        Application application = C20059413Tx.LIZ;
        int i = -1;
        if (application == null) {
            return -1;
        }
        try {
            i = Settings.System.getInt(application.getContentResolver(), "screen_brightness");
            return i;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.ut.bri1", "gbri", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return i;
        }
    }

    public static void LIZLLL() {
        if (!LIZJ || LIZLLL || LIZ) {
            return;
        }
        LIZ = true;
        Application application = C20059413Tx.LIZ;
        if (application == null) {
            return;
        }
        try {
            Object systemService = application.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            SensorManager sensorManager = (SensorManager) systemService;
            if (C20059413Tx.LJIIJ == null) {
                C20059413Tx.LJIIJ = C20059413Tx.LIZIZ().createBpeaLightSensor(sensorManager);
            }
            Sensor sensor = C20059413Tx.LJIIJ;
            if (sensor == null) {
                return;
            }
            SensorEntry.Companion.registerListener(sensorManager, LIZIZ, sensor, 3, C20059413Tx.LJFF(true));
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ut.bri1", "regligsen1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
        }
    }
}
