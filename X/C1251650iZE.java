package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.utils.LazyInitUtils;
import com.ss.android.ugc.aweme.legoImp.configservice.LaunchTimeProviderServiceImpl;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251650iZE {
    public static String LIZIZ;
    public static boolean LIZLLL;
    public static final C1251650iZE LIZ = new C1251650iZE();
    public static long LIZJ = System.currentTimeMillis();

    public final synchronized void LIZJ(String certToken) {
        Intrinsics.checkNotNullParameter(certToken, "certToken");
        if (LIZIZ != null) {
            return;
        }
        LIZJ = System.currentTimeMillis();
        LIZIZ = certToken;
    }

    public final synchronized void LIZ(String certToken, LocationException locationException) {
        Intrinsics.checkNotNullParameter(certToken, "certToken");
        if (!Intrinsics.areEqual(certToken, LIZIZ)) {
            return;
        }
        if (LIZLLL) {
            return;
        }
        LIZIZ(certToken, locationException);
        LIZLLL = true;
    }

    public static void LIZIZ(String str, LocationException locationException) {
        boolean z;
        String str2;
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int bootType = 1;
        if (locationException == null) {
            z = true;
        } else {
            z = false;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (locationException == null) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilder.appendParam("success", str2);
        if (!z) {
            if (locationException != null && (string = locationException.toString()) != null) {
                if (string.length() > 100) {
                    string = string.substring(0, 100);
                    Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                }
            } else {
                string = "undefined";
            }
            eventMapBuilder.appendParam("fail_reason", string);
        }
        eventMapBuilder.appendParam("cert_token", str);
        InterfaceC1251690iZI interfaceC1251690iZI = C1251660iZF.LIZ;
        if (interfaceC1251690iZI != null) {
            bootType = interfaceC1251690iZI.getBootType();
        }
        eventMapBuilder.appendParam("boot_type", bootType);
        long j = LIZJ;
        AtomicInteger atomicInteger = C1251660iZF.LIZIZ;
        if (atomicInteger.get() < 2 && C1251660iZF.LIZJ == 0) {
            LazyInitUtils.initValueSafe(atomicInteger, new Runnable() { // from class: X.0iZD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1251660iZF.LIZJ = LaunchTimeProviderServiceImpl.LIZ().getLaunchTime();
                }
            });
        }
        eventMapBuilder.appendParam("start_time", j - C1251660iZF.LIZJ);
        if (atomicInteger.get() < 2 && C1251660iZF.LIZJ == 0) {
            LazyInitUtils.initValueSafe(atomicInteger, new Runnable() { // from class: X.0iZD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1251660iZF.LIZJ = LaunchTimeProviderServiceImpl.LIZ().getLaunchTime();
                }
            });
        }
        eventMapBuilder.appendParam("end_time", jCurrentTimeMillis - C1251660iZF.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("location_boot_locate_result", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.location.locate.BootLocateReporter", "com.ss.android.ugc.aweme.location.locate.BootLocateReporter", "report", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/location/LocationException;)V", "0");
    }
}
