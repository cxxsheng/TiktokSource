package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dUB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056320dUB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(List structs, Context context, CharSequence text, String str) {
        Intrinsics.checkNotNullParameter(structs, "structs");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Iterator it = structs.iterator();
        boolean z = false;
        while (it.hasNext()) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            if (textExtraStruct.getType() == 5) {
                ISearchService.LIZ.getClass();
                if (ISearchService.Companion.LIZIZ() == null) {
                    textExtraStruct.setClickable(false);
                }
                z = true;
            }
        }
        if (z) {
            C1IUN c1iun = C1IUN.LIZJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("group_id", str);
            c1iun.LLJJI(context, text, structs, linkedHashMap);
        }
    }

    public static Map LIZ(TextExtraStruct textExtraStruct, Comment comment, String str, String str2, String str3) throws JSONException {
        String cid;
        String sortTags;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("btm", "a1128.b9768.c58056.d31471");
        eventMapBuilderNewBuilder.appendParam("words_source", "comment_named_entity_outer");
        eventMapBuilderNewBuilder.appendParam("words_position", textExtraStruct.getSearchRank());
        eventMapBuilderNewBuilder.appendParam("words_content", textExtraStruct.getSearchText());
        String parentSortTags = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_group_id", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", textExtraStruct.getSearchQueryId());
        eventMapBuilderNewBuilder.appendParam("is_show_outer", 1);
        eventMapBuilderNewBuilder.appendParam("search_id", str3);
        eventMapBuilderNewBuilder.appendParam("impr_id", str3);
        eventMapBuilderNewBuilder.appendParam("search_result_id", str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", str3);
        jSONObject.put("search_result_id", str2);
        eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (Intrinsics.areEqual("comment_named_entity", "comment_named_entity_outer")) {
            if (comment != null) {
                sortTags = comment.getSortTags();
            } else {
                sortTags = null;
            }
            eventMapBuilderNewBuilder.appendParam("sort_tags", sortTags);
            if (comment != null) {
                parentSortTags = comment.getParentSortTags();
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("parent_sort_tags", parentSortTags);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Object, java.lang.String] */
    public static void LIZIZ(TextExtraStruct struct, String str, Comment comment, String str2, String str3, String str4, String str5, boolean z) throws JSONException {
        String cid;
        Intrinsics.checkNotNullParameter(struct, "struct");
        String strLLLI = SearchServiceDelegate.LIZIZ.LLLI();
        if (z) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", (Map<String, String>) LIZ(struct, comment, str2, str4, strLLLI), "com.ss.android.ugc.aweme.comment.manager.CommentSearchManager", "com.ss.android.ugc.aweme.comment.manager.CommentSearchManager", "onSpanClick", "(Lcom/ss/android/ugc/aweme/model/TextExtraStruct;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "0");
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            if (TextUtils.equals(str2, "homepage_fresh")) {
                str2 = C2401111IsM.LIZIZ.LJJIIJZLJL();
            }
            String string = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", struct.getSearchText()).appendQueryParameter("search_from", "comment_named_entity_outer_search").appendQueryParameter("enter_from", str2).appendQueryParameter("enter_from_second", "general_search_outer").build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_enter_from", str2), TuplesKt.to("search_enter_method", "comment_named_entity_outer_search"), TuplesKt.to("search_group_id", str4), TuplesKt.to("search_author_id", str5)));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(appMonitor.getCurrentActivity(), string);
            smartRouteBuildRoute.withParam("last_previous_page", str3);
            smartRouteBuildRoute.withParam("group_id", str4);
            smartRouteBuildRoute.withParam("comment_text", str);
            smartRouteBuildRoute.withParam("is_entity", ProfileManager.VERSION);
            smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
            smartRouteBuildRoute.withParam("is_anchor", ProfileManager.VERSION);
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            smartRouteBuildRoute.withParam("enter_comment_id", cid);
            smartRouteBuildRoute.withParam("comment_word_query_id", struct.getSearchQueryId());
            smartRouteBuildRoute.withParam("entrance_log", json);
            String str6 = struct.searchExtra;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            if (str6 != null) {
                try {
                    String strOptString = new JSONObject(str6).optString("qrec_for_search");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("qrec_for_search", strOptString);
                    ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "run(...)");
                    objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.man.com250", "bucliengex", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            smartRouteBuildRoute.withParam("client_engine_extra", (String) objectRef.element);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_general_search_entity", 1);
            smartRouteBuildRoute.withParam(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            smartRouteBuildRoute.withParam("aweme_id", str4);
            smartRouteBuildRoute.open();
        }
    }
}
