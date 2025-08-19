package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975950bOY {
    public static final C975950bOY LIZ = new C975950bOY();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[Catch: all -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x003f, blocks: (B:3:0x0007, B:5:0x000f, B:7:0x0015, B:9:0x0019, B:11:0x001f, B:13:0x002a, B:17:0x0039), top: B:33:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(X.C973600bKl r5) {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r2 = "pull_type"
            com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L3f
            boolean r0 = r0.isJsbRefreshFeed()     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L39
            java.lang.Object r1 = r5.LIZJ     // Catch: java.lang.Throwable -> L3f
            boolean r0 = r1 instanceof X.C976430bPK     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L39
            X.0bPK r1 = (X.C976430bPK) r1     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L39
            java.lang.String r0 = r1.LIZ()     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L39
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            boolean r0 = r1.has(r2)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L39
            int r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r1, r2)     // Catch: java.lang.Throwable -> L3f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L3f
            if (r0 == 0) goto L52
            int r0 = r0.intValue()
            return r0
        L39:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L3f
            goto L52
        L3f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.aw.groupon.bi.f.nea90"
            java.lang.String r0 = "gpultyflyex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L52:
            com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType r0 = r5.LIZIZ
            int[] r1 = X.C975630bO2.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L69;
                case 2: goto L67;
                case 3: goto L67;
                case 4: goto L67;
                case 5: goto L67;
                case 6: goto L67;
                case 7: goto L67;
                case 8: goto L64;
                case 9: goto L61;
                case 10: goto L67;
                case 11: goto L67;
                case 12: goto L67;
                case 13: goto L67;
                case 14: goto L67;
                case 15: goto L67;
                case 16: goto L67;
                case 17: goto L67;
                default: goto L5f;
            }
        L5f:
            r0 = 2
            return r0
        L61:
            r0 = 10
            return r0
        L64:
            r0 = 9
            return r0
        L67:
            r0 = 1
            return r0
        L69:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C975950bOY.LIZIZ(X.0bKl):int");
    }

    public static boolean LIZ(String str, List cardList) {
        String aid;
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        if (str == null || str.length() == 0) {
            return false;
        }
        Iterator it = cardList.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((NearbyC2CardData) it.next()).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, str)) {
                return true;
            }
        }
        return false;
    }
}
