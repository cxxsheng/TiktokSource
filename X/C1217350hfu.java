package X;

import Y.ACallableS1S3100000_26;
import Y.ACallableS3S2200000_26;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchEntranceAnimSettings;
import com.ss.android.ugc.aweme.search.caption.CaptionInfo;
import com.ss.android.ugc.aweme.search.caption.LinkMatch;
import com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.skylight.SkylightTopService;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hfu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217350hfu implements ISearchCaptionHelper {
    public static final C1217350hfu LIZ = new C1217350hfu();
    public static final long LIZIZ;
    public static final long LIZJ;
    public static final long LIZLLL;

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
    public final long getAutoDismissTime() {
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
    public final void onCaptionClickClose() {
        C0YWQ.LIZ().storeLong("caption_show_next_time", (System.currentTimeMillis() / 1000) + LIZLLL);
    }

    public static boolean LIZIZ() {
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ() && ABManager.getInstance().getBooleanValue(true, "close_search_caption_time_limit", 31744, false)) {
            return true;
        }
        if (System.currentTimeMillis() / 1000 < C0YWQ.LIZ().getLong("caption_show_next_time", 0L)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
    public final void saveStateAfterAnimaForAwemeCaption() {
        if (LIZIZ()) {
            boolean z = C0YWQ.LIZ().getBoolean("search_filter_tip_click", false);
            C0YWQ.LIZ().clear();
            C0YWQ.LIZ().storeBoolean("search_filter_tip_click", z);
        }
        C0YWQ.LIZ().storeLong("caption_show_next_time", (System.currentTimeMillis() / 1000) + LIZJ);
    }

    static {
        LIZIZ = 8000L;
        LIZJ = 86400L;
        LIZLLL = 259200L;
        try {
            C1217360hfv c1217360hfv = SearchEntranceAnimSettings.LIZ;
            C1217360hfv c1217360hfv2 = (C1217360hfv) SearchEntranceAnimSettings.LIZIZ.getValue();
            if (c1217360hfv2 != null) {
                LIZIZ = c1217360hfv2.LIZJ() * 1000;
                LIZJ = c1217360hfv2.LIZIZ();
                LIZLLL = c1217360hfv2.LIZ();
                C1181130gjU.LIZJ("SearchCaption", "caption config: " + c1217360hfv2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea206", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ = 8000L;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
    public final boolean isAllowShowNewCaption(Aweme aweme) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String keyword;
        LinkMatch linkMatch;
        CaptionInfo captionInfo;
        LinkMatch linkMatch2;
        CaptionInfo captionInfo2;
        LinkMatch linkMatch3;
        LinkMatch linkMatch4;
        LinkMatch linkMatch5;
        String keyword2;
        String link;
        CaptionInfo captionInfo3;
        CaptionInfo captionInfo4;
        String link2 = null;
        if (aweme != null && !aweme.isAd() && aweme.getLinkMatch() != null && (((linkMatch4 = aweme.getLinkMatch()) == null || !linkMatch4.consumed) && (linkMatch5 = aweme.getLinkMatch()) != null && linkMatch5.getCaptionInfo() != null)) {
            LinkMatch linkMatch6 = aweme.getLinkMatch();
            if (linkMatch6 != null && (captionInfo4 = linkMatch6.getCaptionInfo()) != null) {
                keyword2 = captionInfo4.getKeyword();
            } else {
                keyword2 = null;
            }
            if (!TextUtils.isEmpty(keyword2)) {
                LinkMatch linkMatch7 = aweme.getLinkMatch();
                if (linkMatch7 != null && (captionInfo3 = linkMatch7.getCaptionInfo()) != null) {
                    link = captionInfo3.getLink();
                } else {
                    link = null;
                }
                if (!TextUtils.isEmpty(link)) {
                    if (C853790XUo.LIZ()) {
                        ALog.d("SearchCaption", "show caption fail, sidebar caption or search caption showing");
                        return false;
                    }
                    if (SkylightTopService.INSTANCE.isSkylightShowing("homepage_hot")) {
                        ALog.d("SearchCaption", "show caption fail, recommend skylight showing");
                        return false;
                    }
                    if (!LIZIZ() || ComplianceServiceProvider.businessService().isGuestMode() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                        return false;
                    }
                    return true;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showCaptionByHomePageAbility: interrupted by: ad: ");
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isAd());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", consumed: ");
        if (aweme != null && (linkMatch3 = aweme.getLinkMatch()) != null) {
            boolValueOf2 = Boolean.valueOf(linkMatch3.consumed);
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        sb.append(", keyword: ");
        if (aweme != null && (linkMatch2 = aweme.getLinkMatch()) != null && (captionInfo2 = linkMatch2.getCaptionInfo()) != null) {
            keyword = captionInfo2.getKeyword();
        } else {
            keyword = null;
        }
        sb.append(keyword);
        sb.append(", link: ");
        if (aweme != null && (linkMatch = aweme.getLinkMatch()) != null && (captionInfo = linkMatch.getCaptionInfo()) != null) {
            link2 = captionInfo.getLink();
        }
        sb.append(link2);
        StringBuilderCache.release(sb);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
    public final void mobBubbleShow(Aweme aweme, String str) {
        CaptionInfo captionInfo;
        LinkMatch linkMatch;
        String keyword = null;
        if (aweme != null && (linkMatch = aweme.getLinkMatch()) != null) {
            captionInfo = linkMatch.getCaptionInfo();
            if (captionInfo != null) {
                keyword = captionInfo.getKeyword();
            }
        } else {
            captionInfo = null;
        }
        if (!TextUtils.isEmpty(keyword) && aweme != null) {
            Task.callInBackground(new ACallableS3S2200000_26(str, aweme, captionInfo, keyword, 1));
        }
    }

    public static void LIZ(Aweme aweme, BaseSearchMobEvent baseSearchMobEvent) {
        LinkMatch linkMatch;
        CaptionInfo captionInfo;
        String extra;
        if (aweme != null && (linkMatch = aweme.getLinkMatch()) != null && (captionInfo = linkMatch.getCaptionInfo()) != null && (extra = captionInfo.getExtra()) != null) {
            try {
                for (Map.Entry<String, Object> entry : JsonExtKt.toMap(new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(extra), "logpb"))).entrySet()) {
                    baseSearchMobEvent.LJJI(entry.getKey(), entry.getValue().toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea206", "extexitm", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchCaptionHelper
    public final void mobBubbleHide(Aweme aweme, String str, String disappearReason) {
        String keyword;
        LinkMatch linkMatch;
        CaptionInfo captionInfo;
        Intrinsics.checkNotNullParameter(disappearReason, "disappearReason");
        if (aweme != null && (linkMatch = aweme.getLinkMatch()) != null && (captionInfo = linkMatch.getCaptionInfo()) != null) {
            keyword = captionInfo.getKeyword();
        } else {
            keyword = null;
        }
        if (!TextUtils.isEmpty(keyword) && aweme != null) {
            Task.callInBackground(new ACallableS1S3100000_26(aweme, str, keyword, disappearReason, 0));
        }
    }
}
