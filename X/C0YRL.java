package X;

import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.XiGuaProfileLynxPageExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0YRL, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str, String str2) {
        String xiguaAuthorUid;
        String aid;
        String str3 = str2;
        boolean zLJI = C0YRM.LJI();
        if (zLJI) {
            return;
        }
        String authorUid = null;
        if (aweme != null) {
            xiguaAuthorUid = aweme.getXiguaAuthorUid();
            authorUid = aweme.getAuthorUid();
        } else {
            xiguaAuthorUid = null;
        }
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str4 = aid;
        }
        MiniAppServiceProxy.inst().getService().preloadMiniApp(C0YRM.LIZIZ(null, null, zLJI, xiguaAuthorUid, authorUid, str, str3, str4, null));
    }

    public static void LIZIZ(String str, Aweme aweme, String str2, Context context, Integer num, String enterMethod, String str3, InterfaceC1067450dm8 interfaceC1067450dm8) {
        boolean z;
        String aid;
        String xiguaAuthorUid;
        String authorUid;
        String str4;
        MixStruct mixInfo;
        String aid2;
        MixStruct mixInfo2;
        Integer numValueOf;
        String uid;
        String aid3;
        User author;
        User author2;
        String aid4;
        XiGuaProfileLynxPageExperiment.Config config;
        String url;
        MixStruct mixInfo3;
        String str5 = str3;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Integer numValueOf2 = null;
        if (str5 == null) {
            str5 = null;
        }
        boolean z2 = false;
        if (aweme != null && (mixInfo3 = aweme.getMixInfo()) != null && mixInfo3.mixType == 7) {
            z = true;
        } else {
            z = false;
        }
        String str6 = "homepage_hot";
        if (z) {
            if (C0YRM.LIZLLL(str2)) {
                str6 = "collection_detail";
                str5 = "author_name";
            } else if (str5 == null || StringsKt__StringsKt.isBlank(str5)) {
                CrashlyticsWrapper.catchException(new IllegalArgumentException("小程序未传position！"));
            }
        } else if (C0YRM.LIZLLL(str2)) {
            str6 = "ixigua_full_screen_player";
            str5 = "head";
        } else {
            str5 = "avatar";
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        XiGuaProfileLynxPageExperiment.Config config2 = XiGuaProfileLynxPageExperiment.LIZ;
        XiGuaProfileLynxPageExperiment.Config config3 = (XiGuaProfileLynxPageExperiment.Config) settingsManager.getValueSafely("aweme_to_xigua_profile_use_lynx", XiGuaProfileLynxPageExperiment.Config.class, config2);
        if (config3 != null && config3.getEnabled() > 0 && (config = (XiGuaProfileLynxPageExperiment.Config) SettingsManager.getInstance().getValueSafely("aweme_to_xigua_profile_use_lynx", XiGuaProfileLynxPageExperiment.Config.class, config2)) != null && (url = config.getUrl()) != null && url.length() != 0) {
            z2 = true;
        }
        String str7 = "";
        String searchId = C1IUN.LIZJ.getSearchId("");
        if (aweme != null) {
            aid = aweme.getAid();
            xiguaAuthorUid = aweme.getXiguaAuthorUid();
            authorUid = aweme.getAuthorUid();
        } else {
            aid = null;
            xiguaAuthorUid = null;
            authorUid = null;
        }
        if (str2 == null) {
            str4 = "";
        } else {
            str4 = str2;
        }
        if (aweme != null && (aid4 = aweme.getAid()) != null) {
            str7 = aid4;
        }
        String strLIZIZ = C0YRM.LIZIZ(searchId, aid, z2, xiguaAuthorUid, authorUid, str, str4, str7, null);
        if (z2 && context != null) {
            C0YRM.LJ(context, strLIZIZ, z2);
        } else {
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            ExtraParams.Builder builder = new ExtraParams.Builder();
            if (aweme != null) {
                mixInfo = aweme.getMixInfo();
            } else {
                mixInfo = null;
            }
            builder.scene(C0YRM.LIZ(mixInfo, str2));
            builder.enterFrom(str6);
            builder.position(str5);
            builder.setStartUpAnimation(1);
            service.openMiniApp(context, strLIZIZ, builder.build());
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", BdpApiUtils.getAppId(strLIZIZ));
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("position", "head");
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("query", str);
        eventMapBuilderNewBuilder.appendParam("mp_id", "tt2bdc5d61b4f69b9e");
        if (aweme != null) {
            mixInfo2 = aweme.getMixInfo();
        } else {
            mixInfo2 = null;
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, C0YRM.LIZ(mixInfo2, str2));
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("rank", num.intValue());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, interfaceC1067450dm8, CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaProfileHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaProfileHelper", "toXiGuaProfile", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder2.appendParam("enter_method", enterMethod);
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            numValueOf = Integer.valueOf(author2.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder2.appendParam("relation_tag", numValueOf);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder2.appendParam("author_id", uid);
        if (aweme != null) {
            aid3 = aweme.getAid();
        } else {
            aid3 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", aid3);
        if (aweme != null) {
            numValueOf2 = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder2.appendParam("aweme_type", numValueOf2);
        eventMapBuilderNewBuilder2.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaProfileHelper", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaProfileHelper", "toXiGuaProfile", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;)V", "0");
    }
}
