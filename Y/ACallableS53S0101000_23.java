package Y;

import X.C1024710cfC;
import X.C1024730cfE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACallableS53S0101000_23 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS53S0101000_23 aCallableS53S0101000_23) {
        Aweme awemeQueryAweme = null;
        try {
            String str = ((C1024710cfC) aCallableS53S0101000_23.l0).LIZ;
            String tabIndex = String.valueOf(aCallableS53S0101000_23.i1);
            DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
            Intrinsics.checkNotNullParameter(tabIndex, "tabIndex");
            DetailFeedManager.LIZ.getClass();
            awemeQueryAweme = DetailFeedManager.LIZ().queryAweme(str, null, 1, tabIndex);
            return awemeQueryAweme;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.PushPublishToFeed$requestPublish$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return awemeQueryAweme;
        }
    }

    public static final Object call$1(ACallableS53S0101000_23 aCallableS53S0101000_23) {
        try {
            String str = ((C1024730cfE) aCallableS53S0101000_23.l0).LIZ;
            String tabIndex = String.valueOf(aCallableS53S0101000_23.i1);
            DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
            Intrinsics.checkNotNullParameter(tabIndex, "tabIndex");
            DetailFeedManager.LIZ.getClass();
            return DetailFeedManager.LIZ().queryAweme(str, "im_unread_feed", 1, tabIndex);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.PushPublishToFeed$requestIMPushReceive$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049 A[Catch: Exception -> 0x0066, TryCatch #0 {Exception -> 0x0066, blocks: (B:22:0x003b, B:24:0x0049, B:26:0x004f, B:28:0x0055), top: B:41:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS53S0101000_23 r8) {
        /*
            int r0 = r8.i1
            if (r0 != 0) goto La7
            java.lang.Object r4 = r8.l0
            com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache.PoiCardCacheManager r4 = (com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache.PoiCardCacheManager) r4
            int r2 = r4.LIZ
            r0 = 2
            r1 = 1
            if (r2 != r0) goto L38
            r0 = 1
        Lf:
            r3 = 0
            if (r0 == 0) goto L29
            X.0cAf r0 = r4.LIZIZ()
            if (r0 == 0) goto L36
            kotlin.Pair r7 = r0.LIZIZ()
        L1c:
            java.lang.Object r6 = r8.l0
            com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache.PoiCardCacheManager r6 = (com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.cardcache.PoiCardCacheManager) r6
            if (r7 == 0) goto L3a
            java.lang.Object r4 = r7.getFirst()
            java.lang.String r4 = (java.lang.String) r4
            goto L3b
        L29:
            if (r2 != r1) goto L36
            X.0cAf r0 = r4.LIZIZ()
            if (r0 == 0) goto L36
            kotlin.Pair r7 = r0.LJI()
            goto L1c
        L36:
            r7 = r3
            goto L1c
        L38:
            r0 = 0
            goto Lf
        L3a:
            r4 = r3
        L3b:
            com.google.gson.Gson r1 = X.C09E0.LIZ()     // Catch: java.lang.Exception -> L66
            java.lang.Class<com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct> r0 = com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct.class
            java.lang.Object r1 = r1.fromJson(r4, r0)     // Catch: java.lang.Exception -> L66
            com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct r1 = (com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct) r1     // Catch: java.lang.Exception -> L66
            if (r1 == 0) goto L84
            java.lang.Integer r0 = r1.getCacheSource()     // Catch: java.lang.Exception -> L66
            if (r0 == 0) goto L85
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L66
            if (r0 != 0) goto L85
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L66
            r1.setCacheSource(r0)     // Catch: java.lang.Exception -> L66
            com.google.gson.Gson r0 = X.C09E0.LIZ()     // Catch: java.lang.Exception -> L66
            java.lang.String r4 = r0.toJson(r1)     // Catch: java.lang.Exception -> L66
            goto L85
        L66:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.p.dc.p.sho23.car16.poi117"
            java.lang.String r2 = "val1notstr5"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.String r2 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r6)
            java.lang.String r1 = "parse error: "
            java.lang.String r0 = r5.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)
        L84:
            r4 = r3
        L85:
            if (r7 == 0) goto L8d
            java.lang.Object r3 = r7.getSecond()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData r3 = (com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData) r3
        L8d:
            if (r4 == 0) goto La7
            int r0 = r4.length()
            if (r0 == 0) goto La7
            if (r3 == 0) goto La7
            X.1IsM r2 = X.C2401111IsM.LIZIZ
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            byte[] r1 = r4.getBytes(r0)
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.LLJI(r1, r3)
        La7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS53S0101000_23.call$2(Y.ACallableS53S0101000_23):java.lang.Object");
    }

    public ACallableS53S0101000_23(C1024730cfE c1024730cfE, int i) {
        this.$t = i;
        this.l0 = c1024730cfE;
        this.i1 = 0;
    }

    public ACallableS53S0101000_23(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
