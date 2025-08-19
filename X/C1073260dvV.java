package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.log.CommentScene;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchVsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.RoomData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.EnterPersonalDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073260dvV implements InterfaceC868510XvS, InterfaceC889160Ynf, InterfaceC2238708j8<C21629419e5>, InterfaceC1050370dKa, InterfaceC1049990dJy {
    public C866380Xs1 a;
    public AbstractC900410ZDw b;
    public C1093670eSQ c;
    public InterfaceC1052130dNQ d;
    public String e;
    public Aweme f;
    public boolean g;
    public String h = "";
    public int i = -1;
    public ItemMobParam j;

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void FD() {
    }

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void J61(Map map) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZIZ(Aweme aweme, List<String> list) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LIZJ() {
    }

    @Override // X.InterfaceC889160Ynf
    public final void LJFF(JSONObject jSONObject, Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJIILJJIL() {
    }

    @Override // X.InterfaceC868510XvS
    public final /* synthetic */ void LJIILL(View view, View view2, Aweme aweme, TextExtraStruct textExtraStruct, Map map) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIFFI(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIZI(Aweme aweme) {
    }

    @Override // X.InterfaceC868510XvS
    public final void LJJIJ(Aweme aweme, View view) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJIIJI(Aweme aweme, User user, Comment comment, Map map) {
    }

    @Override // X.InterfaceC868510XvS
    public final AbstractC1023460cdB LJJIJIIJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final /* synthetic */ void LJJIJL(Aweme aweme, Comment comment, String str, Map map, View view) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJJJI(String str, String str2) {
    }

    @Override // X.InterfaceC1049990dJy
    public final /* synthetic */ void RN0() {
    }

    @Override // X.InterfaceC1049990dJy
    public final void Sl0(Map<String, Boolean> map, String str, CommentDeleteData commentDeleteData, Boolean bool) {
    }

    @Override // X.InterfaceC868510XvS
    public final /* synthetic */ AbstractC1023460cdB getModel() {
        return null;
    }

    @Override // X.InterfaceC2238708j8
    public void onInternalEvent(C21629419e5 c21629419e5) {
    }

    @Override // X.InterfaceC1049990dJy
    public final void p90(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.InterfaceC1050370dKa
    public final void yz(CommentDiggResponse commentDiggResponse) {
        String aid;
        String cid = commentDiggResponse.getCid();
        if (cid != null) {
            C866380Xs1 c866380Xs1 = this.a;
            if (c866380Xs1 != null) {
                Aweme aweme = this.f;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                c866380Xs1.LJ(-1, aid, null, cid);
            }
            LJIIIZ(cid, true);
        }
    }

    @Override // X.InterfaceC1050370dKa
    public final void p6(Exception exc, String str) {
        LJIIIZ(str, false);
    }

    @Override // X.InterfaceC1049990dJy
    public final void GI(String cid, CommentGuideInfo commentGuideInfo) {
        String aid;
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.g = true;
        C866380Xs1 c866380Xs1 = this.a;
        if (c866380Xs1 != null) {
            Aweme aweme = this.f;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            c866380Xs1.LIZLLL(aid, cid);
        }
        Aweme aweme2 = this.f;
        if (aweme2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cid", cid);
            EventBusWrapper.post(new C889680YoV(aweme2.getAid(), "comment_delete", this.h, new JSONObject(linkedHashMap)));
        }
    }

    public final void LIZ(AbstractC900410ZDw abstractC900410ZDw, C866380Xs1 c866380Xs1) {
        FragmentActivity activity;
        this.b = abstractC900410ZDw;
        this.a = c866380Xs1;
        C1093670eSQ c1093670eSQ = new C1093670eSQ(this.h, this.i, this);
        AbstractC900410ZDw abstractC900410ZDw2 = this.b;
        if (abstractC900410ZDw2 != null) {
            activity = abstractC900410ZDw2.getActivity();
        } else {
            activity = null;
        }
        c1093670eSQ.LIZIZ(activity, this.b);
        c1093670eSQ.LJFF();
        this.c = c1093670eSQ;
    }

    @Override // X.InterfaceC889160Ynf
    public final void LJII(JSONObject jSONObject, Aweme aweme) {
        AbstractC900410ZDw abstractC900410ZDw;
        FragmentActivity activity;
        String strOptString;
        if (aweme != null && this.c != null && (abstractC900410ZDw = this.b) != null && (activity = abstractC900410ZDw.getActivity()) != null) {
            C1068920doV c1068920doV = new C1068920doV();
            c1068920doV.LIZ.LJIIIIZZ = "time_line";
            if (jSONObject == null || (strOptString = jSONObject.optString("rank")) == null) {
                strOptString = "";
            }
            C1093680eSR c1093680eSR = c1068920doV.LIZ;
            c1093680eSR.LIZIZ = strOptString;
            c1093680eSR.getClass();
            C1093680eSR c1093680eSR2 = c1068920doV.LIZ;
            C1093670eSQ c1093670eSQ = this.c;
            if (c1093670eSQ != null) {
                c1093670eSQ.LJIIJ(activity, aweme, c1093680eSR2);
            }
        }
    }

    public final void LJIIIZ(String str, boolean z) {
        String str2;
        int i;
        Aweme aweme = this.f;
        if (aweme != null) {
            boolean zAreEqual = Intrinsics.areEqual(ProfileManager.VERSION, this.e);
            if (zAreEqual) {
                str2 = "comment_digg";
            } else {
                str2 = "comment_digg_cancel";
            }
            if (zAreEqual == z) {
                i = 1;
            } else {
                i = 0;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("cid", str);
            linkedHashMap.put("is_digged", Integer.valueOf(i));
            EventBusWrapper.post(new C889680YoV(aweme.getAid(), str2, this.h, new JSONObject(linkedHashMap)));
        }
    }

    public final void LJ(Aweme aweme, User user, String enterMethod) {
        String uid;
        String str;
        String aid;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EnterPersonalDetailMobEvent enterPersonalDetailMobEvent = new EnterPersonalDetailMobEvent(this.j);
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        enterPersonalDetailMobEvent.LJJI("to_user_id", uid);
        ItemMobParam itemMobParam = this.j;
        if (itemMobParam != null) {
            str = itemMobParam.LJIILLIIL;
        } else {
            str = null;
        }
        enterPersonalDetailMobEvent.LJJLIIIJL(str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        enterPersonalDetailMobEvent.LJJIJIL(aid);
        if (user != null) {
            uid2 = user.getUid();
        }
        enterPersonalDetailMobEvent.LJJIFFI(uid2);
        enterPersonalDetailMobEvent.LJJJLZIJ(enterMethod);
        enterPersonalDetailMobEvent.post();
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIIL(Aweme aweme, View view, View view2) {
        AbstractC900410ZDw abstractC900410ZDw;
        FragmentActivity activity;
        if (aweme != null && this.c != null && (abstractC900410ZDw = this.b) != null && (activity = abstractC900410ZDw.getActivity()) != null) {
            C1068920doV c1068920doV = new C1068920doV();
            C1093680eSR c1093680eSR = c1068920doV.LIZ;
            c1093680eSR.LJIIIIZZ = "time_line";
            c1093680eSR.getClass();
            C1093680eSR c1093680eSR2 = c1068920doV.LIZ;
            C1093670eSQ c1093670eSQ = this.c;
            if (c1093670eSQ != null) {
                c1093670eSQ.LJIIJ(activity, aweme, c1093680eSR2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJZLJL(Aweme aweme, Comment comment, int i) {
        AbstractC900410ZDw abstractC900410ZDw;
        Context context;
        boolean z;
        String str;
        FragmentActivity activity;
        C866380Xs1 c866380Xs1 = this.a;
        if ((c866380Xs1 == null || (context = c866380Xs1.getContext()) == null) && ((abstractC900410ZDw = this.b) == null || (context = abstractC900410ZDw.getContext()) == null)) {
            return;
        }
        this.f = aweme;
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
            return;
        }
        if (aweme != null && comment != null) {
            if (comment.getUserDigged() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            this.e = str;
            if (this.d == null) {
                CommentDiggPresenter commentDiggPresenterLLLILZLLLI = CommentServiceImpl.LLLL().LLLILZLLLI();
                this.d = commentDiggPresenterLLLILZLLLI;
                if (commentDiggPresenterLLLILZLLLI != null) {
                    commentDiggPresenterLLLILZLLLI.LJJ(this);
                }
            }
            InterfaceC1052130dNQ interfaceC1052130dNQ = this.d;
            if (interfaceC1052130dNQ != null) {
                C1041440d6B c1041440d6B = new C1041440d6B();
                c1041440d6B.LIZIZ = comment.getCid();
                c1041440d6B.LIZLLL = comment.getAwemeId();
                c1041440d6B.LJFF = this.e;
                c1041440d6B.LIZ = this.h;
                c1041440d6B.LJII = aweme.isAwemeFromXiGua() ? 1 : 0;
                c1041440d6B.LJIIIIZZ = C1044620dBJ.LJIIJJI(comment);
                interfaceC1052130dNQ.LJIJ(new C1050350dKY(c1041440d6B));
            }
            AbstractC900410ZDw abstractC900410ZDw2 = this.b;
            if (abstractC900410ZDw2 != null && (activity = abstractC900410ZDw2.getActivity()) != null) {
                CommentServiceImpl.LLLL().LJZL(activity, comment, z);
            }
            if (TextUtils.equals(ProfileManager.VERSION, this.e)) {
                FollowStatisticsServiceImpl.LJJI().LIZLLL(aweme, comment, this.h, i);
            } else {
                CommentServiceImpl.LLLL().LLILZ(this.h, aweme, comment, null, null);
            }
        }
    }

    @Override // X.InterfaceC889160Ynf
    public final void LJIIIIZZ(Aweme aweme, Comment comment, int i, boolean z) {
        LJJIIJZLJL(aweme, comment, i);
    }

    @Override // X.InterfaceC868510XvS
    public final void LJIILIIL(View view, View view2, Aweme aweme, User user) {
        String uid;
        String secUid;
        String requestId;
        if (aweme == null || view2 == null) {
            return;
        }
        String strO2 = null;
        if (user != null) {
            String uid2 = user.getUid();
            boolean z = false;
            int i = 1;
            if (uid2 != null && uid2.length() != 0) {
                LJ(aweme, user, "click_name");
                Context context = view2.getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://user/profile/");
                String requestId2 = "";
                if (user == null || (uid = user.getUid()) == null) {
                    uid = "";
                }
                sb.append(uid);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, StringBuilderCache.release(sb));
                smartRouteBuildRoute.withParam("enter_from", this.h);
                if (user == null || (secUid = user.getSecUid()) == null) {
                    secUid = "";
                }
                smartRouteBuildRoute.withParam("sec_user_id", secUid);
                String requestId3 = aweme.getRequestId();
                if (requestId3 != null && requestId3.length() != 0) {
                    requestId2 = aweme.getRequestId();
                } else if (user != null && (requestId = user.getRequestId()) != null) {
                    requestId2 = requestId;
                }
                smartRouteBuildRoute.withParam("enter_from_request_id", requestId2);
                smartRouteBuildRoute.withParam("event_map_json", ProfileMobEvent.LIZIZ(aweme, this.h));
                User author = aweme.getAuthor();
                if (author != null && author.getFollowStatus() == 0) {
                    z = true;
                }
                if (z && Intrinsics.areEqual("homepage_follow", this.h)) {
                    smartRouteBuildRoute.withParam("extra_previous_page_position", "content_card_button");
                } else {
                    smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
                }
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    Boolean isMixUser = author2.getIsMixUser();
                    Intrinsics.checkNotNullExpressionValue(isMixUser, "getIsMixUser(...)");
                    if (!isMixUser.booleanValue()) {
                        i = 2;
                    }
                    smartRouteBuildRoute.withParam("is_mix_user", i);
                }
                if (C1975207hj.LIZ(aweme)) {
                    AbstractC900410ZDw abstractC900410ZDw = this.b;
                    if (abstractC900410ZDw != null) {
                        strO2 = abstractC900410ZDw.o2();
                    }
                    if (Intrinsics.areEqual(strO2, "general_search")) {
                        smartRouteBuildRoute.withParam("source_aid", aweme.getAid());
                    }
                }
                smartRouteBuildRoute.withParam("previous_page", this.h);
                smartRouteBuildRoute.open();
            }
        }
    }

    @Override // X.InterfaceC868510XvS
    public final void LJI(View view, View view2, Aweme aweme, User user) {
        String uid;
        String uid2;
        String secUid;
        FragmentActivity activity;
        String aid;
        Map<String, String> map;
        RoomData roomDataStruct;
        long j;
        int i;
        String id;
        if (aweme == null || view2 == null) {
            return;
        }
        LJ(aweme, user, "click_head");
        int i2 = 2;
        String strO2 = null;
        FragmentActivity activity2 = null;
        str = null;
        String str = null;
        boolean z = false;
        if (SearchVsHelper.LIZIZ(user)) {
            if (user != null && (roomDataStruct = user.getRoomDataStruct()) != null) {
                int stage = roomDataStruct.getStage();
                try {
                    id = roomDataStruct.getId();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.pre.top19", "oavcl", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (id != null && id.length() != 0) {
                    j = Long.parseLong(id);
                } else {
                    j = -1;
                }
                if (stage != 0) {
                    if (stage != 1) {
                        if (stage != 2) {
                            i = 16;
                        } else {
                            i = 15;
                        }
                    } else {
                        i = 14;
                    }
                    AbstractC900410ZDw abstractC900410ZDw = this.b;
                    if (abstractC900410ZDw != null) {
                        activity2 = abstractC900410ZDw.getActivity();
                    }
                    SearchVsHelper.LIZ(activity2, Long.valueOf(j), Integer.valueOf(i), this.h);
                    return;
                }
                return;
            }
            return;
        }
        if (C877450YNo.LJIIIZ(user)) {
            AbstractC900410ZDw abstractC900410ZDw2 = this.b;
            if (abstractC900410ZDw2 != null && (activity = abstractC900410ZDw2.getActivity()) != null) {
                Bundle bundle = new Bundle();
                TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(activity);
                if (topicDetailViewModelLIZ != null && (map = topicDetailViewModelLIZ.e) != null) {
                    str = (String) ((HashMap) map).get(aweme.getAid());
                }
                bundle.putString("search_id", str);
                C0Y5X.LIZ.getClass();
                bundle.putString("search_type", C0YEU.LIZ(3));
                if (aweme.isLive()) {
                    aid = aweme.getGroupId();
                } else {
                    aid = aweme.getAid();
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("search_id", C1176270gbe.LIZLLL());
                    jSONObject.put("search_result_id", aid);
                    bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.top6.pre.top19", "oavcl", "org/json/JSONException", ProfileManager.VERSION);
                }
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU = C620150ODy.LIZ;
                C923160a1P c923160a1P = new C923160a1P(activity, aweme);
                String str2 = this.h;
                AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                abstractC922680a0d.LJ = str2;
                abstractC922680a0d.LJFF = "video_head";
                abstractC922680a0d.LJII = bundle;
                c923160a1P.LIZ(EntranceTag.TAG_SEARCH_MIX_HEADER);
                c937470aOU.LIZJ(c923160a1P);
                return;
            }
            return;
        }
        if (user != null && (uid = user.getUid()) != null && uid.length() != 0) {
            Context context = view2.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://user/profile/");
            String str3 = "";
            if (user == null || (uid2 = user.getUid()) == null) {
                uid2 = "";
            }
            sb.append(uid2);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, StringBuilderCache.release(sb));
            smartRouteBuildRoute.withParam("enter_from", this.h);
            if (user != null && (secUid = user.getSecUid()) != null) {
                str3 = secUid;
            }
            smartRouteBuildRoute.withParam("sec_user_id", str3);
            smartRouteBuildRoute.withParam("enter_from_request_id", aweme.getRequestId());
            smartRouteBuildRoute.withParam("event_map_json", ProfileMobEvent.LIZIZ(aweme, this.h));
            User author = aweme.getAuthor();
            if (author != null) {
                Boolean isMixUser = author.getIsMixUser();
                Intrinsics.checkNotNullExpressionValue(isMixUser, "getIsMixUser(...)");
                if (isMixUser.booleanValue()) {
                    i2 = 1;
                }
                smartRouteBuildRoute.withParam("is_mix_user", i2);
            }
            User author2 = aweme.getAuthor();
            if (author2 != null && author2.getFollowStatus() == 0) {
                z = true;
            }
            if (z && Intrinsics.areEqual("homepage_follow", this.h)) {
                smartRouteBuildRoute.withParam("extra_previous_page_position", "content_card_button");
            } else {
                smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
            }
            if (C1975207hj.LIZ(aweme)) {
                AbstractC900410ZDw abstractC900410ZDw3 = this.b;
                if (abstractC900410ZDw3 != null) {
                    strO2 = abstractC900410ZDw3.o2();
                }
                if (Intrinsics.areEqual(strO2, "general_search")) {
                    smartRouteBuildRoute.withParam("source_aid", aweme.getAid());
                }
            }
            smartRouteBuildRoute.withParam("previous_page", this.h);
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LIZLLL(Aweme aweme, List<? extends User> list, Comment comment, String str, Map<String, Object> map) {
        AbstractC900410ZDw abstractC900410ZDw;
        Context context;
        FragmentActivity activity;
        if (aweme == null) {
            return;
        }
        C866380Xs1 c866380Xs1 = this.a;
        String str2 = null;
        if ((c866380Xs1 == null || (context = c866380Xs1.getContext()) == null) && ((abstractC900410ZDw = this.b) == null || (context = abstractC900410ZDw.getContext()) == null)) {
            return;
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            CommentScene.LIZJ().LIZIZ("FeedCommentPresenter is user agree privacy policy", C1053000dOp.LIZIZ(this.h, aweme.getAid()));
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(context);
            return;
        }
        if (C10W6.LJIIIZ()) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f111364).show();
            return;
        }
        AbstractC900410ZDw abstractC900410ZDw2 = this.b;
        if (abstractC900410ZDw2 != null && (activity = abstractC900410ZDw2.getActivity()) != null) {
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), this.h, this.i, CommentListScene.SEARCH);
            videoCommentPageParam.setExtra(map);
            ItemMobParam itemMobParam = this.j;
            if (itemMobParam != null) {
                str2 = itemMobParam.LJIILIIL;
            }
            videoCommentPageParam.setSearchParams(str2);
            videoCommentPageParam.setEnableComment(true);
            videoCommentPageParam.setForceOpenReply(true);
            videoCommentPageParam.setForceHideKeyboard(false);
            videoCommentPageParam.setShowReplyWithInsert(true);
            if (comment != null) {
                ArrayList arrayList = new ArrayList();
                String cid = comment.getCid();
                if (cid == null) {
                    cid = "";
                }
                arrayList.add(cid);
                FeedCommentDialogParam.LJ(videoCommentPageParam, arrayList);
            }
            FeedCommentDialogParam.LJI(aweme, videoCommentPageParam);
            CommentServiceImpl.LLLL().LJJJJ(activity, aweme, videoCommentPageParam);
        }
        if (C018Y.LIZ) {
            this.g = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout.a
    public final void LJJIIJ(View itemView, Aweme aweme, boolean z, String str, Map map) {
        FragmentActivity activity;
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (aweme == null) {
            return;
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            CommentScene.LIZJ().LIZIZ("FeedCommentPresenter is user agree privacy policy", C1053000dOp.LIZIZ(this.h, aweme.getAid()));
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iComplianceBusinessServiceBusinessService.showExitGuestModeDialog(context);
            return;
        }
        if (C10W6.LJIIIZ()) {
            DmtToast.makeNeutralToast(itemView.getContext(), R.string.__res_0x7f111364).show();
            return;
        }
        AbstractC900410ZDw abstractC900410ZDw = this.b;
        if (abstractC900410ZDw != null && (activity = abstractC900410ZDw.getActivity()) != null) {
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), this.h, this.i, CommentListScene.SEARCH);
            if (map != null) {
                videoCommentPageParam.setExtra(map);
            }
            if (!z && !this.g) {
                z2 = false;
            } else {
                z2 = true;
            }
            videoCommentPageParam.forceRefresh(z2);
            videoCommentPageParam.setEnterFullScreen(false);
            ItemMobParam itemMobParam = this.j;
            if (itemMobParam != null) {
                str2 = itemMobParam.LJIILIIL;
            } else {
                str2 = null;
            }
            videoCommentPageParam.setSearchParams(str2);
            videoCommentPageParam.setEnableComment(true);
            FeedCommentDialogParam.LJI(aweme, videoCommentPageParam);
            CommentServiceImpl.LLLL().LJJJJ(activity, aweme, videoCommentPageParam);
        }
        FollowStatisticsServiceImpl.LJJI().LJIIIZ(aweme, this.h);
        this.g = false;
    }
}
