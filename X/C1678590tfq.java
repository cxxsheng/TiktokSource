package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0tfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678590tfq {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        builder.bdpLogLaunchFrom("search_result");
        builder.bdpLogLocation("synthesize_tab");
        builder.bdpLogField("entrance_form", "search_card");
        builder.bdpLogField("enter_from_merge", "general_search");
        builder.bdpLogField("enter_position", "ad_brand_card");
        builder.scene("022004");
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            return null;
        }
        return schemaInfoBuild.toSchema();
    }

    public static void LIZIZ(Aweme aweme, String event) {
        String microAppUrl;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl()) != null && !TextUtils.isEmpty(microAppUrl) && StringsKt__StringsKt.contains$default((CharSequence) microAppUrl, (CharSequence) "microgame", false, 2, (Object) null)) {
            boolean zLJJJJL = CommonAdDataBaseUtils.LJJJJL(aweme);
            if (CommonAdDataBaseUtils.LJIIIZ(aweme) == 2) {
                z = true;
            } else {
                z = false;
            }
            Map<String, String> eventParamMap = MiniGameEventUtils.INSTANCE.getEventParamMap(aweme, zLJJJJL, z, "general_search", "ad_40016");
            eventParamMap.put("is_outer", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_".concat(event), eventParamMap, "com.ss.android.ugc.aweme.commercialize.search.util.MicroAppSchemaUtils", "com.ss.android.ugc.aweme.commercialize.search.util.MicroAppSchemaUtils", "logBiddingAdWithMicro", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    public static void LIZJ(String str, String clickOrShow) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(clickOrShow, "clickOrShow");
        if (str == null) {
            str = "";
        }
        try {
            queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.uti.mic8", "lbrawmic", "java/lang/Exception", ProfileManager.VERSION);
            queryParameter = null;
        }
        String strConcat = "mp_".concat(clickOrShow);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
        eventMapBuilderNewBuilder.appendParam("launch_from", "search_result");
        eventMapBuilderNewBuilder.appendParam("location", "synthesize_tab");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "022004");
        eventMapBuilderNewBuilder.appendParam("entrance_form", "search_card");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "general_search");
        eventMapBuilderNewBuilder.appendParam("enter_position", "ad_brand_card");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strConcat, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.search.util.MicroAppSchemaUtils", "com.ss.android.ugc.aweme.commercialize.search.util.MicroAppSchemaUtils", "logBrandWithMicro", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
