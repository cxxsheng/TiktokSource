package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2page.common.config.C2FeedCommonConfigFactoryAdapter;
import com.ss.android.ugc.aweme.c2page.common.mob.Constants$C2CardShowType;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.ClientShowV2Type;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEvents;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonLiveShowFixExp;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.CommonReasonInfo;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BCK {
    public static final void LJIIJ(C2RecommendHolder ctx) {
        String string;
        Aweme aweme;
        boolean zLJIJ;
        boolean zLJIILL;
        boolean zLJIILIIL;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Bundle arguments = ctx.i.getFragment().getArguments();
        String requestMethod = "";
        if (arguments == null || (string = arguments.getString("IC2FeedCommonConfigFactory", "")) == null) {
            string = "";
        }
        InterfaceC21284918Bg.LIZ.getClass();
        Object obj = ((LinkedHashMap) C18BU.LIZIZ).get(string);
        Intrinsics.checkNotNull(obj);
        String eventType = new C2FeedCommonConfigFactoryAdapter((InterfaceC21284918Bg) obj).getEventType();
        int i = 1;
        int iIntValue = 0;
        if (eventType.length() == 0) {
            eventType = "homepage_square";
        }
        C1B9D model = ctx.getModel();
        if (model != null) {
            aweme = model.b;
        } else {
            aweme = null;
        }
        Integer numValueOf = Integer.valueOf(ctx.r);
        String str = ctx.i.LIZJ().LIZIZ;
        if (str == null) {
            str = "";
        }
        if (aweme != null) {
            zLJIJ = C1BCM.LJIJ(aweme);
            zLJIILL = C1BCM.LJIILL(aweme);
            zLJIILIIL = C1BCM.LJIILIIL(aweme);
            requestMethod = C552300Leb.LIZ(aweme);
        } else {
            zLJIJ = false;
            zLJIILL = false;
            zLJIILIIL = false;
        }
        Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        if (Intrinsics.areEqual(str, EnterMethod.C2_RECOMMEND_DEFAULT_LANDING.getMethod())) {
            i = 2;
        } else if (ArraysKt___ArraysKt.contains(new String[]{"click_home_view", "click_xtab"}, str)) {
            i = 3;
        }
        eventMapBuilderNewBuilder.appendParam("entrance", i);
        eventMapBuilderNewBuilder.appendParam("is_first_click_view", Intrinsics.areEqual(str, "click_xtab") ? 1 : 0);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        eventMapBuilderNewBuilder.appendParam("cover_status", iIntValue);
        eventMapBuilderNewBuilder.appendParam("is_from_cache", Boolean.valueOf(zLJIJ));
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", Boolean.valueOf(zLJIILL));
        eventMapBuilderNewBuilder.appendParam("is_first_refresh", Boolean.valueOf(zLJIILIIL));
        eventMapBuilderNewBuilder.appendParam("request_method", requestMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_column_cover_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobCoverStatus", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZZLjava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJIIJJI(C1BCY ctx) {
        Aweme aweme;
        C921650Zyy c921650Zyy;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if ((!Intrinsics.areEqual(ctx.LJIILIIL().getEventType(), "homepage_video_hotsoon") || !((Boolean) HotsoonLiveShowFixExp.LIZ.getValue()).booleanValue() || !((Boolean) HotsoonC2ReplaceExp.LIZJ.getValue()).booleanValue()) && (aweme = ctx.getAweme()) != null && aweme.getAwemeType() == 101) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                iLiveOuterServiceLLLLLLIL.LLIIIJ();
                c921650Zyy = C921650Zyy.LIZ;
            } else {
                c921650Zyy = null;
            }
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            HashMap<String, String> map = new HashMap<>();
            map.put("client_rank", String.valueOf(ctx.LLZLLIL() + 1));
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            map.put("entrance_video_id", aid);
            liveLogParamLJFF.LIZIZ = "double_cover";
            liveLogParamLJFF.LIZ = ctx.LJIILIIL().getEventType();
            liveLogParamLJFF.LJ = "click";
            Map<String, String> mapLIZ = ctx.LJIILIIL().LIZ().LIZ(C2MobEventName.LIVE_SDK_LIVE_SHOW, null);
            if (mapLIZ == null) {
                mapLIZ = MapsKt__MapsKt.emptyMap();
            }
            map.putAll(mapLIZ);
            liveLogParamLJFF.LJII = map;
            if (c921650Zyy != null) {
                c921650Zyy.LIZJ(liveLogParamLJFF);
            }
        }
    }

    public static final void LJIILIIL(C2RecommendHolder c2RecommendHolder) {
        int i;
        long jCurrentTimeMillis;
        long j;
        int i2;
        int i3;
        String eventType;
        int i4 = 1;
        if (Intrinsics.areEqual(c2RecommendHolder.i.LIZJ().LIZIZ, EnterMethod.C2_RECOMMEND_DEFAULT_LANDING.getMethod())) {
            i = 2;
            jCurrentTimeMillis = System.currentTimeMillis();
            j = C997103oM.LIZ.LJIIIIZZ;
        } else {
            if (ArraysKt___ArraysKt.contains(new String[]{"click_home_view", "click_xtab"}, c2RecommendHolder.i.LIZJ().LIZIZ)) {
                i = 3;
            } else {
                i = 1;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            j = c2RecommendHolder.i.LJ().LIZIZ;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder, c2RecommendHolder);
        eventMapBuilderNewBuilder.appendParam("build_time", jCurrentTimeMillis - j);
        Aweme aweme = c2RecommendHolder.getAweme();
        if (aweme != null && C1BCM.LJIJ(aweme)) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_from_cache", i2);
        Aweme aweme2 = c2RecommendHolder.getAweme();
        if (aweme2 != null && C1BCM.LJIILL(aweme2)) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", i3);
        Aweme aweme3 = c2RecommendHolder.getAweme();
        if (aweme3 == null || !C1BCM.LJI(aweme3)) {
            i4 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", i4);
        C21627819dp c21627819dp = C21627819dp.LIZ;
        InterfaceC2205021BBp interfaceC2205021BBp = c2RecommendHolder.i;
        if (interfaceC2205021BBp == null || (eventType = interfaceC2205021BBp.getEventType()) == null) {
            eventType = "homepage_square";
        }
        c21627819dp.getClass();
        eventMapBuilderNewBuilder.appendParam("is_double_column_new", C21627819dp.LIZ(eventType) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("entrance", i);
        C1BBS.LIZIZ(eventMapBuilderNewBuilder, c2RecommendHolder.i);
        LIZJ(eventMapBuilderNewBuilder, c2RecommendHolder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_column_fmp_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2RealMobFmp", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;)V", ProfileManager.VERSION);
    }

    public static final void LJIIIZ(C1BCY ctx) {
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Aweme aweme = ctx.getAweme();
        if (aweme == null) {
            return;
        }
        boolean zLJIJ = C1BCM.LJIJ(aweme);
        String str5 = ProfileManager.VERSION;
        if (!zLJIJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!C1BCM.LJIILL(aweme)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        C2204461B9l c2204461B9lLLLF = ctx.LLLF();
        LJIIJJI(ctx);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder, ctx);
        boolean z = true;
        eventMapBuilderNewBuilder.appendParam("client_rank", String.valueOf(ctx.LLZLLIL() + 1));
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
        if (c2204461B9lLLLF != null) {
            i = c2204461B9lLLLF.LIZ;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cut_type", i);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        eventMapBuilderNewBuilder.appendParam("card_type", ctx.W0());
        if (!C1BCM.LJI(aweme)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct == null || !fallCardStruct.isTidy) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_tidy", str4);
        if (!C1BCM.LJIILIIL(aweme)) {
            str5 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_first_refresh", str5);
        LJII(eventMapBuilderNewBuilder, aweme);
        LJIIIIZZ(eventMapBuilderNewBuilder, aweme);
        LJI(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        if (StringExtKt.isNotNullOrEmpty(C1BCM.LJ(aweme))) {
            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, C1BCM.LJ(aweme));
        }
        Long lValueOf = Long.valueOf(C552300Leb.LIZIZ(aweme));
        if (lValueOf.longValue() <= 0) {
            z = false;
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("from_response_duration", System.currentTimeMillis() - lValueOf.longValue());
        }
        C1BBS.LIZIZ(eventMapBuilderNewBuilder, ctx.LJIILIIL());
        LIZJ(eventMapBuilderNewBuilder, ctx);
        LIZIZ(aweme, ctx.LJIILIIL().getEventType(), eventMapBuilderNewBuilder);
        LIZLLL(eventMapBuilderNewBuilder, aweme);
        LJ(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("list_req_cnt", C1BCM.LJFF(aweme));
        eventMapBuilderNewBuilder.appendParam(ctx.LJIILIIL().LIZ().LIZ(C2MobEventName.FEED_CLIENT_SHOW, null));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobClientShow", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;)V", ProfileManager.VERSION);
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, Aweme aweme) {
        boolean z;
        if (C1BCM.LJI(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !C1BCM.LJIILL(aweme)) {
            eventMapBuilder.appendParam("is_issue_from_single", 0);
        } else {
            eventMapBuilder.appendParam("is_issue_from_single", 1);
        }
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        SpecialImageStruct specialImageStruct;
        int i = 0;
        if (AwemeUtilKt.isFromNotes(aweme) && (specialImageStruct = aweme.specialImageInfo) != null && specialImageStruct.imageType == 4) {
            i = 1;
        }
        eventMapBuilder.appendParam("is_life_item", i);
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, final C1BCY ctx) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        C1231650i2y c1231650i2y = ctx.LJIILIIL().LIZ().LIZ;
        Aweme aweme = ctx.getAweme();
        String strW0 = ctx.W0();
        if (strW0 == null) {
            strW0 = "";
        }
        eventMapBuilder.appendParam(c1231650i2y.LIZ(new C1BBI(aweme, null, strW0, ctx.f0(), ctx.LLZLLIL(), ctx.x(), new C1BBY() { // from class: X.1BCJ
            @Override // X.C1BBY
            public final C20294814Ml LIZ() {
                return ctx.LJIILIIL().LIZ();
            }

            @Override // X.C1BBY
            public final C1BCP LIZJ() {
                return ctx.LJIILIIL().LIZJ();
            }

            @Override // X.C1BBY
            public final String getEventType() {
                return ctx.LJIILIIL().getEventType();
            }
        }, 0)));
    }

    public static final void LJI(EventMapBuilder eventMapBuilder, Aweme aweme) {
        if (C1BCM.LJI(aweme)) {
            Intrinsics.checkNotNullParameter(aweme, "<this>");
            Boolean bool = (Boolean) aweme.getOtherParam("C2_PLAYABLE_CARD_MARKED_NORMAL");
            if (bool != null && bool.booleanValue()) {
                return;
            }
            eventMapBuilder.appendParam("cover_play_type", "cover_auto_play");
        }
    }

    public static final void LJII(EventMapBuilder eventMapBuilder, Aweme aweme) {
        CommonReasonInfo commonReasonInfo;
        List<CommonReasonInfo> listLJIIIIZZ = C1BCM.LJIIIIZZ(aweme);
        String str = null;
        if (listLJIIIIZZ != null) {
            commonReasonInfo = (CommonReasonInfo) CollectionsKt___CollectionsKt.first((List) listLJIIIIZZ);
        } else {
            commonReasonInfo = null;
        }
        if (commonReasonInfo != null) {
            eventMapBuilder.appendParam("recommend_type", commonReasonInfo.getId());
            return;
        }
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct != null) {
            str = fallCardStruct.recommendReason;
        }
        User author = aweme.getAuthor();
        if (!Intrinsics.areEqual(str, "猜你想看") && !Intrinsics.areEqual(str, "猜你喜欢")) {
            if (author != null) {
                if (author.getFollowStatus() == 2) {
                    eventMapBuilder.appendParam("recommend_type", "friend");
                    return;
                } else if (author.getFollowStatus() == 1) {
                    eventMapBuilder.appendParam("recommend_type", "following");
                    return;
                }
            }
            if (C1231890i3M.LIZ(aweme) == null) {
                return;
            }
            eventMapBuilder.appendParam("recommend_type", "hotlist");
            return;
        }
        eventMapBuilder.appendParam("recommend_type", "recommend");
    }

    public static final void LJIIIIZZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        if (!Intrinsics.areEqual(C1BCM.LIZLLL(aweme), Constants$C2CardShowType.NEW_LOAD.getType())) {
            eventMapBuilder.appendParam("show_type", C1BCM.LIZLLL(aweme));
            return;
        }
        if (C1BCM.LJI(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.HOT_INHERITANCE.getType());
        } else if (C1BCM.LJIJ(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.CACHE_BEFORE_REFRESH.getType());
        } else if (C1BCM.LJIILL(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.HOT_ITEM_PLACEHOLDER.getType());
        } else if (C1BCM.LJIIZILJ(aweme)) {
            C1BCM.LJIJI(aweme, Constants$C2CardShowType.OUT_OF_TIME_REFRESH.getType());
        }
        eventMapBuilder.appendParam("show_type", C1BCM.LIZLLL(aweme));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r7, X.C1BCY r8) {
        /*
            X.1BBp r0 = r8.LJIILIIL()
            X.C1BBS.LIZ(r7, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r8.getAweme()
            X.1BBp r0 = r8.LJIILIIL()
            java.lang.String r6 = r0.getEventType()
            if (r2 == 0) goto L99
            java.lang.String r0 = r2.getAuthorUid()
            java.lang.String r4 = "author_id"
            r7.appendParam(r4, r0)
            java.lang.String r1 = "group_id"
            java.lang.String r0 = r2.getAid()
            r7.appendParam(r1, r0)
            java.lang.String r1 = "aweme_type"
            int r0 = r2.getAwemeType()
            r7.appendParam(r1, r0)
            com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService r5 = com.ss.android.ugc.aweme.awemeservice.RequestIdService.LJ()
            r3 = 0
            if (r5 == 0) goto Lb3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r2.getAid()
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0Fyy r0 = r5.LIZLLL(r0)
            if (r0 == 0) goto Lb3
            java.lang.String r1 = r0.LIZ
            if (r1 == 0) goto Lb3
            int r0 = r1.length()
            if (r0 <= 0) goto Lb3
        L59:
            X.0Ycn r0 = X.C1972707hK.LIZ
            java.lang.String r1 = r0.LIZIZ(r1)
            java.lang.String r0 = "log_pb"
            r7.appendParam(r0, r1)
            int r1 = r2.getAwemeType()
            r0 = 101(0x65, float:1.42E-43)
            if (r1 != r0) goto L82
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r2.getLiveRoom()
            if (r0 == 0) goto La8
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getIdString()
            if (r0 == 0) goto La8
            r3 = r0
        L7f:
            r7.appendParam(r4, r3)
        L82:
            boolean r0 = X.C21629519e6.LJJJJI(r2)
            if (r0 == 0) goto La1
            boolean r0 = X.C21629519e6.LJJJLL(r2)
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.c2page.common.mob.Constants$MediaTypeEnum r0 = com.ss.android.ugc.aweme.c2page.common.mob.Constants$MediaTypeEnum.SLIDES
            java.lang.String r1 = r0.getValue()
        L94:
            java.lang.String r0 = "media_type"
            r7.appendParam(r0, r1)
        L99:
            return
        L9a:
            int r0 = r2.mediaType
            java.lang.String r1 = java.lang.String.valueOf(r0)
            goto L94
        La1:
            int r0 = r2.mediaType
            java.lang.String r1 = java.lang.String.valueOf(r0)
            goto L94
        La8:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r2.getLiveRoom()
            if (r0 == 0) goto L7f
            java.lang.String r3 = r0.getOwnerUserIdString()
            goto L7f
        Lb3:
            java.lang.String r1 = r2.getRequestId()
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BCK.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.1BCY):void");
    }

    public static final void LIZIZ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        if (Intrinsics.areEqual(str, "homepage_square")) {
            String desc = aweme.previewTitle;
            if (desc == null) {
                desc = aweme.getDesc();
            }
            Map<?, ?> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("text", desc));
            AhaUtil.Companion.getClass();
            eventMapBuilder.appendParam("cover_details", Json.INSTANCE.map2json(mapMapOf));
        }
    }

    public static final void LJIIL(C1BCY ctx, ClientShowV2Type showType, String showPct) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(showPct, "showPct");
        Aweme aweme = ctx.getAweme();
        if (aweme == null) {
            return;
        }
        boolean zLJIJ = C1BCM.LJIJ(aweme);
        String str2 = ProfileManager.VERSION;
        if (!zLJIJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!C1BCM.LJIILL(aweme)) {
            str2 = "0";
        }
        C2204461B9l c2204461B9lLLLF = ctx.LLLF();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZ(eventMapBuilderNewBuilder, ctx);
        boolean z = true;
        eventMapBuilderNewBuilder.appendParam("client_rank", String.valueOf(ctx.LLZLLIL() + 1));
        eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
        eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
        if (c2204461B9lLLLF != null) {
            i = c2204461B9lLLLF.LIZ;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cut_type", i);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        eventMapBuilderNewBuilder.appendParam("card_type", ctx.W0());
        eventMapBuilderNewBuilder.appendParam("show_type", showType.getType());
        eventMapBuilderNewBuilder.appendParam("show_pct", showPct);
        LJII(eventMapBuilderNewBuilder, aweme);
        LJI(eventMapBuilderNewBuilder, aweme);
        eventMapBuilderNewBuilder.appendParam("is_cut", 0);
        if (StringExtKt.isNotNullOrEmpty(C1BCM.LJ(aweme))) {
            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, C1BCM.LJ(aweme));
        }
        Long lValueOf = Long.valueOf(C552300Leb.LIZIZ(aweme));
        if (lValueOf.longValue() <= 0) {
            z = false;
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("from_response_duration", System.currentTimeMillis() - lValueOf.longValue());
        }
        C1BBS.LIZIZ(eventMapBuilderNewBuilder, ctx.LJIILIIL());
        LIZJ(eventMapBuilderNewBuilder, ctx);
        LIZIZ(aweme, ctx.LJIILIIL().getEventType(), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam(ctx.LJIILIIL().LIZ().LIZ(C2MobEventName.FEED_CLIENT_SHOW, null));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_show_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2OldMobClientShowV2", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;Lcom/ss/android/ugc/aweme/c2page/impl/newarchitecture/mob/ClientShowV2Type;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static EventMapBuilder LJFF(Aweme aweme, InterfaceC2201071AyU type, int i, C1BBI c1bbi, int i2) {
        String str;
        String label;
        String eventType;
        C1BBY c1bby;
        if ((i2 & 8) != 0) {
            c1bbi = null;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (aweme != null) {
            String key = type.getKey();
            if (Intrinsics.areEqual(key, "button_type")) {
                str = "dislike_type";
            } else if (Intrinsics.areEqual(key, "feedback_type")) {
                str = "complain_type";
            }
            String label2 = type.getLabel();
            if (Intrinsics.areEqual(label2, "item")) {
                label = "dislike_content";
            } else if (Intrinsics.areEqual(label2, "author")) {
                label = "dislike_anchor";
            } else {
                label = type.getLabel();
            }
            if (c1bbi == null || (c1bby = c1bbi.LJI) == null || (eventType = c1bby.getEventType()) == null) {
                eventType = "homepage_square";
            }
            eventMapBuilder.appendParam("enter_from_merge", eventType);
            eventMapBuilder.appendParam("enter_method", "double_cover");
            eventMapBuilder.appendParam("action_type", "click");
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null) {
                eventMapBuilder.appendParam("room_id", roomLIZ.getRoomId());
                eventMapBuilder.appendParam("anchor_id", roomLIZ.getAnchorId());
                eventMapBuilder.appendParam("to_user_id", roomLIZ.getAnchorId());
            }
            Intrinsics.checkNotNull(eventMapBuilder);
            MobEvents.LIZ(eventMapBuilder, c1bbi);
            eventMapBuilder.appendParam("request_page", "long_press");
            eventMapBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilder.appendParam("event_page", "double_cover");
            eventMapBuilder.appendParam(str, label);
            eventMapBuilder.appendParam("client_rank", i);
        }
        return eventMapBuilder;
    }
}
