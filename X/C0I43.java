package X;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetAction;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetActionNew;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.following.ui.widget.FollowUpdateSmallAction;
import com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I43, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I43 {
    public static final Map<AppWidgetKey, TaskPageAppWidgetAction> LIZ;
    public static final Map<AppWidgetKey, BaseAppWidgetAction> LIZIZ;
    public static final Map<AppWidgetKey, Class<TaskPageAppWidgetProvider>> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.util.Map] */
    static {
        Object searchAppWidgetAction;
        Object searchAppWidgetAction2;
        Object searchAppWidgetAction3;
        AppWidgetKey appWidgetKey = AppWidgetKey.TASK_PAGE_APP_WIDGET;
        LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(appWidgetKey, TaskPageAppWidgetAction.LIZIZ));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET, C1116200f2l.f), TuplesKt.to(AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET, FollowUpdateSmallAction.f), TuplesKt.to(AppWidgetKey.CLOSE_FRIEND_WIDGET, C1119670f8M.f));
        }
        Map<AppWidgetKey, BaseAppWidgetAction> map = (Map) callScope.getCallResult().value;
        LIZIZ = map;
        LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(appWidgetKey, TaskPageAppWidgetProvider.class));
        AppWidgetKey appWidgetKey2 = AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET;
        ISearchWidgetService iSearchWidgetServiceLIZ = DySearchWidgetServiceImpl.LIZ();
        Object obj = null;
        if (iSearchWidgetServiceLIZ != null) {
            searchAppWidgetAction = iSearchWidgetServiceLIZ.getSearchAppWidgetAction(appWidgetKey2.getValue());
        } else {
            searchAppWidgetAction = null;
        }
        if (!(searchAppWidgetAction instanceof BaseAppWidgetAction)) {
            searchAppWidgetAction = null;
        }
        map.put(appWidgetKey2, searchAppWidgetAction);
        AppWidgetKey appWidgetKey3 = AppWidgetKey.SEARCH_WORDS_WITH_TOOLS_WIDGET;
        ISearchWidgetService iSearchWidgetServiceLIZ2 = DySearchWidgetServiceImpl.LIZ();
        if (iSearchWidgetServiceLIZ2 != null) {
            searchAppWidgetAction2 = iSearchWidgetServiceLIZ2.getSearchAppWidgetAction(appWidgetKey3.getValue());
        } else {
            searchAppWidgetAction2 = null;
        }
        if (!(searchAppWidgetAction2 instanceof BaseAppWidgetAction)) {
            searchAppWidgetAction2 = null;
        }
        map.put(appWidgetKey3, searchAppWidgetAction2);
        AppWidgetKey appWidgetKey4 = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
        ISearchWidgetService iSearchWidgetServiceLIZ3 = DySearchWidgetServiceImpl.LIZ();
        if (iSearchWidgetServiceLIZ3 != null) {
            searchAppWidgetAction3 = iSearchWidgetServiceLIZ3.getSearchAppWidgetAction(appWidgetKey4.getValue());
        } else {
            searchAppWidgetAction3 = null;
        }
        if (searchAppWidgetAction3 instanceof BaseAppWidgetAction) {
            obj = searchAppWidgetAction3;
        }
        map.put(appWidgetKey4, obj);
        map.put(appWidgetKey, TaskPageAppWidgetActionNew.f);
    }

    public static int[] LIZ(Context context, AppWidgetKey key) {
        ComponentName componentName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Class<TaskPageAppWidgetProvider> cls = LIZJ.get(key);
        if (cls != null) {
            componentName = new ComponentName(context, cls);
        } else {
            componentName = null;
        }
        try {
            int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(componentName);
            Intrinsics.checkNotNull(appWidgetIds);
            return appWidgetIds;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.app57", "gappwidids", "java/lang/Exception", ProfileManager.VERSION);
            return new int[0];
        }
    }

    public static PendingIntent LIZIZ(Context context, AppWidgetKey key, int i, String schema, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        C464450I3c.LIZ.getClass();
        Uri.Builder builderBuildUpon = Uri.parse(C464450I3c.LJFF(schema)).buildUpon();
        builderBuildUpon.appendQueryParameter("is_from_widget", "true");
        builderBuildUpon.appendQueryParameter("widget_type", key.getValue());
        builderBuildUpon.appendQueryParameter("widget_click_area", str);
        builderBuildUpon.appendQueryParameter("widget_id", String.valueOf(i));
        builderBuildUpon.appendQueryParameter("widget_source", AppWidgetKevaHelper.LIZ().getString(String.valueOf(i), "auto_add"));
        builderBuildUpon.appendQueryParameter("enter_from", key.getValue());
        builderBuildUpon.appendQueryParameter("gd_label", key.getValue());
        builderBuildUpon.appendQueryParameter("launch_mode", "desktop_widget");
        intent.putExtra("enter_from_widget", key.getValue());
        intent.setData(builderBuildUpon.build());
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }
}
