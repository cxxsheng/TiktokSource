package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.collect.CollectStatus;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.ReportFeedAdAction;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareFlavorServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085570eFM implements SheetAction {
    public static final String h = ChannelKey.collect.getValue();
    public final Aweme a;
    public final String b;
    public final int c;
    public final SharePackage d;
    public CollectActionPresenter e;
    public FeedLiveShareParams f;
    public Context g;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        if (this.a.isCollected()) {
            return R.drawable.__res_0x7f0859d3;
        }
        return R.drawable.__res_0x7f0859d9;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        if (this.a.isCollected()) {
            ShareFlavorServiceImpl.LJ().LIZJ();
            return R.string.__res_0x7f110fa0;
        }
        ShareFlavorServiceImpl.LJ().LIZIZ();
        return R.string.__res_0x7f118616;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (this.d != null && ShareFeedImpl.LJJI().LJIJJ(this.d)) {
            if (this.a.isCollected()) {
                return R.drawable.__res_0x7f0859d2;
            }
            return R.drawable.__res_0x7f0859d8;
        }
        if (this.a.isCollected()) {
            if (C1083510eC2.LIZ) {
                return R.drawable.__res_0x7f0859eb;
            }
            if (TiktokSkinHelper.isNightMode()) {
                return R.drawable.__res_0x7f0859d2;
            }
            return R.drawable.__res_0x7f0859d1;
        }
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859cd;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f0859d8;
        }
        return R.drawable.__res_0x7f0859d7;
    }

    public final void LIZJ() {
        CollectActionPresenter collectActionPresenter = null;
        if (this.e == null) {
            CollectActionPresenter collectActionPresenter2 = new CollectActionPresenter();
            this.e = collectActionPresenter2;
            collectActionPresenter2.setEnterFrom(this.b);
            CollectActionPresenter collectActionPresenter3 = this.e;
            if (collectActionPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectActionPresenter");
                collectActionPresenter3 = null;
            }
            collectActionPresenter3.aweme = this.a;
        }
        CollectActionPresenter collectActionPresenter4 = this.e;
        if (collectActionPresenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collectActionPresenter");
            collectActionPresenter4 = null;
        }
        collectActionPresenter4.LJJ(new InterfaceC1341470ku6() { // from class: X.0eFN
            @Override // X.InterfaceC1341470ku6
            public final void onCollectFailed(Exception exc) {
            }

            @Override // X.InterfaceC1341470ku6
            public final void onCollectSuccess(BaseResponse baseResponse) {
                if (!this.a.a.isCollected()) {
                    this.a.a.setCollectStatus(1);
                    EventBusWrapper.post(new Object(this.a.a.getAid(), CollectStatus.COLLECTED) { // from class: X.0QXJ
                        public final String LIZ;
                        public final CollectStatus LIZIZ;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C0QXJ)) {
                                return false;
                            }
                            C0QXJ c0qxj = (C0QXJ) obj;
                            return Intrinsics.areEqual(this.LIZ, c0qxj.LIZ) && this.LIZIZ == c0qxj.LIZIZ;
                        }

                        public final int hashCode() {
                            String str = this.LIZ;
                            return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CollectStatusEvent(aid=");
                            sb.append(this.LIZ);
                            sb.append(", collectStatus=");
                            sb.append(this.LIZIZ);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            Intrinsics.checkNotNullParameter(collectStatus, "collectStatus");
                            this.LIZ = str;
                            this.LIZIZ = collectStatus;
                        }
                    });
                    AwemeService.LJIJI().LJIIJ(1, this.a.a);
                    ReportFeedAdAction.RetrofitApi retrofitApi = ReportFeedAdAction.LIZ;
                    C1085570eFM c1085570eFM = this.a;
                    ReportFeedAdAction.LIZIZ(c1085570eFM.b, c1085570eFM.a, 3);
                    return;
                }
                this.a.a.setCollectStatus(0);
                EventBusWrapper.post(new Object(this.a.a.getAid(), CollectStatus.UN_COLLECTED) { // from class: X.0QXJ
                    public final String LIZ;
                    public final CollectStatus LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0QXJ)) {
                            return false;
                        }
                        C0QXJ c0qxj = (C0QXJ) obj;
                        return Intrinsics.areEqual(this.LIZ, c0qxj.LIZ) && this.LIZIZ == c0qxj.LIZIZ;
                    }

                    public final int hashCode() {
                        String str = this.LIZ;
                        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CollectStatusEvent(aid=");
                        sb.append(this.LIZ);
                        sb.append(", collectStatus=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        Intrinsics.checkNotNullParameter(collectStatus, "collectStatus");
                        this.LIZ = str;
                        this.LIZIZ = collectStatus;
                    }
                });
                AwemeService.LJIJI().LJIIJ(0, this.a.a);
            }
        });
        if (Intrinsics.areEqual(this.b, "academy")) {
            CollectActionPresenter collectActionPresenter5 = this.e;
            if (collectActionPresenter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectActionPresenter");
            } else {
                collectActionPresenter = collectActionPresenter5;
            }
            collectActionPresenter.sendRequest(10, this.a.getAid(), Integer.valueOf(!this.a.isCollected() ? 1 : 0));
        } else {
            CollectActionPresenter collectActionPresenter6 = this.e;
            if (collectActionPresenter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectActionPresenter");
            } else {
                collectActionPresenter = collectActionPresenter6;
            }
            collectActionPresenter.sendRequest(2, this.a.getAid(), Integer.valueOf(!this.a.isCollected() ? 1 : 0), new C1085630eFS());
        }
        IPerfService iPerfService = C1232400i4B.LIZ;
        Aweme aweme = this.a;
        iPerfService.emitEvent(new C1676560tcZ(4, aweme, Integer.valueOf(!aweme.isCollected() ? 1 : 0)));
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public static String LIZ(SharePackage sharePackage) {
        String string = sharePackage.getExtras().getString("enter_method");
        if (string == null) {
            string = "";
        }
        if (string.length() <= 0) {
            return "click_share_button";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        FeedLiveShareParams feedLiveShareParams;
        String watchType;
        String roomId;
        String anchorId;
        String privacyStatus;
        String coPlayUserType;
        String coPlayBelongUserType;
        String coPlayOperateUser;
        Integer numValueOf;
        String str;
        Integer numValueOf2;
        String roomId2;
        String anchorId2;
        String privacyStatus2;
        String coPlayUserType2;
        String coPlayBelongUserType2;
        String coPlayOperateUser2;
        String enterFrom;
        String tabName;
        String tabName2;
        String enterFrom2;
        String coPlayOperateUser3;
        String coPlayBelongUserType3;
        String coPlayUserType3;
        String privacyStatus3;
        String anchorId3;
        String roomId3;
        String watchType2;
        String region;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f1188c6).show();
            return;
        }
        Serializable serializable = sharePackage.getExtras().getSerializable("feed_live_share_params");
        if (serializable instanceof FeedLiveShareParams) {
            feedLiveShareParams = (FeedLiveShareParams) serializable;
        } else {
            feedLiveShareParams = null;
        }
        this.f = feedLiveShareParams;
        this.g = context;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "fast_video";
        if (!this.a.isCollected()) {
            eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
            String repostGroupId = this.a.getRepostGroupId();
            if (repostGroupId == null) {
                repostGroupId = this.a.getAid();
            }
            eventMapBuilderNewBuilder.appendParam("group_id", repostGroupId);
            String repostUserId = this.a.getRepostUserId();
            if (repostUserId == null) {
                repostUserId = this.a.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", repostUserId);
            eventMapBuilderNewBuilder.appendParam("enter_method", LIZ(sharePackage));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C1093580eSH.LIZIZ.LJFF().LJ(this.a, "detail"));
            eventMapBuilderNewBuilder.appendParam("folder_id", this.a.getFolderId());
            eventMapBuilderNewBuilder.appendParam("aweme_type", this.a.getAwemeType());
            if (this.a.isStory()) {
                if (this.a.getAwemeType() != 0) {
                    str2 = "fast_photo";
                }
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("fast_type", str2);
            String str3 = "0";
            if (!this.a.isStory()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_story", str);
            if (C21629519e6.LJJJZ(this.a)) {
                str3 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_new_story", str3);
            eventMapBuilderNewBuilder.appendParam("is_reposted", this.a.isInnerForwardAweme() ? 1 : 0);
            User author = this.a.getAuthor();
            if (author != null) {
                numValueOf2 = Integer.valueOf(author.getFollowStatus());
            } else {
                numValueOf2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf2);
            eventMapBuilderNewBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(this.g, this.b, this.a));
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            Aweme aweme = this.a;
            String str4 = this.b;
            if (aweme != null && CommonAdDataBaseUtils.LJJJJJL(str4)) {
                eventMapBuilderNewBuilder.appendParam("search_id", C877410YNk.LJIIIIZZ(aweme));
            }
            String string = sharePackage.getExtras().getString("share_panel_type", "type_common");
            if (Intrinsics.areEqual(this.b, "landscape_mode") || Intrinsics.areEqual(string, "type_landscape")) {
                eventMapBuilderNewBuilder.appendParam("is_landscape_first", String.valueOf(this.c));
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
            }
            if (this.a.isInnerForwardAweme()) {
                eventMapBuilderNewBuilder.appendParam("repost_from_group_id", this.a.getAid());
                eventMapBuilderNewBuilder.appendParam("repost_from_user_id", this.a.getAuthorUid());
            }
            if (Intrinsics.areEqual("homepage_country", this.b) && this.a.getAuthor() != null) {
                if (this.a.getAuthor() == null) {
                    region = "";
                } else {
                    User author2 = this.a.getAuthor();
                    Intrinsics.checkNotNull(author2);
                    region = author2.getRegion();
                }
                eventMapBuilderNewBuilder.appendParam("country_name", region);
            }
            if (Intrinsics.areEqual(this.b, "homepage_learn")) {
                eventMapBuilderNewBuilder.appendParam("is_interest_suggested", this.a.isUserInterestedTag ? 1 : 0);
            }
            if (C1992607kX.LIZIZ().LIZJ(this.a.getAid())) {
                eventMapBuilderNewBuilder.appendParam("previous_page", "push");
                eventMapBuilderNewBuilder.appendParam("o_url", C1992607kX.LIZIZ().LIZ());
            }
            FeedLiveShareParams feedLiveShareParams2 = this.f;
            if (feedLiveShareParams2 != null) {
                if (!TextUtils.isEmpty(feedLiveShareParams2.getWatchType())) {
                    FeedLiveShareParams feedLiveShareParams3 = this.f;
                    if (feedLiveShareParams3 != null) {
                        watchType2 = feedLiveShareParams3.getWatchType();
                    } else {
                        watchType2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("watch_type", watchType2);
                }
                FeedLiveShareParams feedLiveShareParams4 = this.f;
                if (feedLiveShareParams4 != null) {
                    roomId2 = feedLiveShareParams4.getRoomId();
                } else {
                    roomId2 = null;
                }
                if (!TextUtils.isEmpty(roomId2)) {
                    FeedLiveShareParams feedLiveShareParams5 = this.f;
                    if (feedLiveShareParams5 != null) {
                        roomId3 = feedLiveShareParams5.getRoomId();
                    } else {
                        roomId3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("co_play_room_id", roomId3);
                }
                FeedLiveShareParams feedLiveShareParams6 = this.f;
                if (feedLiveShareParams6 != null) {
                    anchorId2 = feedLiveShareParams6.getAnchorId();
                } else {
                    anchorId2 = null;
                }
                if (!TextUtils.isEmpty(anchorId2)) {
                    FeedLiveShareParams feedLiveShareParams7 = this.f;
                    if (feedLiveShareParams7 != null) {
                        anchorId3 = feedLiveShareParams7.getAnchorId();
                    } else {
                        anchorId3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("co_play_anchor_id", anchorId3);
                }
                FeedLiveShareParams feedLiveShareParams8 = this.f;
                if (feedLiveShareParams8 != null) {
                    privacyStatus2 = feedLiveShareParams8.getPrivacyStatus();
                } else {
                    privacyStatus2 = null;
                }
                if (!TextUtils.isEmpty(privacyStatus2)) {
                    FeedLiveShareParams feedLiveShareParams9 = this.f;
                    if (feedLiveShareParams9 != null) {
                        privacyStatus3 = feedLiveShareParams9.getPrivacyStatus();
                    } else {
                        privacyStatus3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("co_play_privacy_status", privacyStatus3);
                }
                FeedLiveShareParams feedLiveShareParams10 = this.f;
                if (feedLiveShareParams10 != null) {
                    coPlayUserType2 = feedLiveShareParams10.getCoPlayUserType();
                } else {
                    coPlayUserType2 = null;
                }
                if (!TextUtils.isEmpty(coPlayUserType2)) {
                    FeedLiveShareParams feedLiveShareParams11 = this.f;
                    if (feedLiveShareParams11 != null) {
                        coPlayUserType3 = feedLiveShareParams11.getCoPlayUserType();
                    } else {
                        coPlayUserType3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("co_play_user_type", coPlayUserType3);
                }
                FeedLiveShareParams feedLiveShareParams12 = this.f;
                if (feedLiveShareParams12 != null) {
                    coPlayBelongUserType2 = feedLiveShareParams12.getCoPlayBelongUserType();
                } else {
                    coPlayBelongUserType2 = null;
                }
                if (!TextUtils.isEmpty(coPlayBelongUserType2)) {
                    FeedLiveShareParams feedLiveShareParams13 = this.f;
                    if (feedLiveShareParams13 != null) {
                        coPlayBelongUserType3 = feedLiveShareParams13.getCoPlayBelongUserType();
                    } else {
                        coPlayBelongUserType3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", coPlayBelongUserType3);
                }
                FeedLiveShareParams feedLiveShareParams14 = this.f;
                if (feedLiveShareParams14 != null) {
                    coPlayOperateUser2 = feedLiveShareParams14.getCoPlayOperateUser();
                } else {
                    coPlayOperateUser2 = null;
                }
                if (!TextUtils.isEmpty(coPlayOperateUser2)) {
                    FeedLiveShareParams feedLiveShareParams15 = this.f;
                    if (feedLiveShareParams15 != null) {
                        coPlayOperateUser3 = feedLiveShareParams15.getCoPlayOperateUser();
                    } else {
                        coPlayOperateUser3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("co_play_operate_user", coPlayOperateUser3);
                }
                FeedLiveShareParams feedLiveShareParams16 = this.f;
                if (feedLiveShareParams16 != null) {
                    enterFrom = feedLiveShareParams16.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                if (!TextUtils.isEmpty(enterFrom)) {
                    FeedLiveShareParams feedLiveShareParams17 = this.f;
                    if (feedLiveShareParams17 != null) {
                        enterFrom2 = feedLiveShareParams17.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom2);
                }
                FeedLiveShareParams feedLiveShareParams18 = this.f;
                if (feedLiveShareParams18 != null) {
                    tabName = feedLiveShareParams18.getTabName();
                } else {
                    tabName = null;
                }
                if (!TextUtils.isEmpty(tabName)) {
                    FeedLiveShareParams feedLiveShareParams19 = this.f;
                    if (feedLiveShareParams19 != null) {
                        tabName2 = feedLiveShareParams19.getTabName();
                    } else {
                        tabName2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("tab_name", tabName2);
                }
            }
            if (!TextUtils.isEmpty(sharePackage.getExtras().getString("from_page"))) {
                eventMapBuilderNewBuilder.appendParam("from_page", sharePackage.getExtras().getString("from_page"));
            }
            if (CommonAdDataBaseUtils.LJJJJJL(this.b)) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1028470clG.LIZ(eventMapBuilderNewBuilder, this.a, "favourite_video", this.b, true);
            }
            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
            if (iPoiMobServiceLJJIJIL != null) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                iPoiMobServiceLJJIJIL.LJIJJ(eventMapBuilderNewBuilder, this.a);
            }
            HashMap<? extends String, ? extends String> map = new HashMap<>();
            C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
            InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(AhaUtil.Companion.activity().LIZIZ(), this.b, this.a.getAid());
            c1067490dmC.getClass();
            C1068800doJ.LJIIIIZZ(map, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ));
            eventMapBuilderNewBuilder.appendParam(map);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C03CW(this.a, this.b));
            if (C16EO.LJJJJIZL(this.b)) {
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.a)));
                TrackerAttributionWrapper.LJI("favourite_video", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), listListOf, "com.ss.android.ugc.aweme.share.improve.action.CollectAction", "com.ss.android.ugc.aweme.share.improve.action.CollectAction", "sendFavouriteEvent", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
            } else {
                TrackerAttributionWrapper.LJFF("favourite_video", eventMapBuilderNewBuilder.builder(), listListOf, "com.ss.android.ugc.aweme.share.improve.action.CollectAction", "com.ss.android.ugc.aweme.share.improve.action.CollectAction", "sendFavouriteEvent", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V");
            }
            Feed0VVManagerUtils.LIZLLL(PAGE.SHARE);
        } else {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", this.b);
            String repostGroupId2 = this.a.getRepostGroupId();
            if (repostGroupId2 == null) {
                repostGroupId2 = this.a.getAid();
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", repostGroupId2);
            String repostUserId2 = this.a.getRepostUserId();
            if (repostUserId2 == null) {
                repostUserId2 = this.a.getAuthorUid();
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", repostUserId2);
            eventMapBuilderNewBuilder2.appendParam("enter_method", LIZ(sharePackage));
            eventMapBuilderNewBuilder2.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.a)));
            eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) C1093580eSH.LIZIZ.LJFF().LJ(this.a, "detail"));
            eventMapBuilderNewBuilder2.appendParam("folder_id", this.a.getFolderId());
            eventMapBuilderNewBuilder2.appendParam("aweme_type", this.a.getAwemeType());
            if (this.a.isStory()) {
                if (this.a.getAwemeType() != 0) {
                    str2 = "fast_photo";
                }
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("fast_type", str2);
            eventMapBuilderNewBuilder2.appendParam("is_reposted", this.a.isInnerForwardAweme() ? 1 : 0);
            FeedLiveShareParams feedLiveShareParams20 = this.f;
            if (feedLiveShareParams20 != null) {
                watchType = feedLiveShareParams20.getWatchType();
            } else {
                watchType = null;
            }
            eventMapBuilderNewBuilder2.appendParam("watch_type", watchType);
            eventMapBuilderNewBuilder2.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(this.g, this.b, this.a));
            FeedLiveShareParams feedLiveShareParams21 = this.f;
            if (feedLiveShareParams21 != null) {
                roomId = feedLiveShareParams21.getRoomId();
            } else {
                roomId = null;
            }
            eventMapBuilderNewBuilder2.appendParam("co_play_room_id", roomId);
            FeedLiveShareParams feedLiveShareParams22 = this.f;
            if (feedLiveShareParams22 != null) {
                anchorId = feedLiveShareParams22.getAnchorId();
            } else {
                anchorId = null;
            }
            eventMapBuilderNewBuilder2.appendParam("co_play_anchor_id", anchorId);
            FeedLiveShareParams feedLiveShareParams23 = this.f;
            if (feedLiveShareParams23 != null) {
                privacyStatus = feedLiveShareParams23.getPrivacyStatus();
            } else {
                privacyStatus = null;
            }
            eventMapBuilderNewBuilder2.appendParam("co_play_privacy_status", privacyStatus);
            FeedLiveShareParams feedLiveShareParams24 = this.f;
            if (feedLiveShareParams24 != null) {
                coPlayUserType = feedLiveShareParams24.getCoPlayUserType();
            } else {
                coPlayUserType = null;
            }
            eventMapBuilderNewBuilder2.appendParam("co_play_user_type", coPlayUserType);
            FeedLiveShareParams feedLiveShareParams25 = this.f;
            if (feedLiveShareParams25 != null) {
                coPlayBelongUserType = feedLiveShareParams25.getCoPlayBelongUserType();
            } else {
                coPlayBelongUserType = null;
            }
            eventMapBuilderNewBuilder2.appendParam("co_play_belong_user_type", coPlayBelongUserType);
            FeedLiveShareParams feedLiveShareParams26 = this.f;
            if (feedLiveShareParams26 != null) {
                coPlayOperateUser = feedLiveShareParams26.getCoPlayOperateUser();
            } else {
                coPlayOperateUser = null;
            }
            eventMapBuilderNewBuilder2.appendParam("co_play_operate_user", coPlayOperateUser);
            User author3 = this.a.getAuthor();
            if (author3 != null) {
                numValueOf = Integer.valueOf(author3.getFollowStatus());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder2.appendParam("relation_tag", numValueOf);
            String string2 = sharePackage.getExtras().getString("share_panel_type", "type_common");
            if (Intrinsics.areEqual(this.b, "landscape_mode") || Intrinsics.areEqual(string2, "type_landscape")) {
                eventMapBuilderNewBuilder2.appendParam("is_landscape_first", String.valueOf(this.c));
                eventMapBuilderNewBuilder2.appendParam("is_landscape_status", ProfileManager.VERSION);
            }
            if (this.a.isInnerForwardAweme()) {
                eventMapBuilderNewBuilder2.appendParam("repost_from_group_id", this.a.getAid());
                eventMapBuilderNewBuilder2.appendParam("repost_from_user_id", this.a.getAuthorUid());
            }
            if (!TextUtils.isEmpty(sharePackage.getExtras().getString("from_page"))) {
                eventMapBuilderNewBuilder2.appendParam("from_page", sharePackage.getExtras().getString("from_page"));
            }
            if (CommonAdDataBaseUtils.LJJJJJL(this.b)) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                C1028470clG.LIZ(eventMapBuilderNewBuilder2, this.a, "cancel_favourite_video", this.b, true);
            }
            HashMap<? extends String, ? extends String> map2 = new HashMap<>();
            C1067490dmC c1067490dmC2 = InterfaceC1067480dmB.h1;
            InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ2 = C1079320e5H.LIZIZ(AhaUtil.Companion.activity().LIZIZ(), this.b, this.a.getAid());
            c1067490dmC2.getClass();
            C1068800doJ.LJIIIIZZ(map2, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ2));
            eventMapBuilderNewBuilder2.appendParam(map2);
            IPoiMobService iPoiMobServiceLJJIJIL2 = PoiMobServiceImpl.LJJIJIL();
            if (iPoiMobServiceLJJIJIL2 != null) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                iPoiMobServiceLJJIJIL2.LJIJJ(eventMapBuilderNewBuilder2, this.a);
            }
            TrackerAttributionWrapper.LJFF("cancel_favourite_video", eventMapBuilderNewBuilder2.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C03CW(this.a, this.b)), "com.ss.android.ugc.aweme.share.improve.action.CollectAction", "com.ss.android.ugc.aweme.share.improve.action.CollectAction", "sendFavouriteEvent", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V");
        }
        if (CommonAdDataBaseUtils.LJJIL(this.a)) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f110288).show();
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String aid = this.a.getAid();
            Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
            String str5 = this.b;
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aid);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(activityLIZIZ, str5, "click_favorite_video", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0eFO
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LIZJ();
                }
            });
            return;
        }
        LIZJ();
    }

    public C1085570eFM(int i, Aweme aweme, SharePackage sharePackage, String enterFrom) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = aweme;
        this.b = enterFrom;
        this.c = i;
        this.d = sharePackage;
    }
}
