package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.api.appwidget.mob.SearchWidgetMobEvent;
import com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsShowMobEvent;
import java.text.SimpleDateFormat;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0f6R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118480f6R {
    public static long LIZ = -1;
    public static final /* synthetic */ int LIZIZ = 0;

    @JvmStatic
    public static final void LIZLLL(AppWidgetKey appWidgetKey, Bundle bundle) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string2 = bundle.getString("widget_click_type");
        SearchWidgetMobEvent searchWidgetMobEvent = new SearchWidgetMobEvent();
        searchWidgetMobEvent.appendCustomParams("event_type", "search_widget_click");
        searchWidgetMobEvent.appendCustomParams("widget_type", bundle.getString("widget_type"));
        searchWidgetMobEvent.appendCustomParams("widget_id", bundle.getString("widget_id"));
        searchWidgetMobEvent.appendCustomParams("add_widget_type", bundle.getString("add_widget_type"));
        searchWidgetMobEvent.appendCustomParams("widget_tool_type", bundle.getString("widget_tool_type"));
        searchWidgetMobEvent.appendCustomParams("widget_click_type", string2);
        searchWidgetMobEvent.appendCustomParams("words_content", bundle.getString("words_content"));
        searchWidgetMobEvent.groupId(bundle.getString("group_id"));
        searchWidgetMobEvent.appendCustomParams("add_widget_from_token_type", bundle.getString("add_widget_from_token_type"));
        searchWidgetMobEvent.appendCustomParams("widget_words_reason", bundle.getString("widget_words_reason"));
        SimpleDateFormat simpleDateFormat = C1118510f6U.LIZ;
        if (string2 != null && string2.length() != 0) {
            if (Intrinsics.areEqual(string2, "click_default_word") && (string = bundle.getString("widget_hot_pos")) != null && string.length() != 0) {
                str = "hot";
            } else if ((Intrinsics.areEqual(string2, "click_recom_word1") && Intrinsics.areEqual(bundle.getString("widget_red_point_pos"), ProfileManager.VERSION)) || (Intrinsics.areEqual(string2, "click_recom_word2") && Intrinsics.areEqual(bundle.getString("widget_red_point_pos"), "2"))) {
                str = "red_point";
            }
            searchWidgetMobEvent.appendCustomParams("icon_type", str);
        }
        searchWidgetMobEvent.post();
        if (appWidgetKey != null) {
            C0I3S.LJIILIIL(appWidgetKey, bundle.getString("widget_click_type"), new Bundle());
        }
    }

    public static void LIZ(Integer num, String actionType, String widgetType, String widgetToolType, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(widgetToolType, "widgetToolType");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("task_type", "suggest_words");
            jSONObject.put("action_type", actionType);
            jSONObject.put("widget_words_reason", str);
            jSONObject.put("widget_type", widgetType);
            jSONObject.put("widget_tool_type", widgetToolType);
            jSONObject.put("words_num", num);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_widget_success_rate", jSONObject, "com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetMobManager", "com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetMobManager", "mobSearchWidgetSuccessRate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.api.app3.SearchWidgetMobManager", "mobSearchWidgetSuccessRate", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "mobSearchWidgetSuccessRate error");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) {
        /*
            if (r8 == 0) goto L8f
            int r0 = r8.length()
            if (r0 == 0) goto L8f
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = X.C1118480f6R.LIZ
            long r3 = r5 - r0
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L17
            return
        L17:
            X.C1118480f6R.LIZ = r5
            java.text.SimpleDateFormat r0 = X.C1118510f6U.LIZ
            if (r10 == 0) goto L8d
            int r0 = r10.length()
            if (r0 == 0) goto L8d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r13)
            if (r0 == 0) goto L84
            java.lang.String r3 = "hot"
        L2b:
            com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsClickMobEvent r2 = new com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsClickMobEvent
            r2.<init>()
            r2.groupId(r7)
            com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent r2 = (com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent) r2
            r2.imprId(r9)
            java.lang.String r0 = "words_content"
            r2.appendCustomParams(r0, r8)
            java.lang.String r4 = "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            java.lang.String r1 = java.lang.String.valueOf(r10)
            java.lang.String r0 = "words_position"
            r2.appendCustomParams(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            java.lang.String r1 = "widget_search_box"
            java.lang.String r0 = "words_source"
            r2.appendCustomParams(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            java.lang.String r0 = "request_id"
            r2.appendCustomParams(r0, r11)
            java.lang.String r0 = "show_request_id"
            r2.appendCustomParams(r0, r11)
            if (r3 != 0) goto L7b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
        L67:
            java.lang.String r0 = "widget_words_reason"
            r2.appendCustomParams(r0, r15)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            java.lang.String r0 = "widget_id"
            r2.appendCustomParams(r0, r12)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            r2.post()
            return
        L7b:
            java.lang.String r0 = "icon_type"
            r2.appendCustomParams(r0, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r4)
            goto L67
        L84:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r14)
            if (r0 == 0) goto L8d
            java.lang.String r3 = "red_point"
            goto L2b
        L8d:
            r3 = 0
            goto L2b
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1118480f6R.LIZIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JvmStatic
    public static final void LIZJ(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mob show :");
        sb.append(str2);
        sb.append(", wordsPosition: ");
        sb.append(str4);
        sb.append(", widgetId: ");
        sb.append(i);
        sb.append(", widgetHotPos: ");
        sb.append(str6);
        sb.append(", widgetRedPointPos: ");
        sb.append(str7);
        sb.append(", widgetWordsReason:");
        sb.append(str8);
        C1181130gjU.LIZJ("search_widget", StringBuilderCache.release(sb));
        if (str2 != null && str2.length() != 0) {
            String strLIZ = C1118510f6U.LIZ(str4, str6, str7);
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.groupId(str);
            TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
            trendingWordsShowMobEvent2.imprId(str3);
            trendingWordsShowMobEvent2.appendCustomParams("words_content", str2);
            Intrinsics.checkNotNull(trendingWordsShowMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent");
            trendingWordsShowMobEvent2.appendCustomParams("words_position", str4);
            Intrinsics.checkNotNull(trendingWordsShowMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent");
            trendingWordsShowMobEvent2.appendCustomParams("words_source", "widget_search_box");
            Intrinsics.checkNotNull(trendingWordsShowMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent");
            trendingWordsShowMobEvent2.appendCustomParams("request_id", str5);
            if (strLIZ == null) {
                Intrinsics.checkNotNull(trendingWordsShowMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent");
            } else {
                trendingWordsShowMobEvent2.appendCustomParams("icon_type", strLIZ);
                Intrinsics.checkNotNull(trendingWordsShowMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent");
            }
            trendingWordsShowMobEvent2.appendCustomParams("widget_words_reason", str8);
            Intrinsics.checkNotNull(trendingWordsShowMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent");
            trendingWordsShowMobEvent2.appendCustomParams("widget_id", String.valueOf(i));
            Intrinsics.checkNotNull(trendingWordsShowMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.appwidget.mob.TrendingWordsMobEvent");
            trendingWordsShowMobEvent2.post();
        }
    }
}
