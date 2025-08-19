package X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118460f6P {
    public static final /* synthetic */ int LIZ = 0;

    public static PendingIntent LIZIZ(Context context, RemoteViews views, String str, Map extras, String schema, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(schema, "schema");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1118520f6V.LIZ(linkedHashMap, "", "", "widget_search_box", str, i, "click_message", "5", String.valueOf(views.getLayoutId()), extras, null, null, null, null, 7680);
        Uri uriLIZ = C02GN.LIZ(schema, "notification", linkedHashMap);
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setAction("com.ss.android.ugc.aweme.search.widget.APPWIDGET_CLICK");
        intent.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        intent.setData(uriLIZ);
        Bundle bundle = new Bundle();
        intent.putExtra("viewId", R.id.gh);
        intent.putExtra("widget_click_type", "click_message");
        intent.putExtra("words_position", "5");
        for (Map.Entry entry : extras.entrySet()) {
            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtras(bundle);
        PendingIntent pendingIntentLJ = C1118450f6O.LJ(context, i, uriLIZ, views, intent, "click_message");
        views.setOnClickPendingIntent(R.id.gh, pendingIntentLJ);
        views.setOnClickPendingIntent(R.id.gi, pendingIntentLJ);
        return pendingIntentLJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(Context context, RemoteViews views, String penetrateParams, Map extras, String schema, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(views, "views");
        Intrinsics.checkNotNullParameter(penetrateParams, "penetrateParams");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(schema, "schema");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_scan_from", "visual_widget_entrance");
        linkedHashMap.put("shoot_way", "reality");
        linkedHashMap.put("enable_publish", "false");
        linkedHashMap.put("enter_scan", ProfileManager.VERSION);
        C1118520f6V.LIZ(linkedHashMap, "", "", "search_widget", penetrateParams, i, "click_scan", "4", String.valueOf(views.getLayoutId()), extras, null, null, null, null, 7680);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "studio/create";
        }
        Uri uriLIZ = C02GN.LIZ(schema, (String) callScope.getCallResult().value, linkedHashMap);
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setAction("com.ss.android.ugc.aweme.search.widget.APPWIDGET_CLICK");
        intent.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        intent.setData(uriLIZ);
        Bundle bundle = new Bundle();
        intent.putExtra("viewId", R.id.gu);
        intent.putExtra("widget_click_type", "click_scan");
        intent.putExtra("words_position", "4");
        for (Map.Entry entry : extras.entrySet()) {
            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtras(bundle);
        PendingIntent pendingIntentLJ = C1118450f6O.LJ(context, i, uriLIZ, views, intent, "click_scan");
        views.setOnClickPendingIntent(R.id.gu, pendingIntentLJ);
        views.setOnClickPendingIntent(R.id.gv, pendingIntentLJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0125 A[LOOP:0: B:11:0x011f->B:13:0x0125, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0141 A[PHI: r6
      0x0141: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v15 java.lang.String) binds: [B:15:0x013d, B:8:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0212 A[LOOP:1: B:33:0x020c->B:35:0x0212, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r46, android.widget.RemoteViews r47, java.lang.String r48, java.lang.String r49, java.util.Map r50, java.util.List r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, int r55) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1118460f6P.LIZ(android.content.Context, android.widget.RemoteViews, java.lang.String, java.lang.String, java.util.Map, java.util.List, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
