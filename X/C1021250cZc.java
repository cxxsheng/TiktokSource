package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;

/* renamed from: X.0cZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021250cZc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && feedCardTemplateInfo.shouldPrecreateLynx) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, int r8) {
        /*
            r0 = r8 & 2
            r5 = 0
            if (r0 == 0) goto L6
            r7 = r5
        L6:
            r2 = 4
            r0 = r8 & 4
            if (r0 == 0) goto L71
            java.lang.String r4 = "homepage_hot"
        Ld:
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r3 = ", "
            if (r7 == 0) goto L58
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r1.append(r3)
            r1.append(r6)
            java.lang.String r0 = ", Info[aid:"
            r1.append(r0)
            java.lang.String r0 = r7.getAid()
            r1.append(r0)
            java.lang.String r0 = ", businessId:"
            r1.append(r0)
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r7.feedEventCardInfo
            if (r0 == 0) goto L6f
            java.lang.String r0 = r0.businessId
        L3a:
            r1.append(r0)
            java.lang.String r0 = ", logId:"
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r7.logPb
            if (r0 == 0) goto L4a
            java.lang.String r5 = r0.getImprId()
        L4a:
            r1.append(r5)
            r0 = 93
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r1 != 0) goto L69
        L58:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r3)
            r0.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L69:
            java.lang.String r0 = "AlienCardLog"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0, r1)
            return
        L6f:
            r0 = r5
            goto L3a
        L71:
            r4 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1021250cZc.LIZIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }
}
