package X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0I3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464450I3c {
    public static final C464450I3c LIZ = new C464450I3c();

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppContextManager.INSTANCE.getAppId());
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringUtils.isEmpty(schema)) {
            return schema;
        }
        try {
            String scheme = Uri.parse(schema).getScheme();
            if (scheme == null) {
                scheme = "";
            }
            String strLIZIZ = LIZIZ();
            if (Intrinsics.areEqual(strLIZIZ, scheme) || !StringExtKt.isNotNullOrEmpty(scheme)) {
                return schema;
            }
            return StringsKt__StringsJVMKt.replaceFirst$default(schema, scheme, strLIZIZ, false, 4, (Object) null);
        } catch (Exception unused) {
            return schema;
        }
    }

    public static String LJ(AppWidgetKey appWidgetKey, String schema, String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String queryParameter = Uri.parse(schema).getQueryParameter("gd_label");
        String value = null;
        if (queryParameter != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("desktop_");
            if (appWidgetKey != null) {
                value = appWidgetKey.getValue();
            }
            sb.append(value);
            sb.append('_');
            sb.append(queryParameter);
            return StringBuilderCache.release(sb);
        }
        if (str != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("desktop_");
            if (appWidgetKey != null) {
                value = appWidgetKey.getValue();
            }
            sb2.append(value);
            sb2.append('_');
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("desktop_");
        if (appWidgetKey != null) {
            value = appWidgetKey.getValue();
        }
        sb3.append(value);
        return StringBuilderCache.release(sb3);
    }

    public static void LIZ(int i, Intent intent, AppWidgetKey key, String launchMode, String str, String str2) {
        Uri uriBuild;
        Uri.Builder builderBuildUpon;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        if (intent.getData() != null) {
            Uri data = intent.getData();
            if (data != null && (builderBuildUpon = data.buildUpon()) != null) {
                builderBuildUpon.appendQueryParameter("is_from_widget", "true");
                builderBuildUpon.appendQueryParameter("widget_type", key.getValue());
                builderBuildUpon.appendQueryParameter("widget_click_area", str2);
                builderBuildUpon.appendQueryParameter("widget_id", String.valueOf(i));
                builderBuildUpon.appendQueryParameter("widget_source", AppWidgetKevaHelper.LIZ().getString(String.valueOf(i), "auto_add"));
                builderBuildUpon.appendQueryParameter("enter_from", key.getValue());
                C464450I3c c464450I3c = LIZ;
                String strValueOf = String.valueOf(intent.getData());
                c464450I3c.getClass();
                builderBuildUpon.appendQueryParameter("gd_label", LJ(key, strValueOf, str));
                builderBuildUpon.appendQueryParameter("launch_mode", launchMode);
                uriBuild = builderBuildUpon.build();
            } else {
                uriBuild = null;
            }
            intent.setData(uriBuild);
            intent.putExtra("enter_from_widget", key.getValue());
            return;
        }
        intent.putExtra("is_from_widget", "true");
        intent.putExtra("widget_type", key.getValue());
        intent.putExtra("widget_click_area", str2);
        intent.putExtra("widget_id", String.valueOf(i));
        intent.putExtra("widget_source", AppWidgetKevaHelper.LIZ().getString(String.valueOf(i), "auto_add"));
        intent.putExtra("enter_from", key.getValue());
        C464450I3c c464450I3c2 = LIZ;
        String strValueOf2 = String.valueOf(intent.getData());
        c464450I3c2.getClass();
        intent.putExtra("gd_label", LJ(key, strValueOf2, str));
        intent.putExtra("launch_mode", launchMode);
        intent.putExtra("enter_from_widget", key.getValue());
    }

    public static PendingIntent LIZJ(int i, Context context, AppWidgetKey key, String launchMode, String schema, String str, String str2, String str3) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            string = WidgetProcessSPHelper.LIZJ().LJ(String.valueOf(i), "");
        } else {
            string = AppWidgetKevaHelper.LIZ().getString(String.valueOf(i), "auto_add");
        }
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
        LIZ.getClass();
        Uri.Builder builderBuildUpon = Uri.parse(LJFF(schema)).buildUpon();
        builderBuildUpon.appendQueryParameter("is_from_widget", "true");
        builderBuildUpon.appendQueryParameter("widget_type", key.getValue());
        builderBuildUpon.appendQueryParameter("widget_click_area", str2);
        builderBuildUpon.appendQueryParameter("widget_id", String.valueOf(i));
        builderBuildUpon.appendQueryParameter("widget_source", string);
        builderBuildUpon.appendQueryParameter("enter_from", key.getValue());
        builderBuildUpon.appendQueryParameter("gd_label", LJ(key, schema, str));
        builderBuildUpon.appendQueryParameter("launch_mode", launchMode);
        if (str3 != null) {
            builderBuildUpon.appendQueryParameter("size", str3);
        }
        intent.putExtra("enter_from_widget", key.getValue());
        intent.setData(builderBuildUpon.build());
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }
}
