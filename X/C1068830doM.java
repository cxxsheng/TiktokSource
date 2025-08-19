package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.ArticleInfoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0doM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068830doM {
    public static final C1068830doM LIZ = new C1068830doM();

    public final void LIZIZ(ArticleDetailParams articleDetailParams, String userId, Aweme aweme, String enterMethod) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJZ(aweme);
        enterPersonalDetailEvent.LJJJJIZL(enterMethod);
        enterPersonalDetailEvent.LJJLI = userId;
        if (articleDetailParams == null || (enterFrom = articleDetailParams.getEnterFrom()) == null) {
            enterFrom = "";
        }
        enterPersonalDetailEvent.LIZJ = enterFrom;
        enterPersonalDetailEvent.LLIIJI = enterFrom;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder, articleDetailParams, aweme, "a1128.b94652");
        enterPersonalDetailEvent.LJIIIZ(eventMapBuilderNewBuilder.builder());
        enterPersonalDetailEvent.post();
    }

    public static EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, ArticleDetailParams articleDetailParams, Aweme aweme, String btm) {
        JSONObject jSONObject;
        Integer numValueOf;
        Integer numValueOf2;
        String enterFrom;
        String aid;
        String authorUid;
        String requestId;
        Integer numValueOf3;
        Integer numValueOf4;
        String fromPage;
        ArticleInfoStruct articleInfoStruct;
        ArticleInfoStruct articleInfoStruct2;
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Long lValueOf = null;
        if (aweme != null && (articleInfoStruct2 = aweme.articleInfo) != null && (str = articleInfoStruct2.feData) != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(str);
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt("title_num"));
        } else {
            numValueOf = null;
        }
        if (jSONObject != null) {
            numValueOf2 = Integer.valueOf(jSONObject.optInt("article_num"));
        } else {
            numValueOf2 = null;
        }
        if (articleDetailParams != null) {
            enterFrom = articleDetailParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilder.appendParam("enter_from", enterFrom);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilder.appendParam("log_pb", c882420Ycn.LIZJ(requestId));
        if (aweme != null) {
            numValueOf3 = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf3 = null;
        }
        eventMapBuilder.appendParam("aweme_type", numValueOf3);
        if (aweme != null) {
            numValueOf4 = Integer.valueOf(aweme.mediaType);
        } else {
            numValueOf4 = null;
        }
        eventMapBuilder.appendParam("media_type", numValueOf4);
        if (articleDetailParams != null) {
            fromPage = articleDetailParams.getFromPage();
        } else {
            fromPage = null;
        }
        eventMapBuilder.appendParam("from_page", fromPage);
        eventMapBuilder.appendParam("page_name", "long_graphic");
        eventMapBuilder.appendParam("title_num", numValueOf);
        eventMapBuilder.appendParam("article_num", numValueOf2);
        if (aweme != null && (articleInfoStruct = aweme.articleInfo) != null) {
            lValueOf = Long.valueOf(articleInfoStruct.readTime);
        }
        eventMapBuilder.appendParam("article_read_time", lValueOf);
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Intrinsics.checkNotNull(pageFinderVia);
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams(btm, pageFinderVia).entrySet()) {
            eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        if (articleDetailParams != null) {
            String searchParams = articleDetailParams.getSearchParams();
            if (searchParams != null) {
                for (Map.Entry entry2 : ((HashMap) C01ZO.LIZIZ(FormatExtensionKtKt.toJSONObject(searchParams))).entrySet()) {
                    eventMapBuilder.appendParam((String) entry2.getKey(), entry2.getValue());
                }
            }
            Map<String, Object> trackParams = articleDetailParams.getTrackParams();
            if (trackParams != null) {
                for (Map.Entry<String, Object> entry3 : trackParams.entrySet()) {
                    eventMapBuilder.appendParam(entry3.getKey(), entry3.getValue());
                }
            }
        }
        return eventMapBuilder;
    }
}
