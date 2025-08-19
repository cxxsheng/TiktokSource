package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.ugc.aweme.FeedCardLynxConfig;
import com.ss.ugc.aweme.FeedCardSubscribeConfig;
import com.ss.ugc.aweme.FeedCardSwiperBackground;
import com.ss.ugc.aweme.FeedCardSwiperBackgroundItem;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675600tb1 {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "homepage_familiar", "homepage_follow", "minigame_feed_game"});

    public static boolean LIZLLL(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && feedEventCardInfo.isFeedCardTemplate) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Aweme aweme) {
        if (aweme != null && aweme.getAwemeType() == 145) {
            return true;
        }
        return false;
    }

    public static String LIZ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (LJI(aweme)) {
            return "native";
        }
        if (!LJFF(aweme)) {
            return null;
        }
        return "lynx";
    }

    public static boolean LJFF(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        if (!LIZLLL(aweme) || aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || !feedCardTemplateInfo.isLynxTemplate) {
            return false;
        }
        return true;
    }

    public static boolean LJI(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        if (!LIZLLL(aweme) || aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || feedCardTemplateInfo.isLynxTemplate) {
            return false;
        }
        return true;
    }

    public static boolean LJII(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardSubscribeConfig feedCardSubscribeConfig;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardSubscribeConfig = feedCardTemplateInfo.subscribeCardConfig) != null) {
            return feedCardSubscribeConfig.isSubscribeCard;
        }
        return false;
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 116) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 129 && !Intrinsics.areEqual(aweme.getAid(), "7049666399643372840")) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 140) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, "activity_card") != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            boolean r0 = LIZJ(r3)
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            if (r3 == 0) goto L2c
            int r1 = r3.getAwemeType()
            r0 = 116(0x74, float:1.63E-43)
            if (r1 != r0) goto L2c
            r0 = 1
        L13:
            java.lang.String r1 = "activity_card"
            if (r0 != 0) goto L2b
            boolean r0 = LIZLLL(r3)
            if (r0 == 0) goto L2e
            if (r3 == 0) goto L25
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r3.feedEventCardInfo
            if (r0 == 0) goto L25
            java.lang.String r2 = r0.businessId
        L25:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 == 0) goto L2e
        L2b:
            return r1
        L2c:
            r0 = 0
            goto L13
        L2e:
            boolean r0 = LJII(r3)
            if (r0 == 0) goto L37
            java.lang.String r1 = "subscribe_card"
            return r1
        L37:
            java.lang.String r1 = "discover_card"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675600tb1.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static boolean LJIIIZ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedCardSwiperBackground feedCardSwiperBackground;
        List<FeedCardSwiperBackgroundItem> list;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) == null || (feedCardSwiperBackground = feedCardLynxConfig.swiperBackground) == null || (list = feedCardSwiperBackground.bgVideo) == null || !(!list.isEmpty())) {
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 104 && aweme.getAwemeType() != 106 && aweme.getAwemeType() != 114 && aweme.getAwemeType() != 116) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (!LJIIL(aweme) && !LJIILIIL(aweme) && !LJIIIIZZ(aweme) && !LJIIJ(aweme) && !RelationService.INSTANCE.isRecUserBigCard(aweme) && aweme.getAwemeType() != 4008 && aweme.getAwemeType() != 123 && aweme.getAwemeType() != 130 && aweme.getAwemeType() != 10779 && !LIZLLL(aweme) && !LJIIJJI(aweme) && !C19343610fH.LIZIZ.LJIIJ(aweme) && !C1675580taz.LIZ(aweme)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
    
        if (com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r5) == false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getAwemeType()
            r0 = 108(0x6c, float:1.51E-43)
            r6 = 1
            if (r1 == r0) goto L6b
            int r1 = r7.getAwemeType()
            r0 = 147(0x93, float:2.06E-43)
            if (r1 == r0) goto L6b
            int r0 = r7.getAwemeType()
            r5 = 0
            if (r0 != 0) goto L50
            com.ss.ugc.aweme.FeedEventCardInfo r1 = r7.feedEventCardInfo     // Catch: java.lang.Exception -> L44
            if (r1 == 0) goto L50
            java.lang.String r0 = r1.schema     // Catch: java.lang.Exception -> L44
            if (r0 == 0) goto L50
            if (r1 == 0) goto L28
            goto L2a
        L28:
            r0 = r5
            goto L2c
        L2a:
            java.lang.String r0 = r1.schema     // Catch: java.lang.Exception -> L44
        L2c:
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L44
            if (r1 == 0) goto L3f
            java.lang.String r0 = "channel"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L44
        L38:
            java.lang.String r0 = "fe_lynx_survey"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L44
            goto L41
        L3f:
            r1 = r5
            goto L38
        L41:
            if (r0 != 0) goto L6b
            goto L50
        L44:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ali.uti.fee169"
            java.lang.String r0 = "isque1bsc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L50:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r7.feedEventCardInfo
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData r0 = r0.clientData
            if (r0 == 0) goto L6c
            int r1 = r0.getSurveyStyle()
            r0 = 3
            if (r1 != r0) goto L6c
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r7.feedEventCardInfo
            if (r0 == 0) goto L65
            java.lang.String r5 = r0.schema
        L65:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r5)
            if (r0 == 0) goto L6c
        L6b:
            return r6
        L6c:
            boolean r0 = X.C1666140tLl.LIZIZ(r7)
            if (r0 == 0) goto L7b
            com.ss.ugc.aweme.QuestionnaireStruct r0 = r7.questionnaire
            boolean r0 = X.C1666140tLl.LIZLLL(r0)
            if (r0 == 0) goto L7b
            return r6
        L7b:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675600tb1.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r3 = ", "
            if (r4 == 0) goto L4c
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r6)
            r2.append(r3)
            r2.append(r5)
            java.lang.String r0 = ", Info[aid:"
            r2.append(r0)
            java.lang.String r0 = r4.getAid()
            r2.append(r0)
            java.lang.String r0 = ", businessId:"
            r2.append(r0)
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r4.feedEventCardInfo
            r1 = 0
            if (r0 == 0) goto L65
            java.lang.String r0 = r0.businessId
        L2e:
            r2.append(r0)
            java.lang.String r0 = ", logId:"
            r2.append(r0)
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r4.logPb
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.getImprId()
        L3e:
            r2.append(r1)
            r0 = 93
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r2 != 0) goto L5d
        L4c:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r3)
            r0.append(r5)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L5d:
            com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger r1 = com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger.LIZ
            java.lang.String r0 = "AlienCardLog"
            r1.i(r0, r2)
            return
        L65:
            r0 = r1
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675600tb1.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }
}
