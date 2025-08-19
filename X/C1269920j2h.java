package X;

import com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptAB;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.location.LightLocateColdPullTypeSetting;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.route_monitor.ComponentType;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0j2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269920j2h {
    public static int LIZ;
    public static boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static final Object LIZLLL = new Object();
    public static boolean LJ;

    @JvmStatic
    public static final String LIZLLL(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "all" : "wifi" : "cell";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ() {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptimizeOptAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 1
            if (r0 != 0) goto L5d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptimizeOptAB.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptimizeOptAB.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptimizeOptAB.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJI(r2)
            if (r0 != 0) goto L5d
        L44:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptimizeOptAB.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJI(r2)
            if (r0 == 0) goto L70
        L5d:
            boolean r0 = X.C1269920j2h.LIZJ
            if (r0 != 0) goto L70
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r1 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = r1.isLocationPermissionsGranted(r0)
            if (r0 == 0) goto L70
            return r2
        L70:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1269920j2h.LJ():boolean");
    }

    public static boolean LIZIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return true;
            }
            if (num.intValue() == 4 && ((Boolean) LightLocateColdPullTypeSetting.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LIZJ(ComponentType componentType, int i) {
        boolean z;
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        long j = C997103oM.LIZ.LJIIIIZZ;
        String strLIZLLL = LIZLLL(ColdBootLightLocateOptAB.LIZ());
        int i2 = 1;
        if (componentType == ComponentType.ACTIVITY) {
            z = true;
        } else {
            z = false;
        }
        FeedCacheLoader.LIZ.getClass();
        if (!FeedCacheLoader.LJI(true)) {
            i2 = 2;
        }
        return companion.getLightLocationInfoBeforeInit(j, strLIZLLL, z, i2, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJI(true) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJI(true) != false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.retrofit2.mime.TypedByteArray LIZ(int r10, java.lang.String r11, com.bytedance.retrofit2.client.Request r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1269920j2h.LIZ(int, java.lang.String, com.bytedance.retrofit2.client.Request):com.bytedance.retrofit2.mime.TypedByteArray");
    }
}
