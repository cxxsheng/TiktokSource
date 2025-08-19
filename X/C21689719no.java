package X;

import android.text.TextUtils;
import com.alibaba.a.a.a;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import com.ut.mini.UTTracker;
import com.ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.ut.mini.internal.UTTeamWork;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.19no, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21689719no extends AbstractC21689919nq {
    public static C21689719no LIZIZ;
    public boolean LIZ;

    public static synchronized C21689719no LIZIZ() {
        if (LIZIZ == null) {
            LIZIZ = new C21689719no();
        }
        return LIZIZ;
    }

    public final synchronized C21689819np LIZJ() {
        if (this.LIZ) {
            return new C21689819np(2);
        }
        if (C21690519nw.LJ == null) {
            return new C21689819np(1);
        }
        if (!LIZLLL()) {
            return new C21689819np(3);
        }
        this.LIZ = true;
        return new C21689819np(0);
    }

    public static boolean LIZLLL() {
        try {
            UTAnalytics.getInstance().setContext(C21690519nw.LJ);
            UTAnalytics.getInstance().setAppApplicationInstance(C21690519nw.LJ);
            UTAnalytics.getInstance().setRequestAuthentication(new UTSecuritySDKRequestAuthentication(C21690519nw.LIZ, ""));
            UTAnalytics.getInstance().turnOffAutoPageTrack();
            UTTracker tracker = UTAnalytics.getInstance().getTracker("aliTradeLiteSdk");
            if (tracker != null) {
                tracker.setGlobalProperty("sdk_version", C21690519nw.LJFF);
                return true;
            }
            return true;
        } catch (Throwable unused) {
            int i = C1278940jHF.LIZ;
            a.a(false);
            UTTeamWork.getInstance().turnOffRealTimeDebug();
            return false;
        }
    }

    public static void LIZ(String str, Map map) throws IOException {
        if (C21690019nr.LIZIZ().LIZ() == null) {
            C21691019o1.LIZ().getClass();
            C21691019o1.LIZIZ();
        }
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        uTCustomHitBuilder.setDurationOnEvent(60L);
        uTCustomHitBuilder.setEventPage("");
        uTCustomHitBuilder.setProperties(map);
        Map<String, String> mapBuild = uTCustomHitBuilder.build();
        TextUtils.isEmpty("aliTradeLiteSdk");
        UTTracker tracker = UTAnalytics.getInstance().getTracker("aliTradeLiteSdk");
        if (tracker != null) {
            tracker.send(mapBuild);
        }
    }
}
