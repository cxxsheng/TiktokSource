package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193J, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193J extends C1069410dpI {
    public static final C193J LIZIZ = new C193J();

    public static boolean LIZIZ(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLIZJ = C193I.LIZJ(aweme);
        if (awemeSplashInfoLIZJ == null) {
            return false;
        }
        return awemeSplashInfoLIZJ.isEnd();
    }

    public static boolean LIZLLL(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLIZJ = C193I.LIZJ(aweme);
        if (awemeSplashInfoLIZJ == null) {
            return false;
        }
        AwemeSplashInfo.NewStyleInfo newStyleInfo = awemeSplashInfoLIZJ.getNewStyleInfo();
        if (newStyleInfo != null && newStyleInfo.isAnimationNew()) {
            return CommonAdDataBaseUtils.LJJJ(aweme);
        }
        return LJFF(aweme);
    }

    public static boolean LJFF(Aweme aweme) {
        AwemeSplashInfo awemeSplashInfoLIZJ = C193I.LIZJ(aweme);
        if (awemeSplashInfoLIZJ == null || TextUtils.isEmpty(awemeSplashInfoLIZJ.getAwesomeSplashId()) || awemeSplashInfoLIZJ.getSplashFeedType() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        if (!TextUtils.equals(str, "general_search") && !TextUtils.equals(str, "search_result") && !TextUtils.equals(str, "search_ecommerce") && !TextUtils.equals(str, "search_order_center")) {
            return false;
        }
        return true;
    }

    public static boolean LJ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null && awemeRawAd.getNativeCardType() == 7) {
            return true;
        }
        if (!C193I.LJII(awemeRawAd)) {
            return false;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(awemeRawAd);
        if (!ToolUtils.isInstalledApp(applicationContext, awemeRawAd.getPackageName()) && TextUtils.isEmpty(awemeRawAd.getQuickAppUrl()) && awemeRawAd.getDownloadMode() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Aweme aweme) {
        Long lValueOf;
        AwemeSplashInfo awemeSplashInfoLIZJ;
        if (aweme == null || !LJFF(aweme)) {
            return false;
        }
        if (LJFF(aweme) && (awemeSplashInfoLIZJ = C193I.LIZJ(aweme)) != null && (!awemeSplashInfoLIZJ.hasUpdateLiving)) {
            return true;
        }
        User author = aweme.getAuthor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room_id_lynx");
        if (author != null) {
            lValueOf = Long.valueOf(author.roomId);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (author == null || !author.isLive()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = 0
            if (r5 == 0) goto L71
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel r0 = r3.getPlayFunModel()
            r2 = 1
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel r0 = r3.getPlayFunModel()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.NewButtonInfo r0 = r0.getNewButtonInfo()
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel r0 = r3.getPlayFunModel()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.NewButtonInfo r0 = r0.getNewButtonInfo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Integer r0 = r0.getShowTextLink()
            if (r0 == 0) goto L6f
            int r0 = r0.intValue()
            if (r0 != r2) goto L6f
            r1 = 1
        L3f:
            com.ss.android.ugc.aweme.feed.model.IndicatorData r0 = r3.getIndicatorData()
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.IndicatorData r0 = r3.getIndicatorData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.NewButtonInfo r0 = r0.getConversionArea()
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.feed.model.IndicatorData r0 = r3.getIndicatorData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.model.NewButtonInfo r0 = r0.getConversionArea()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Integer r0 = r0.getShowTextLink()
            if (r0 == 0) goto L6d
            int r0 = r0.intValue()
            if (r0 != r2) goto L6d
            r4 = 1
        L6d:
            r1 = r1 | r4
            return r1
        L6f:
            r1 = 0
            goto L3f
        L71:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C193J.LJII(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
