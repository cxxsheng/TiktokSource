package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11m5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19640611m5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(Context context, Map params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String value = new SettingKey<String>() { // from class: X.0zzH
        }.getValue();
        try {
            Uri uri = Uri.parse(value);
            HashMap map = new HashMap();
            String str = (String) params.get("game_id");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            map.put("game_id", str);
            String str3 = (String) params.get("prop_id");
            if (str3 == null) {
                str3 = "";
            }
            map.put("prop_id", str3);
            String str4 = (String) params.get("video_id");
            if (str4 == null) {
                str4 = "";
            }
            map.put("video_id", str4);
            String str5 = (String) params.get("room_id");
            if (str5 == null) {
                str5 = "";
            }
            map.put("room_id", str5);
            String str6 = (String) params.get("promoter_id");
            if (str6 == null) {
                str6 = "";
            }
            map.put("promoter_id", str6);
            String str7 = (String) params.get("prop_enter_from");
            if (str7 == null) {
                str7 = "";
            }
            map.put("prop_enter_from", str7);
            String str8 = (String) params.get("all_props_from");
            if (str8 == null) {
                str8 = "";
            }
            map.put("all_props_from", str8);
            String str9 = (String) params.get(Scene.SCENE_SERVICE);
            if (str9 == null) {
                str9 = "";
            }
            map.put(Scene.SCENE_SERVICE, str9);
            String str10 = (String) params.get("route_params");
            if (str10 != null) {
                str2 = str10;
            }
            map.put("route_params", str2);
            String strLIZLLL = C19548911To.LIZLLL(value, map);
            String queryParameter = uri.getQueryParameter("fallback_url");
            Uri uriBuild = Uri.parse(strLIZLLL).buildUpon().appendQueryParameter("hybrid_type", "lynx").build();
            Intrinsics.checkNotNull(uriBuild);
            LIZ(context, uriBuild, queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.hy.gam23", "spro4buydi", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GamePromoteHybrid", e.toString());
        }
    }

    public static void LIZIZ(Context context, String str, Map params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (TextUtils.isEmpty(str)) {
                GameCPLogger.LIZIZ("GamePromoteHybrid", "lynxScheme is null...");
                return;
            }
            Uri uri = Uri.parse(str);
            String strLIZLLL = C19548911To.LIZLLL(str, params);
            String queryParameter = uri.getQueryParameter("fallback_url");
            Uri uriBuild = Uri.parse(strLIZLLL).buildUpon().appendQueryParameter("hybrid_type", "lynx").build();
            Intrinsics.checkNotNull(uriBuild);
            LIZ(context, uriBuild, queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.hy.gam23", "slydi", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GamePromoteHybrid", e.toString());
        }
    }

    public static void LIZJ(Context context, String str, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (TextUtils.isEmpty(str)) {
                GameCPLogger.LIZIZ("GamePromoteHybrid", "lynxScheme is null...");
                return;
            }
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("fallback_url");
            Uri.Builder builderBuildUpon = uri.buildUpon();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            Uri uriBuild = builderBuildUpon.appendQueryParameter("hybrid_type", "lynx").build();
            Intrinsics.checkNotNull(uriBuild);
            LIZ(context, uriBuild, queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.hy.gam23", "slydiapptsc", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GamePromoteHybrid", e.toString());
        }
    }

    public static void LIZLLL(Context context, String str, Map params) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (TextUtils.isEmpty(str)) {
                GameCPLogger.LIZIZ("GamePromoteHybrid", "lynxScheme is null...");
                return;
            }
            if (str != null) {
                String strLIZJ2 = C19548911To.LIZJ(str, params);
                String queryParameter = Uri.parse(strLIZJ2).getQueryParameter("fallback_url");
                if (queryParameter != null) {
                    strLIZJ = C19548911To.LIZJ(queryParameter, params);
                } else {
                    strLIZJ = null;
                }
                Uri uriBuild = Uri.parse(strLIZJ2).buildUpon().appendQueryParameter("hybrid_type", "lynx").build();
                Intrinsics.checkNotNull(uriBuild);
                LIZ(context, uriBuild, strLIZJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.hy.gam23", "slydiv2", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GamePromoteHybrid", e.toString());
        }
    }

    public static void LIZ(Context context, Uri uri, final String str) {
        Uri uriLIZ = C19548911To.LIZ(uri);
        String queryParameter = uriLIZ.getQueryParameter("gamecp_detail_page_pad_adapt");
        if (queryParameter == null) {
            queryParameter = ProfileManager.VERSION;
        }
        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && new SettingKey<Boolean>() { // from class: X.11m8
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && C19643211mV.LIZIZ(context)) {
            String string = uriLIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Activity activityLIZLLL = C19596811f1.LIZLLL();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activityLIZLLL.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            uriLIZ = Uri.parse(C19548911To.LIZJ(string, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("width_percent", "100"), TuplesKt.to("horizontal_width_percent", "100"), TuplesKt.to("width", "0"), TuplesKt.to("landscape_custom_width", "0"), TuplesKt.to("pad_use_phone_size", ProfileManager.VERSION), TuplesKt.to("horizontal_width", String.valueOf((int) C826900WPd.LJIIL(displayMetrics.widthPixels))), TuplesKt.to("margin_bottom", "0"), TuplesKt.to("margin_right", "0"))));
            Intrinsics.checkNotNullExpressionValue(uriLIZ, "parse(...)");
        }
        HybridDialog hybridDialogShowHybridDialog = HostProxy.getHostService().getBrowserService().showHybridDialog(context, uriLIZ, new CommonLifecycle() { // from class: X.11m6
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showHybridDialog#onFallback errorCode = ");
                sb.append(i);
                sb.append("，errorMessage = ");
                sb.append(errorMessage);
                GameCPLogger.LIZIZ("GamePromoteHybrid", StringBuilderCache.release(sb));
                return TextUtils.isEmpty(str);
            }
        });
        if (hybridDialogShowHybridDialog != null) {
            hybridDialogShowHybridDialog.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.11m7
                @Override // X.InterfaceC1418980mv7
                public final void onJSBridgeCreated(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
                    if (interfaceC19641011m9 != null) {
                        interfaceC19641011m9.onJSBridgeCreated(manager);
                    }
                }
            });
        }
    }
}
