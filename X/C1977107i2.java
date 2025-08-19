package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.ugc.aweme.CoCreatorStruct;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.07i2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1977107i2 {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final FeedParam LIZJ;
    public CoCreatorStruct LIZLLL;

    @Subscribe
    public final void onFollowEvent(FollowStatus followStatus) {
        String str;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        CoCreatorStruct coCreatorStruct = this.LIZLLL;
        if (coCreatorStruct != null) {
            str = coCreatorStruct.uid;
        } else {
            str = null;
        }
        if (!TextUtils.equals(str, followStatus.getUserId())) {
            return;
        }
        if (followStatus.isFollowSuccess()) {
            CoCreatorStruct coCreatorStruct2 = this.LIZLLL;
            if (coCreatorStruct2 != null) {
                coCreatorStruct2.followStatus = followStatus.getFollowStatus();
            }
            Integer numValueOf = Integer.valueOf(followStatus.getFollowStatus());
            if (numValueOf != null && numValueOf.intValue() != 1) {
                numValueOf.intValue();
                return;
            }
            return;
        }
        DuxToast.showText(this.LIZ, R.string.network_unavailable);
    }

    public final void LIZ(final CoCreatorStruct coCreatorStruct) {
        String vsResultId;
        int type;
        String previousPage;
        String repostFromGroupId;
        String str;
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = this.LIZ;
        c562730LvQ.getClass();
        if (TextUtils.isEmpty(C562730LvQ.LIZ(context).getVsResultId())) {
            vsResultId = C16EO.LIZIZ(this.LIZIZ);
        } else {
            vsResultId = C562730LvQ.LIZ(this.LIZ).getVsResultId();
        }
        this.LIZIZ.getIsForcePlaced();
        FollowUserEvent followUserEvent = new FollowUserEvent();
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(this.LIZ, this.LIZJ.getEventType(), this.LIZIZ.getAid());
        c1067490dmC.getClass();
        followUserEvent.LJIJJ(C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), new String[0]);
        String scene = this.LIZJ.getScene();
        Intrinsics.checkNotNullExpressionValue(scene, "getScene(...)");
        if (!TextUtils.isEmpty(scene)) {
            followUserEvent.LJJJJI = scene;
        }
        if (C1667410tNo.LIZLLL(this.LIZIZ)) {
            followUserEvent.LJLJJLL = C1667410tNo.LIZIZ(this.LIZIZ);
            followUserEvent.LJLJJL = "trailer_prop_like";
        }
        if (!TextUtils.isEmpty(this.LIZJ.getScene())) {
            followUserEvent.LJJJJI = this.LIZJ.getScene();
        }
        if (!TextUtils.isEmpty(this.LIZJ.getSearchPage())) {
            followUserEvent.LIZLLL("search_page", this.LIZJ.getSearchPage());
        }
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        Aweme aweme = this.LIZIZ;
        if (aweme.fromNearbyBar != null && C2401111IsM.LIZIZ.LLILII(aweme)) {
            type = 31;
        } else if (this.LIZIZ.getRelationLabel() == null) {
            type = -1;
        } else {
            RelationDynamicLabel relationLabel = this.LIZIZ.getRelationLabel();
            Intrinsics.checkNotNull(relationLabel);
            type = relationLabel.getType();
        }
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration() > 0) {
            followUserEvent.LIZLLL("interact_video_progress", String.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
        }
        if (this.LIZIZ.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            followUserEvent.appendExtraParams(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, this.LIZIZ, this.LIZJ.getEventType()));
        }
        followUserEvent.LIZLLL("co_publish_author_id", C21618419cJ.LJFF(this.LIZIZ, this.LIZJ));
        followUserEvent.LIZJ = this.LIZJ.getEventType();
        if (TextUtils.isEmpty(this.LIZJ.getPreviousPage())) {
            previousPage = this.LIZJ.getEventType();
        } else {
            previousPage = this.LIZJ.getPreviousPage();
        }
        followUserEvent.LJJJJZI = previousPage;
        followUserEvent.LJJJLIIL = this.LIZJ.getPreviousPagePosition();
        followUserEvent.LJJLIIIJILLIZJL = this.LIZIZ.isForwardAweme() ? 1 : 0;
        String repostFromUserId = "";
        if (!this.LIZIZ.isForwardAweme()) {
            repostFromGroupId = "";
        } else {
            repostFromGroupId = this.LIZIZ.getRepostFromGroupId();
        }
        followUserEvent.LJJLIIIJJI = repostFromGroupId;
        if (this.LIZIZ.isForwardAweme()) {
            repostFromUserId = this.LIZIZ.getRepostFromUserId();
        }
        followUserEvent.LJJLIIIJJIZ = repostFromUserId;
        followUserEvent.LJJLI = null;
        followUserEvent.LJJJJIZL(this.LIZJ.getPageType(), this.LIZIZ);
        String str2 = coCreatorStruct.uid;
        followUserEvent.LJJJLL = str2;
        followUserEvent.LLFII = str2;
        followUserEvent.LJJIIZI = C16EO.LIZIZ(this.LIZIZ);
        followUserEvent.LJJIL = C562730LvQ.LIZ(this.LIZ).getSearchId();
        followUserEvent.LJJIZ = C562730LvQ.LIZ(this.LIZ).getVsEnterFrom();
        followUserEvent.LJJJ = C562730LvQ.LIZ(this.LIZ).getVsEntranceType();
        followUserEvent.LJJJI = C562730LvQ.LIZ(this.LIZ).getVsSessionId();
        followUserEvent.LJJJIL = vsResultId;
        followUserEvent.LJLJL = this.LIZJ.getFromGroupId();
        if (iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(this.LIZIZ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        followUserEvent.LJJJJLI = str;
        followUserEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(this.LIZIZ, TokenCert.Companion.with("bpea-nearby_base_list_frag_panel_follow_user_get_mob_distance_from_cache"));
        followUserEvent.LJLLI = iNearbyServiceLIZIZ.getCurrentCityCode();
        followUserEvent.LJLLLL = type;
        followUserEvent.appendExtraParams(C0YR2.LIZLLL(this.LIZIZ, "follow", this.LIZJ.getEnterFrom()));
        if (!TextUtils.isEmpty(null)) {
            followUserEvent.LIZLLL("from_page", null);
        }
        followUserEvent.appendExtraParams(CoCreatorUtils.LIZ(this.LIZIZ));
        followUserEvent.post();
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr(this) { // from class: X.07i3
            public final /* synthetic */ C1977107i2 b;

            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                if (exc != null) {
                    C819590Vyk.LJFF(this.b.LIZ, exc, R.string.__res_0x7f11316d);
                }
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                coCreatorStruct.followStatus = followStatus.getFollowStatus();
            }

            {
                this.b = this;
            }
        });
        int followFromPre = BaseListFragmentPanel.getFollowFromPre(this.LIZIZ, this.LIZJ, this.LIZ);
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(String.valueOf(coCreatorStruct.uid));
        c19358810hj.LIZIZ(coCreatorStruct.secUid);
        c19358810hj.LIZ.LIZJ = 1;
        c19358810hj.LIZ.LJI = this.LIZJ.getEventType();
        String aid = this.LIZIZ.getAid();
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LJII = aid;
        c19358710hi.LJIIJJI = coCreatorStruct.followerStatus;
        c19358710hi.LJ = followFromPre;
        int followFrom = BaseListFragmentPanel.getFollowFrom(this.LIZIZ, this.LIZJ, this.LIZ);
        C19358710hi c19358710hi2 = c19358810hj.LIZ;
        c19358710hi2.LIZLLL = followFrom;
        c19358710hi2.LJIILJJIL = followFromPre;
        c19358710hi2.LJIIJJI = coCreatorStruct.followerStatus;
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
    }

    public C1977107i2(Aweme aweme, FeedParam feedParam, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = feedParam;
    }
}
