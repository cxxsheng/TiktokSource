package com.bytedance.android.gamecp.business.props;

import X.C0WP9;
import X.C0WPS;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19640611m5;
import X.C826890WPc;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.props.PropDetailDialog;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS63S0210000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PropUtils {
    public static final PropUtils LIZ = new PropUtils();

    public static String LIZ(Long l) {
        if (l == null) {
            return "";
        }
        long j = 100;
        if (l.longValue() % j == 0) {
            return String.valueOf(l.longValue() / j);
        }
        return String.valueOf(l.longValue() / 100.0f);
    }

    public static boolean LIZIZ(Long l, Long l2) {
        if (l != null && l2 != null) {
            return !Intrinsics.areEqual(l, l2);
        }
        return false;
    }

    public static void LIZJ(final Context context, final Map params, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!HostProxy.getHostService().getUserService().user().isLogin() && !z) {
            HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS63S0210000_39(context, (Context) params, (Map<String, Object>) z, false), 67), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(12), 67));
            return;
        }
        final boolean z2 = !C0WPS.LIZ();
        if (C826890WPc.LIZIZ().getBoolean("live.pref.PREF_SHOW_GAME_PROMOTE_PROP_USAGE", false)) {
            if (z) {
                C19640611m5.LJ(context, params);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PropDetailDialog(context, z2, params));
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PropUsageDialog(context, params, new C0WP9<String>() { // from class: X.11gA
                @Override // X.C0WP9
                public final void LIZ() {
                    if (z) {
                        C19640611m5.LJ(context, params);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PropDetailDialog(context, z2, params));
                    }
                    C826890WPc.LIZ().putBoolean("live.pref.PREF_SHOW_GAME_PROMOTE_PROP_USAGE", true).apply();
                }
            }, null));
        }
        GamePromoteTrack.LJIILJJIL((String) params.get("game_id"), (String) params.get("game_name"), (String) params.get("prop_id"), (String) params.get("prop_name"), (String) params.get("prop_enter_from"), (Boolean) params.get("is_discount"), (Boolean) params.get("is_introduce"), (String) params.get("all_props_from"), (Long) params.get("prop_type"));
    }

    public static void LIZLLL(Context context, String schema, Map params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            Uri uri = Uri.parse(schema);
            String queryParameter = uri.getQueryParameter("fallback_url");
            Intrinsics.checkNotNull(uri);
            Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "route_params").buildUpon();
            for (Map.Entry entry : params.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                builderBuildUpon.appendQueryParameter(str, (String) value);
            }
            builderBuildUpon.appendQueryParameter("hybrid_type", "lynx");
            Uri uriBuild = builderBuildUpon.build();
            String string = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            GameCPLogger.LIZJ("GamePromoteHybrid", string);
            Intrinsics.checkNotNull(uriBuild);
            C19640611m5.LIZ(context, uriBuild, queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.hy.gam23", "oppro4buydi", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GamePromoteHybrid", e.toString());
        }
        GamePromoteTrack.LJIILJJIL((String) params.get("game_id"), (String) params.get("game_name"), (String) params.get("prop_id"), (String) params.get("prop_name"), (String) params.get("prop_enter_from"), (Boolean) params.get("is_discount"), (Boolean) params.get("is_introduce"), (String) params.get("all_props_from"), (Long) params.get("prop_type"));
    }
}
