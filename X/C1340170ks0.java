package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardManager;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ks0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340170ks0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String action, String propList, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(propList, "propList");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", action);
        eventMapBuilderNewBuilder.appendParam("prop_list", propList);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_red_packets", str);
        eventMapBuilderNewBuilder.appendParam("prop_req_id", RecommendFeedStickerCardManager.LJIIIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_prop_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper", "mobMultiPropCard", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LIZIZ(final int i, final String str, final String creationId, final boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        IExternalService.Companion.asyncSpi(null).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.familiar.sticker.statistics.RecommendStickerMobHelper$mobPropShoot$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                String str2;
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                IAVMobService iAVMobServiceProvideMobService = execute.monitorService().provideMobService();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                RecommendFeedStickerCardManager recommendFeedStickerCardManager = RecommendFeedStickerCardManager.LIZ;
                eventMapBuilderNewBuilder.appendParam("prop_req_id", RecommendFeedStickerCardManager.LJIIIZ);
                eventMapBuilderNewBuilder.appendParam("prop_id", str);
                eventMapBuilderNewBuilder.appendParam("impr_position", i);
                eventMapBuilderNewBuilder.appendParam("card_position", i);
                eventMapBuilderNewBuilder.appendParam("prop_selected_from", "prop_card");
                eventMapBuilderNewBuilder.appendParam("is_default_prop", 0);
                eventMapBuilderNewBuilder.appendParam("shoot_entrance", "prop_card");
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                eventMapBuilderNewBuilder.appendParam("shoot_way", "prop_card");
                eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_click_red_packets", str2);
                eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
