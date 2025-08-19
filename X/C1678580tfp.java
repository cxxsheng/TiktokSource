package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.model.event.MiniGameMobEvent;
import com.ss.android.ugc.aweme.minigame_api.merge.model.event.MiniGameMobEventManager;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678580tfp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str) {
        String queryParameter;
        if (str == null) {
            str = "";
        }
        try {
            queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.mic8", "lbrawmic", "java/lang/Exception", ProfileManager.VERSION);
            queryParameter = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
        eventMapBuilderNewBuilder.appendParam("launch_from", "search_result");
        eventMapBuilderNewBuilder.appendParam("location", "synthesize_tab");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "022004");
        eventMapBuilderNewBuilder.appendParam("entrance_form", "search_card");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "general_search");
        eventMapBuilderNewBuilder.appendParam("enter_position", "ad_brand_card");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.utils.MicroAppSchemaUtils", "com.ss.android.ugc.aweme.commercialize.utils.MicroAppSchemaUtils", "logBrandWithMicro", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static String LIZ(String str, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        if (str == null) {
            return null;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        String str6 = "search_result";
        if (!z) {
            str2 = "search_result";
        } else {
            str2 = "order";
        }
        builder.bdpLogLaunchFrom(str2);
        String str7 = "commerce_tab";
        if (!z) {
            str3 = "commerce_tab";
        } else {
            str3 = "search";
        }
        builder.bdpLogLocation(str3);
        if (z) {
            str4 = "solid_entrance";
        } else {
            str4 = "search_card";
        }
        builder.bdpLogField("entrance_form", str4);
        if (z) {
            str6 = "sidebar_myorder";
        }
        builder.bdpLogField("enter_from_merge", str6);
        if (z) {
            str7 = "search_result_ad_tab";
        }
        builder.bdpLogField("enter_position", str7);
        if (z) {
            str5 = "027006";
        } else {
            str5 = "022007";
        }
        builder.scene(str5);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            return null;
        }
        return schemaInfoBuild.toSchema();
    }

    public static void LIZIZ(Aweme aweme, String event) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !MiniGameUtils.isMicroGameSchema(awemeRawAdLIZIZ.getMicroAppUrl())) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_outer", ProfileManager.VERSION);
        MiniGameMobEventManager miniGameMobEventManagerInst = MiniGameMobEventManager.inst();
        MiniGameMobEvent.Builder builder = new MiniGameMobEvent.Builder();
        builder.setEventType("general_search");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mp_");
        sb.append(event);
        builder.setEventName(StringBuilderCache.release(sb));
        builder.setLaunchFrom("ad_40016");
        builder.setParams(aweme);
        builder.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        miniGameMobEventManagerInst.onMiniGameMobEvent(builder.build());
    }

    public static void LIZLLL(String str, String clickOrShow, boolean z) {
        String queryParameter;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(clickOrShow, "clickOrShow");
        if (str == null) {
            str = "";
        }
        try {
            queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.mic8", "lseaad", "java/lang/Exception", ProfileManager.VERSION);
            queryParameter = null;
        }
        String strConcat = "mp_".concat(clickOrShow);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
        String str6 = "search_result";
        if (!z) {
            str2 = "search_result";
        } else {
            str2 = "order";
        }
        eventMapBuilderNewBuilder.appendParam("launch_from", str2);
        String str7 = "commerce_tab";
        if (!z) {
            str3 = "commerce_tab";
        } else {
            str3 = "search";
        }
        eventMapBuilderNewBuilder.appendParam("location", str3);
        if (z) {
            str4 = "027006";
        } else {
            str4 = "022007";
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str4);
        if (z) {
            str5 = "solid_entrance";
        } else {
            str5 = "search_card";
        }
        eventMapBuilderNewBuilder.appendParam("entrance_form", str5);
        if (z) {
            str6 = "sidebar_myorder";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str6);
        if (z) {
            str7 = "search_result_ad_tab";
        }
        eventMapBuilderNewBuilder.appendParam("enter_position", str7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.utils.MicroAppSchemaUtils", "com.ss.android.ugc.aweme.commercialize.utils.MicroAppSchemaUtils", "logSearchAd", "(Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
