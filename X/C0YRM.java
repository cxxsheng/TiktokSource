package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.XiguaSearchSettings;
import com.ss.android.ugc.aweme.feed.experiment.XiGuaProfileLynxPageExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRM, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRM {
    public static boolean LJI() {
        XiguaSearchSettings.Config config = (XiguaSearchSettings.Config) SettingsManager.getInstance().getValueSafely("aweme_to_xigua_serach_use_lynx", XiguaSearchSettings.Config.class, XiguaSearchSettings.LIZ);
        if (config == null || config.getEnabled() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str) {
        if (!Intrinsics.areEqual(str, "general_search") && !Intrinsics.areEqual(str, "favourite") && !Intrinsics.areEqual(str, "compilation_detail")) {
            return false;
        }
        return true;
    }

    public static String LIZ(MixStruct mixStruct, String str) {
        if (mixStruct != null && mixStruct.mixType == 7) {
            if (LIZLLL(str)) {
                return MicroConstants.Scene.IXIGUA_MIX;
            }
            return MicroConstants.Scene.IXIGUA_RECOMMEND;
        }
        if (LIZLLL(str)) {
            return MicroConstants.Scene.IXIGUA;
        }
        return MicroConstants.Scene.IXIGUA_RECOMMEND;
    }

    public static void LJ(Context context, String scheme, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (z) {
            SmartRouter.buildRoute(context, scheme).open();
            return;
        }
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.scene(MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER);
        builder.enterFrom("ixigua_full_screen_player");
        builder.position("head");
        service.openMiniApp(context, scheme, builder.build());
    }

    public static void LJFF(Aweme aweme, int i, String schema, String str, String str2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(schema, "schema");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", BdpApiUtils.getAppId(schema));
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("position", "head");
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("rank", i);
        eventMapBuilderNewBuilder.appendParam("search_id", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("query", str);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, LIZ(aweme.getMixInfo(), str2));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchSourceView", "com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchSourceView$Companion", "sendMob", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, kotlin.Unit] */
    public static String LIZIZ(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, MixStruct mixStruct) {
        String str8;
        String str9;
        String schema;
        String str10 = str7;
        HashMap map = new HashMap();
        if (str3 == null) {
            str3 = "";
        }
        map.put("to_user_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        map.put("aweme_author_id", str4);
        if (str5 == null) {
            str5 = "";
        }
        map.put("keyword", str5);
        map.put(Scene.SCENE_SERVICE, LIZ(mixStruct, str6));
        if (str10 == null) {
            str10 = "";
        }
        map.put("from_xigua_group_id", str10);
        if (str6 == null) {
            str8 = "";
        } else {
            str8 = str6;
        }
        map.put("microapp_enter_from", str8);
        if (str == null) {
            str = "";
        }
        map.put("search_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("search_result_id", str2);
        map.put("device_id", TeaAgent.getServerDeviceId());
        if (mixStruct != null) {
            String str11 = mixStruct.mixId;
            if (str11 == null) {
                str11 = "";
            }
            map.put("album_id", str11);
        }
        if (Intrinsics.areEqual("general_search", str6)) {
            map.put("location", "head");
            map.put("gd_label", "click_schema_lhft_xg_search_old");
            map.put("launch_from", "ixigua_full_screen_player");
        } else {
            map.put("location", "avatar");
            map.put("gd_label", "click_schema_lhft_xg_feed_old");
            map.put("launch_from", "homepage_hot");
        }
        CallScope callScope = new CallScope();
        FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
        flavorConfig.ensureFlavorSet();
        flavorConfig.getFlavor();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        String str12 = "pages/index-lynx/index";
        if (!Intrinsics.areEqual("general_search", str6)) {
            str9 = "pages/index-lynx/index";
        } else {
            str9 = "pages/index/index";
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        } else {
            str12 = str9;
        }
        callScope.getCallResult();
        String url = null;
        if (!Intrinsics.areEqual("general_search", str6) && !Intrinsics.areEqual("compilation_play", str6) && !Intrinsics.areEqual("compilation_detail", str6)) {
            XiGuaProfileLynxPageExperiment.Config config = (XiGuaProfileLynxPageExperiment.Config) SettingsManager.getInstance().getValueSafely("aweme_to_xigua_profile_use_lynx", XiGuaProfileLynxPageExperiment.Config.class, XiGuaProfileLynxPageExperiment.LIZ);
            if (config != null) {
                url = config.getUrl();
            }
        } else {
            XiguaSearchSettings.Config config2 = (XiguaSearchSettings.Config) SettingsManager.getInstance().getValueSafely("aweme_to_xigua_serach_use_lynx", XiguaSearchSettings.Config.class, XiguaSearchSettings.LIZ);
            if (config2 != null) {
                url = config2.getUrl();
            }
        }
        if (z && url != null) {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            for (Map.Entry entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        builder.host(SchemaInfo.Host.MICROAPP);
        builder.appId("tt2bdc5d61b4f69b9e");
        builder.startPageAndQuery(str12, map);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            return "";
        }
        return schema;
    }
}
