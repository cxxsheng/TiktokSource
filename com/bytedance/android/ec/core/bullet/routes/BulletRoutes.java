package com.bytedance.android.ec.core.bullet.routes;

import X.C1548740qIP;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.bullet.routes.BulletRoutesActivity;
import com.bytedance.android.ec.core.bullet.views.BulletOpenPanelControl;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BulletRoutes {
    public static final BulletRoutes INSTANCE = new BulletRoutes();

    private final boolean interceptAsActivityMode(String str) {
        Uri uri = Uri.parse(str);
        if (!uri.getQueryParameterNames().contains("as_activity")) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("as_activity");
        if (!Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && !Intrinsics.areEqual(queryParameter, "true")) {
            return false;
        }
        return true;
    }

    private final JSONObject toJSONObject(String str) {
        try {
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.rou23.bul49", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e, "json_format_error");
        }
        return new JSONObject();
    }

    public final int getScreenHeight(Context context) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            if (defaultDisplay == null) {
                return 0;
            }
            defaultDisplay.getSize(point);
            return point.y;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return displayMetrics.heightPixels;
    }

    public final boolean interceptAsPanelMode(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        if (!uri.getQueryParameterNames().contains("as_panel")) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("as_panel");
        if (!Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && !Intrinsics.areEqual(queryParameter, "true")) {
            return false;
        }
        return true;
    }

    private final int toIntOrDefault(String str, int i) {
        if (str != null) {
            return Integer.parseInt(str);
        }
        return i;
    }

    public final boolean toBooleanOrDefault(String str, boolean z) {
        if (str == null) {
            return z;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && !Intrinsics.areEqual(str, "true")) {
            return false;
        }
        return true;
    }

    public final void openAsPanelMode(Context context, final String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (interceptAsActivityMode(url)) {
            if (context instanceof Application) {
                final Activity activityByLevel = ECAppInfoService.INSTANCE.getActivityByLevel(2);
                if (activityByLevel != null) {
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "BulletRoutesActivity$Companion_start");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.05pC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent intent = new Intent(activityByLevel, (Class<?>) BulletRoutesActivity.class);
                            String str = url;
                            Activity activity = activityByLevel;
                            intent.putExtra("BULLET_ROUTE_SCHEMA", str);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                        }
                    }, 500L);
                    return;
                }
                return;
            }
            if (!(context instanceof Activity)) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) BulletRoutesActivity.class);
            intent.putExtra("BULLET_ROUTE_SCHEMA", url);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
            return;
        }
        openAsPanelMode(context, ECMegaUrlDataUtils.INSTANCE.LIZIZ(url, "", true, false), AFLambdaS359S0000000_7.get$arr$(21));
    }

    public final void openAsPanelMode(Context context, final String schema, final Function1<? super String, Unit> loadStatusCB) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(loadStatusCB, "loadStatusCB");
        Uri uri = Uri.parse(schema);
        final JSONObject jSONObject = toJSONObject(uri.getQueryParameter("params"));
        final JSONObject jSONObject2 = toJSONObject(uri.getQueryParameter("keyboard_style"));
        final JSONObject jSONObject3 = toJSONObject(uri.getQueryParameter("style"));
        final int intOrDefault = toIntOrDefault(uri.getQueryParameter("type"), 0);
        final int intOrDefault2 = toIntOrDefault(uri.getQueryParameter("trigger_origin"), 0);
        final boolean booleanOrDefault = toBooleanOrDefault(uri.getQueryParameter("show_close"), false);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = toIntOrDefault(uri.getQueryParameter("height"), 0);
        String queryParameter = uri.getQueryParameter("height_percent");
        if (queryParameter != null && queryParameter.length() > 0) {
            intRef.element = (int) ((ScreenUtils.getScreenHeight(context) * Float.parseFloat(queryParameter)) / 100.0f);
        }
        final String queryParameter2 = uri.getQueryParameter("mask_color");
        if (queryParameter2 == null) {
            queryParameter2 = "#00000000";
        }
        final boolean booleanOrDefault2 = toBooleanOrDefault(uri.getQueryParameter("close_by_mask"), false);
        final boolean booleanOrDefault3 = toBooleanOrDefault(uri.getQueryParameter("close_by_gesture"), false);
        final boolean booleanOrDefault4 = toBooleanOrDefault(uri.getQueryParameter("block_back_press"), false);
        final boolean booleanOrDefault5 = toBooleanOrDefault(uri.getQueryParameter("listen_keyboard"), false);
        final String queryParameter3 = uri.getQueryParameter("origin_container_id");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(context, false, schema, new Function1<Activity, Unit>() { // from class: com.bytedance.android.ec.core.bullet.routes.BulletRoutes.openAsPanelMode.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
                Activity it = activity;
                Intrinsics.checkNotNullParameter(it, "it");
                String str = schema;
                JSONObject jSONObject4 = jSONObject;
                int i = intOrDefault;
                int i2 = intOrDefault2;
                boolean z = booleanOrDefault;
                int i3 = intRef.element;
                String str2 = queryParameter2;
                boolean z2 = booleanOrDefault2;
                boolean z3 = booleanOrDefault3;
                BulletOpenPanelControl.LIZ(it, C1548740qIP.LIZ(i, i2, i3, str, str2, queryParameter3, jSONObject4, jSONObject2, jSONObject3, z, z2, z3, booleanOrDefault4, booleanOrDefault5), AFLambdaS389S0000000_31.get$arr$(12), loadStatusCB);
                return Unit.INSTANCE;
            }
        }, AFLambdaS303S0000000_7.get$arr$(146));
    }
}
