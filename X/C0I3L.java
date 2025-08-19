package X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.widget.template.AppWidgetKevaHelper;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.AppWidgetUtils;
import com.bytedance.widget.template.WidgetProcessSPHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3L, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0I3L extends C0I3K {
    @Override // com.bytedance.widget.template.BaseAppWidgetAction
    public long LIZJ() {
        return 1800000L;
    }

    public final PendingIntent LJII(int i, Context context, AppWidgetKey key, String schema, String clickTarget, String launchMode) {
        String strLIZIZ;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        String str2 = "desktop_widget11";
        if (!C0I28.LIZ() && Intrinsics.areEqual("desktop_widget11", "widget")) {
            str2 = "desktop_widget";
        }
        AppWidgetUtils.LIZLLL.getValue().getClass();
        String str3 = "";
        if (C0I28.LIZ()) {
            strLIZIZ = WidgetProcessSPHelper.LIZ().LJ(String.valueOf(i), "");
        } else {
            strLIZIZ = AppWidgetKevaHelper.LIZ().LIZIZ(String.valueOf(i), "auto_add");
        }
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        String packageName = context.getPackageName();
        Object objLIZ = C0H7G.LIZ(context, "ec_snssk_class_compoennt_name");
        if ((objLIZ instanceof String) && (str = (String) objLIZ) != null) {
            str3 = str;
        }
        intent.setComponent(new ComponentName(packageName, str3));
        C0I3D.LIZ.getClass();
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        builderBuildUpon.appendQueryParameter("is_from_widget", "true");
        builderBuildUpon.appendQueryParameter("widget_type", key.getValue());
        builderBuildUpon.appendQueryParameter("widget_click_area", clickTarget);
        builderBuildUpon.appendQueryParameter("widget_id", String.valueOf(i));
        builderBuildUpon.appendQueryParameter("widget_source", strLIZIZ);
        builderBuildUpon.appendQueryParameter("enter_from", key.getValue());
        builderBuildUpon.appendQueryParameter("gd_label", key.getValue());
        builderBuildUpon.appendQueryParameter("launch_mode", str2);
        builderBuildUpon.appendQueryParameter("time_stamp", String.valueOf(System.currentTimeMillis()));
        intent.putExtra("enter_from_widget", key.getValue());
        intent.setData(builderBuildUpon.build());
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(context, wid…ashCode(), intent, flags)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }
}
