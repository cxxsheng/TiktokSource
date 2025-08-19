package Y;

import X.AnonymousClass0978;
import X.C0FF8;
import X.C1002310c54;
import X.C1081320e8V;
import X.C1125810fIG;
import X.C1125820fIH;
import X.C1230420i0z;
import X.C1522770pcW;
import X.C16EP;
import X.C1972707hK;
import X.C21629419e5;
import X.C2194908c4;
import X.C381700Er7;
import X.InterfaceC1992507kW;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.android.ug.legacy.bargain.BargainNetworkHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalLoadMoreResultV2;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.component.PadKeyboardControlComponent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.api.EditUserApi;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.campaign.coin.awardpendant.view.BigAwardPendantView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ACallableS392S0100000_4 implements Callable {
    public final int $t;
    public Object l0;

    public static final Object call$12(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        return BaseListFragmentPanel.lambda$handleVideoEvent$13((C21629419e5) aCallableS392S0100000_4.l0);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return call$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return call$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return call$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return call$39(this);
            default:
                return null;
        }
    }

    public static final Object call$7(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        return (Aweme) aCallableS392S0100000_4.l0;
    }

    public static final Object call$8(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        return (FeedItemList) aCallableS392S0100000_4.l0;
    }

    public static final Object call$11(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        return GsonProtectorUtils.toJson(new Gson(), (SearchHorizontalLoadMoreResultV2) aCallableS392S0100000_4.l0);
    }

    public static final Object call$22(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        AnonymousClass0978.LIZ((List) aCallableS392S0100000_4.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        return IMUserLabelManager.LIZLLL((List) aCallableS392S0100000_4.l0);
    }

    public static final Object call$24(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Runnable) aCallableS392S0100000_4.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Function0) aCallableS392S0100000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        return EditUserApi.LIZIZ((Map) aCallableS392S0100000_4.l0);
    }

    public static final Object call$3(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Runnable) aCallableS392S0100000_4.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$31(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Function0) aCallableS392S0100000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Runnable) aCallableS392S0100000_4.l0).run();
        return Unit.INSTANCE;
    }

    public static final Object call$33(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Function0) aCallableS392S0100000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$34(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Function0) aCallableS392S0100000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$35(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Function0) aCallableS392S0100000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$36(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((Function0) aCallableS392S0100000_4.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        String str = BargainNetworkHelper.LIZ;
        BargainNetworkHelper.LIZ((C1522770pcW) aCallableS392S0100000_4.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        String str = BargainNetworkHelper.LIZ;
        BargainNetworkHelper.LIZ((C1522770pcW) aCallableS392S0100000_4.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), ((StringBuilder) aCallableS392S0100000_4.l0).toString(), 1).show();
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        boolean z;
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (iPoiServiceLLJJJJLIIL != null) {
            if (((Bundle) aCallableS392S0100000_4.l0) != null) {
                z = true;
            } else {
                z = false;
            }
            iPoiServiceLLJJJJLIIL.LJJIII(z);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$29(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C1125810fIG c1125810fIG = ((BigAwardPendantView) aCallableS392S0100000_4.l0).f13756t;
        if (c1125810fIG != null) {
            Task.callInBackground(new ACallableS392S0100000_4(c1125810fIG, 2));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C1125810fIG c1125810fIG = ((BigAwardPendantView) aCallableS392S0100000_4.l0).f13756t;
        if (c1125810fIG != null) {
            Task.callInBackground(new ACallableS392S0100000_4(c1125810fIG, 2));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", (Map<String, String>) aCallableS392S0100000_4.l0, "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.TopSearchPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.TopSearchPresenter$mobPullSearch$2", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), ((StringBuilder) aCallableS392S0100000_4.l0).toString()).show();
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1125820fIH.LIZ(eventMapBuilderNewBuilder, (C1125810fIG) aCallableS392S0100000_4.l0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_video_lottery_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.awardpendant.event.BigAwardEventHelper", "com.ss.android.ugc.campaign.coin.awardpendant.event.BigAwardEventHelper$eventPendantClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1125820fIH.LIZ(eventMapBuilderNewBuilder, (C1125810fIG) aCallableS392S0100000_4.l0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_video_lottery_bar_close_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.awardpendant.event.BigAwardEventHelper", "com.ss.android.ugc.campaign.coin.awardpendant.event.BigAwardEventHelper$eventPendantCloseClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        int iLIZ = C16EP.LIZ(((PadKeyboardControlComponent) aCallableS392S0100000_4.l0).getEventType());
        Aweme currentAweme = ((PadKeyboardControlComponent) aCallableS392S0100000_4.l0).getCurrentAweme();
        if (currentAweme != null) {
            ShareDependService.LIZ.getClass();
            return C1081320e8V.LIZ().LJJIL("keyboard", iLIZ, 0, currentAweme);
        }
        return null;
    }

    public static final Object call$15(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C2194908c4 c2194908c4 = (C2194908c4) aCallableS392S0100000_4.l0;
        c2194908c4.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c2194908c4.LJJIZ().getEventType());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("add_poi_guide_click", mapBuilder);
        return null;
    }

    public static final Object call$16(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((IMUser) aCallableS392S0100000_4.l0).getUid();
        c0ff8.LIZ.LIZIZ = ((IMUser) aCallableS392S0100000_4.l0).getSecUid();
        c0ff8.LIZ.LJ = "ImUserService-updateIMUserBlock";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJFF = true;
        return IMUserRepository.LJJ(userRequestParam);
    }

    public static final Object call$17(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((IMUser) aCallableS392S0100000_4.l0).getUid();
        c0ff8.LIZ.LIZIZ = ((IMUser) aCallableS392S0100000_4.l0).getSecUid();
        c0ff8.LIZ.LJ = "ImUserService-updateIMUserFollowStatus";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        return IMUserRepository.LJJIFFI(c0ff8.LIZ);
    }

    public static final Object call$18(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((IMUser) aCallableS392S0100000_4.l0).getUid();
        c0ff8.LIZ.LIZIZ = ((IMUser) aCallableS392S0100000_4.l0).getSecUid();
        c0ff8.LIZ.LJ = "ImUserService-updateIMUserFollowStatus";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJFF = true;
        return IMUserRepository.LJJ(userRequestParam);
    }

    public static final Object call$19(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((IMUser) aCallableS392S0100000_4.l0).getUid();
        c0ff8.LIZ.LIZIZ = ((IMUser) aCallableS392S0100000_4.l0).getSecUid();
        c0ff8.LIZ.LJ = "ImUserService-updateIMUserFollowStatus";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        return IMUserRepository.LJJIFFI(c0ff8.LIZ);
    }

    public static final Object call$2(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1125820fIH.LIZ(eventMapBuilderNewBuilder, (C1125810fIG) aCallableS392S0100000_4.l0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_video_lottery_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.coin.awardpendant.event.BigAwardEventHelper", "com.ss.android.ugc.campaign.coin.awardpendant.event.BigAwardEventHelper$eventPendantShow$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((IMUser) aCallableS392S0100000_4.l0).getUid();
        c0ff8.LIZ.LIZIZ = ((IMUser) aCallableS392S0100000_4.l0).getSecUid();
        c0ff8.LIZ.LJ = "ImUserService-updateIMUserFollowStatus";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJFF = true;
        return IMUserRepository.LJJ(userRequestParam);
    }

    public static final Object call$21(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((IMUser) aCallableS392S0100000_4.l0).getUid();
        c0ff8.LIZ.LIZIZ = ((IMUser) aCallableS392S0100000_4.l0).getSecUid();
        c0ff8.LIZ.LJ = "ImUserService-updateIMUserFollowStatus";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        return IMUserRepository.LJJIFFI(c0ff8.LIZ);
    }

    public static final Object call$37(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((EventMapBuilder) aCallableS392S0100000_4.l0).appendParam("search_entrance_style", "icon");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pull_search", ((EventMapBuilder) aCallableS392S0100000_4.l0).builder(), "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper", "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper$mobPullSearch$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$38(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ((EventMapBuilder) aCallableS392S0100000_4.l0).appendParam("search_entrance_style", "input");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", ((EventMapBuilder) aCallableS392S0100000_4.l0).builder(), "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper", "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper$mobShowSearch$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$39(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        ShareDependService.LIZ.getClass();
        ShareDependService shareDependServiceLIZ = C1081320e8V.LIZ();
        Object[] objArr = (Object[]) aCallableS392S0100000_4.l0;
        Aweme aweme = (Aweme) objArr[0];
        int iIntValue = ((Integer) objArr[1]).intValue();
        Object[] objArr2 = (Object[]) aCallableS392S0100000_4.l0;
        return shareDependServiceLIZ.LJJIL((String) objArr2[2], iIntValue, ((Integer) objArr2[3]).intValue(), aweme);
    }

    public static final Object call$13(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        Aweme aweme = ((C1230420i0z) aCallableS392S0100000_4.l0).o;
        if (aweme != null) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
            enterPersonalDetailEvent.LJJJJLL(34000, aweme);
            enterPersonalDetailEvent.LIZJ = "recommend_page";
            enterPersonalDetailEvent.LLIIJI = "recommend_page";
            enterPersonalDetailEvent.LJJJJIZL("click_head");
            enterPersonalDetailEvent.LJJJZ = aweme.getAid();
            enterPersonalDetailEvent.LJJLI = aweme.getAuthorUid();
            enterPersonalDetailEvent.LJ("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()), InterfaceC1992507kW.LIZ);
            HashMap map = new HashMap();
            map.put("is_in_client_show", ProfileManager.VERSION);
            enterPersonalDetailEvent.appendExtraParams(map);
            enterPersonalDetailEvent.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS392S0100000_4 aCallableS392S0100000_4) {
        String authorUid;
        int i;
        Aweme aweme = (Aweme) aCallableS392S0100000_4.l0;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        int i2 = 1;
        if (StringUtilsKt.isNonNullOrEmpty(authorUid) && C381700Er7.LIZIZ.LJIIJ(authorUid)) {
            i = 1;
        } else {
            i = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme2 = (Aweme) aCallableS392S0100000_4.l0;
        if (aweme2 == null || !aweme2.isFamiliar()) {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_familiar_item", i2);
        eventMapBuilderNewBuilder.appendParam("is_local_familiar", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("like_list_familiar_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.page.LikePage", "com.ss.android.ugc.aweme.page.LikePage$mobLikeListFamiliarCheck$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS392S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
