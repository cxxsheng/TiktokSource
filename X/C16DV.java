package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.quick.common.TradeGoodsAnchorReviewStatus;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.SpuAnchorReviewStatus;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.ugc.aweme.ReadingBarStruct;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16DV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16DV {
    public static final C16DV LIZ = new C16DV();

    public static boolean LIZ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct != null && (str = readingBarStruct.extra) != null) {
            try {
                if (new JSONObject(str).optInt("bind_search", 0) != 1) {
                    return false;
                }
                return true;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.bot.w.vid145", "habisea", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        AwemeStatus status;
        AwemeStatus status2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeStatus status3 = aweme.getStatus();
        if (status3 != null && !status3.isProhibited() && aweme.isPreview() && (status = aweme.getStatus()) != null && status.isSelfSee() && (status2 = aweme.getStatus()) != null && status2.isReviewed()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        SpuAnchorReviewStatus anchorReviewStatus;
        String message;
        SpuAnchorReviewStatus anchorReviewStatus2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PoiBizStruct poiBizStruct = aweme.getPoiBizStruct();
        if (poiBizStruct != null && (anchorReviewStatus = poiBizStruct.getAnchorReviewStatus()) != null) {
            Integer status = anchorReviewStatus.getStatus();
            int status2 = TradeGoodsAnchorReviewStatus.REVIEWING.getSTATUS();
            if (status != null && status.intValue() == status2) {
                PoiBizStruct poiBizStruct2 = aweme.getPoiBizStruct();
                if (poiBizStruct2 != null && (anchorReviewStatus2 = poiBizStruct2.getAnchorReviewStatus()) != null) {
                    message = anchorReviewStatus2.getMessage();
                } else {
                    message = null;
                }
                if (!TextUtils.isEmpty(message)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!LIZIZ(aweme) || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            if (!aweme.isProhibitedAndShouldTell() || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                if (!aweme.isSelfSeeAndShouldTell() || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                    if (!aweme.isNotRecommendAndShouldTell() || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                        if (!aweme.isInReviewingAndShouldTell() || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                            if (!aweme.isScopeLimitedAndShouldTell() || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                                if (aweme.isNoRightAndShouldTell() && !C427410Gie.LIZ() && !C21629519e6.LJJJLL(aweme)) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:37|(13:209|38|(2:180|40)(1:43)|44|205|45|200|46|(1:48)|203|49|(3:178|51|(3:220|53|66)(1:54))|219)|65|67|(1:76)(1:(1:72)(3:73|(1:75)|99))|77|182|78|(2:196|80)(1:83)|184|84|190|85|92|(1:100)(2:96|(2:98|99))|(2:188|102)) */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0229, code lost:
    
        r14 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x022b, code lost:
    
        r14 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x022f, code lost:
    
        r14 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x040f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0278 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0218 A[Catch: all -> 0x0229, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0229, blocks: (B:78:0x0208, B:83:0x0218), top: B:182:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16DV.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):boolean");
    }

    public static boolean LJII(Context context, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual(eventType, "playlet") || aweme.seriesInfo == null) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Context context, Aweme aweme, boolean z) {
        HotListStruct hotListStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        C1994307ko.b.getClass();
        if (C562730LvQ.LIZ(context).isHotSpot()) {
            return false;
        }
        if (z) {
            if (!aweme.isHotListAweme() || ((hotListStruct = aweme.getHotListStruct()) != null && hotListStruct.disableDisplay == 1)) {
                return false;
            }
            return true;
        }
        return aweme.isHotListAweme();
    }

    public static boolean LIZLLL(Context context, Aweme aweme, boolean z, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (LIZ(aweme)) {
            return true;
        }
        if (!C349101Ha.LIZ(eventType)) {
            return false;
        }
        if (z) {
            C349101Ha.LIZ.getClass();
            if (CollectionsKt__CollectionsKt.mutableListOf(1).contains(Integer.valueOf(ABManager.getInstance().getIntValue(true, "article_anchor_bar_abtest", 31744, 1)))) {
                return false;
            }
        }
        if (aweme.toutiaoReadingBar != null) {
            return true;
        }
        return false;
    }
}
