package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cKI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011750cKI {
    public static final String LIZ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) != null) {
            return feedCardEventTrackInfo.transType;
        }
        return null;
    }

    public static final JSONObject LIZIZ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String strOptString;
        if (aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null || (str = feedCardTemplateInfo.serverData) == null) {
            return null;
        }
        try {
            strOptString = new JSONObject(str).optString("event_track");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.ali2.UtilsKt", "getEventTrack", "java/lang/Throwable", ProfileManager.VERSION);
            strOptString = null;
        }
        if (!C1012160cKx.LIZIZ(strOptString)) {
            return null;
        }
        return new JSONObject(strOptString);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0005  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            java.lang.String r5 = "feed"
            if (r6 == 0) goto L5
            goto L7
        L5:
            r1 = 0
            goto Ld
        L7:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L5
            java.lang.String r1 = r0.extra     // Catch: java.lang.Throwable -> L1f
        Ld:
            java.lang.Class<com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct> r0 = com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L1f
            com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct r0 = (com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct) r0     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.getLinkType()
            if (r0 == 0) goto L1e
            return r0
        L1e:
            return r5
        L1f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.dc.ali2.UtilsKt"
            java.lang.String r0 = "getLinkType"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1011750cKI.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static final String LIZLLL(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        String strOptString;
        boolean z;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            try {
                strOptString = new JSONObject(str).optString("sub_card_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.ali2.UtilsKt", "getSubCardType", "java/lang/Throwable", ProfileManager.VERSION);
                strOptString = null;
            }
            if (strOptString != null && strOptString.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                return strOptString;
            }
        }
        return null;
    }

    public static final boolean LJ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LJ(aweme)) {
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null) {
                str = feedEventCardInfo.businessId;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, BusinessIdModel.LIFE_SERVICE.getBusinessId())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
