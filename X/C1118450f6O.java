package X;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.IMPicInlineSdkPayload;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetAuthoritySettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0f6O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118450f6O {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ() {
        return (String) SearchWidgetAuthoritySettings.LIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "click_schema_lhft_47628497a";
        }
        return (String) callScope.getCallResult().value;
    }

    public static PendingIntent LJ(Context context, int i, Uri uri, RemoteViews remoteViews, Intent intent, String str) {
        AppWidgetProviderInfo appWidgetInfo;
        ComponentName componentName;
        String className;
        AppWidgetKey appWidgetKeyLIZ;
        String value;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager != null && (appWidgetInfo = appWidgetManager.getAppWidgetInfo(i)) != null && (componentName = appWidgetInfo.provider) != null && (className = componentName.getClassName()) != null && (appWidgetKeyLIZ = C1117860f5R.LIZ(className)) != null && (value = appWidgetKeyLIZ.getValue()) != null && value.length() != 0) {
            if (appWidgetKeyLIZ == null) {
                return null;
            }
            C464450I3c c464450I3c = C464450I3c.LIZ;
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strLIZLLL = LIZLLL();
            c464450I3c.getClass();
            return C464450I3c.LIZJ(i, context, appWidgetKeyLIZ, "desktop_widget", string, strLIZLLL, str, null);
        }
        C1181130gjU.LIZIZ("SearchWidgetIntent", "buildIntent: appkey is null", null);
        EnsureManager.ensureNotReachHere("buildIntent appkey is null");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, remoteViews.hashCode(), intent, 201326592);
    }

    public static PendingIntent LIZIZ(Context context, RemoteViews views, String penetrateParams, Map extras, String schema, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(penetrateParams, "penetrateParams");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_billboard_tab", "HOT");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("middleInfoExtra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        linkedHashMap.put("hide_keyboard", ProfileManager.VERSION);
        C1118520f6V.LIZ(linkedHashMap, "", (String) extras.get("words_content"), "widget_search_box", penetrateParams, i, "click_watch_hottop", "3", String.valueOf(views.getLayoutId()), extras, null, null, null, null, 7680);
        Uri uriLIZ = C02GN.LIZ(schema, LIZJ(), linkedHashMap);
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setAction("com.ss.android.ugc.aweme.search.widget.APPWIDGET_CLICK");
        intent.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        intent.setData(uriLIZ);
        Bundle bundle = new Bundle();
        intent.putExtra("viewId", R.id.f3);
        intent.putExtra("widget_click_type", "click_watch_hottop");
        intent.putExtra("words_position", "3");
        for (Map.Entry entry : extras.entrySet()) {
            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtras(bundle);
        return LJ(context, i, uriLIZ, views, intent, "click_watch_hottop");
    }

    public static PendingIntent LIZ(Context context, RemoteViews views, String str, String penetrateParams, Map extras, String schema, int i, String clickType, String str2, String str3, String wordsPosition) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(penetrateParams, "penetrateParams");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(wordsPosition, "wordsPosition");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1118520f6V.LIZ(linkedHashMap, str, str, "widget_search_box", penetrateParams, i, clickType, wordsPosition, String.valueOf(views.getLayoutId()), extras, str2, str3, null, null, IMPicInlineSdkPayload.DEFAULT);
        Uri uriLIZ = C02GN.LIZ(schema, LIZJ(), linkedHashMap);
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setAction("com.ss.android.ugc.aweme.search.widget.APPWIDGET_CLICK");
        intent.setData(uriLIZ);
        Bundle bundle = new Bundle();
        intent.putExtra("key_word", str);
        intent.putExtra("layout_id", views.getLayoutId());
        intent.putExtra("widget_click_type", clickType);
        intent.putExtra("group_id", str2);
        intent.putExtra("impr_id", (String) extras.get("impr_id"));
        intent.putExtra("words_content", str);
        intent.putExtra("words_position", wordsPosition);
        intent.putExtra("words_source", "widget_search_box");
        intent.putExtra("request_id", str3);
        for (Map.Entry entry : extras.entrySet()) {
            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtras(bundle);
        return LJ(context, i, uriLIZ, views, intent, clickType);
    }
}
