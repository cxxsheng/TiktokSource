package X;

import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;

/* renamed from: X.0KVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522850KVs {
    public static Integer LIZ = 0;
    public static long LIZIZ = -1;

    public static Integer LIZ() {
        Integer numValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ >= 20000) {
            try {
                SimpleLocationHelper instance = SimpleLocationHelper.Companion.getINSTANCE();
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-feed_smart_volume_balance");
                tokenCertWith.auth("coyn");
                LocationResult locationFromCache = instance.getLocationFromCache(tokenCertWith);
                if (locationFromCache != null) {
                    numValueOf = Integer.valueOf(locationFromCache.getLocateType());
                } else {
                    numValueOf = null;
                }
                LIZ = numValueOf;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mll1", "gloc1ty", "java/lang/Throwable", ProfileManager.VERSION);
            }
            LIZIZ = jCurrentTimeMillis;
        }
        return LIZ;
    }
}
