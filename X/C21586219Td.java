package X;

import Y.ACListenerS81S0100000_44;
import Y.ARunnableS380S0100000_44;
import Y.AUListenerS227S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.DescCommonHelper;
import com.ss.android.ugc.aweme.feed.ui.GifImageSpanUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailBackupEvent;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.translation.ui.TranslationStatusView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.19Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21586219Td extends AbstractC21601019Yv {
    public int A;
    public SpannableStringBuilder B;
    public int C;
    public int D;
    public C1318760kJT E;
    public boolean F;
    public long G;
    public TextExtraStruct H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f4505J;
    public boolean K;
    public MentionTextView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public TranslationStatusView f4506t;
    public LinearLayout u;
    public C21615119bm v;
    public ViewGroup w;
    public C1070990drq x;
    public InterfaceC1564960qiZ y;
    public SpannableStringBuilder z;

    @Override // X.AbstractC21601019Yv
    public final void LIZIZ() {
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIJJI() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC21601019Yv
    public final boolean LJII() {
        return super.LJII();
    }

    public final String LJJ() {
        return LJJI(this.d);
    }

    public final boolean LJJIIJ() {
        String str = (String) this.h.get("video_from", "");
        Object obj = this.h.get("video_type");
        if (obj instanceof Integer) {
            ((Integer) obj).intValue();
        }
        return C21629219e3.LIZJ(str);
    }

    public final boolean LJJIIJZLJL() {
        String str = (String) this.h.get("video_from", "");
        Object obj = this.h.get("video_type");
        if (obj instanceof Integer) {
            ((Integer) obj).intValue();
        }
        Aweme aweme = this.d;
        if (C21629219e3.LIZJ(str) && aweme != null && aweme.isForwardAweme() && aweme.getForwardItem() != null) {
            return true;
        }
        return false;
    }

    public final boolean LJJIIZ() {
        if (C21586419Tf.LIZ().LIZ) {
            return C21586419Tf.LIZ().LIZLLL;
        }
        if (!IExternalService.Companion.getOrDefault().configService().avsettingsConfig().duetSupportChangeLayout()) {
            Aweme aweme = this.d;
            if (aweme != null && aweme.getVideoReplyStruct() != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean LJJIJIIJIL() {
        if (this.d.isAd() && !AwemeRawAdExtensions.LIZIZ(this.d).isDisableAdLink()) {
            if ((!TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(this.d).getWebUrl()) || AwemeRawAdExtensions.LIZIZ(this.d).isRightStyle()) && this.d.isCanPlay()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIILIIL() {
        if (this.f4505J != null && this.d != null) {
            Rect rect = new Rect();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid: ");
            sb.append(this.d.getAid());
            sb.append(" desc: ");
            sb.append(this.d.getDesc());
            sb.append(" real ui ");
            sb.append(this.f4505J.getGlobalVisibleRect(rect));
            sb.append(rect.toShortString());
            CrashlyticsWrapper.log("VideoDescView", StringBuilderCache.release(sb));
        }
    }

    public final void LJIJJ() {
        int i;
        if (this.d.getTextExtra() != null && this.d.getTextExtra().size() > 0) {
            for (TextExtraStruct textExtraStruct : this.d.getTextExtra()) {
                if (textExtraStruct != null) {
                    if (textExtraStruct.getStart() < 0) {
                        textExtraStruct.setStart(0);
                    }
                    if (textExtraStruct.getEnd() > this.d.getDesc().length()) {
                        textExtraStruct.setEnd(this.d.getDesc().length());
                    }
                }
            }
        }
        if (this.i != null) {
            if (!LJJIIJZLJL()) {
                if (C1975207hj.LIZ(this.d)) {
                    i = BalanceExecutionNormalLow.ID;
                } else {
                    i = 100;
                }
                this.r.setMaxSize(i);
            }
            this.r.setSpanSize(UnitUtils.sp2px(15.0d));
            MentionTextView mentionTextView = this.r;
            mentionTextView.setSpanColor(mentionTextView.getCurrentTextColor());
            this.r.setSpanStyle(1);
            this.r.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.19Vv
                @Override // X.InterfaceC1220540hl3
                public final void onClick(View view, TextExtraStruct textExtraStruct2) throws JSONException {
                    int i2;
                    String vsResultId;
                    String aid;
                    String authorUid;
                    String authorUid2;
                    String schema;
                    String str;
                    String vsResultId2;
                    C21586219Td c21586219Td = this.LIZ;
                    c21586219Td.getClass();
                    if (textExtraStruct2 != null) {
                        if (textExtraStruct2.getType() == 1) {
                            CommerceChallengeServiceImpl.LJJ().LJIJI(textExtraStruct2);
                            if (((ISearchService) ServiceManagerExt.LIZIZ(ISearchService.class)).LLLZL(null, textExtraStruct2)) {
                                str = "aweme://topic/detail";
                            } else {
                                str = "aweme://challenge/detail/";
                            }
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c21586219Td.i, str);
                            smartRouteBuildRoute.withParam("aweme_id", c21586219Td.d.getAid());
                            smartRouteBuildRoute.withParam("id", textExtraStruct2.getHashTagName());
                            smartRouteBuildRoute.withParam("extra_challenge_from", c21586219Td.e);
                            smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                            smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
                            smartRouteBuildRoute.open(10086);
                            C1318760kJT c1318760kJT = c21586219Td.h;
                            if (c1318760kJT != null) {
                                c1318760kJT.bl1(new C21629419e5(34, c21586219Td.d), "feed_internal_event");
                            }
                            MobClick mobClickObtain = MobClick.obtain();
                            mobClickObtain.setEventName("challenge_click");
                            mobClickObtain.setLabelName(c21586219Td.e);
                            mobClickObtain.setValue(c21586219Td.d.getAid());
                            mobClickObtain.setExtValueString(textExtraStruct2.getCid());
                            MobClickHelper.onEvent(mobClickObtain);
                            FeedRawAdLogServiceImpl.LJLLI().LJJJLL(c21586219Td.i, c21586219Td.d);
                            if (c21586219Td.d.getCommerceVideoAuthInfo() != null && c21586219Td.d.getCommerceVideoAuthInfo().getAdSource() == 1) {
                                FeedRawAdLogServiceImpl.LJLLI().LJIIJ(c21586219Td.i, c21586219Td.d, MiPushMessage.KEY_TOPIC);
                            }
                            String searchKeyword = C1994307ko.Yk1(c21586219Td.i).getSearchKeyword();
                            if (TextUtils.isEmpty(C1994307ko.Yk1(c21586219Td.i).getVsResultId())) {
                                vsResultId2 = C16EO.LIZIZ(c21586219Td.d);
                            } else {
                                vsResultId2 = C1994307ko.Yk1(c21586219Td.i).getVsResultId();
                            }
                            EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
                            enterTagDetailEvent.LIZJ = c21586219Td.e;
                            enterTagDetailEvent.LJJJJLL(c21586219Td.d);
                            enterTagDetailEvent.LJJLJLI = C1994307ko.Yk1(c21586219Td.i).getPreviousPage();
                            enterTagDetailEvent.LJJL = textExtraStruct2.getCid();
                            C21629519e6.LJJJJLI(c21586219Td.d);
                            enterTagDetailEvent.LJJJJIZL("click_in_video_name");
                            enterTagDetailEvent.LJJJJZ(C16EO.LJJIIZ(c21586219Td.g, c21586219Td.d));
                            enterTagDetailEvent.LJJLIIIJLJLI = searchKeyword;
                            enterTagDetailEvent.LJJIL = C1994307ko.Yk1(c21586219Td.i).getSearchId();
                            enterTagDetailEvent.LJJIZ = C1994307ko.Yk1(c21586219Td.i).getVsEnterFrom();
                            enterTagDetailEvent.LJJJ = C1994307ko.Yk1(c21586219Td.i).getVsEntranceType();
                            enterTagDetailEvent.LJJJI = C1994307ko.Yk1(c21586219Td.i).getVsSessionId();
                            enterTagDetailEvent.LJJJIL = vsResultId2;
                            enterTagDetailEvent.LJJZ = C1994307ko.Yk1(c21586219Td.i).getFromGroupId();
                            enterTagDetailEvent.appendExtraParams(C0YR2.LIZLLL(c21586219Td.d, "enter_tag_detail", c21586219Td.e));
                            enterTagDetailEvent.post();
                            return;
                        }
                        if (c21586219Td.LJJIIZ() && textExtraStruct2.getType() == 0 && !TextUtils.isEmpty(textExtraStruct2.getAwemeId()) && c21586219Td.LJJIII(null, textExtraStruct2) && c21586219Td.d.getDesc().charAt(textExtraStruct2.getStart()) == '@') {
                            Aweme aweme = c21586219Td.d;
                            if (aweme.getAwemeType() != 51 && !C21629519e6.LJJJI(aweme)) {
                                if (aweme.getAwemeType() == 52) {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", c21586219Td.e);
                                    eventMapBuilderNewBuilder.appendParam("group_id", c21586219Td.d.getAid());
                                    eventMapBuilderNewBuilder.appendParam("author_id", c21586219Td.d.getAuthorUid());
                                    eventMapBuilderNewBuilder.appendParam("to_group_id", textExtraStruct2.getAwemeId());
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_react_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.VideoDescView", "com.ss.android.ugc.aweme.feed.ui.VideoDescView", "clickVideoSpanImpl", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                                }
                            } else {
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("enter_from", c21586219Td.e);
                                eventMapBuilderNewBuilder2.appendParam("group_id", c21586219Td.d.getAid());
                                eventMapBuilderNewBuilder2.appendParam("author_id", c21586219Td.d.getAuthorUid());
                                eventMapBuilderNewBuilder2.appendParam("to_group_id", textExtraStruct2.getAwemeId());
                                eventMapBuilderNewBuilder2.appendParam("chain_type", "duet");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_duet_icon", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.ui.VideoDescView", "com.ss.android.ugc.aweme.feed.ui.VideoDescView", "clickVideoSpanImpl", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                            }
                            if (!NetworkUtils.isNetworkAvailable(c21586219Td.i)) {
                                DmtToast.makeNegativeToast(c21586219Td.i, R.string.network_unavailable).show();
                                return;
                            }
                            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(c21586219Td.i, "//aweme/detail");
                            smartRouteBuildRoute2.withParam("id", textExtraStruct2.getAwemeId());
                            smartRouteBuildRoute2.withParam("refer", c21586219Td.e);
                            smartRouteBuildRoute2.withParam("isChain", true);
                            smartRouteBuildRoute2.open();
                            return;
                        }
                        if (GifImageSpanUtilsKt.canJumpLiveRoom(c21586219Td.d, textExtraStruct2)) {
                            GifImageSpanUtilsKt.jumpLiveRoom(c21586219Td.i, c21586219Td.d, textExtraStruct2, c21586219Td.e);
                            return;
                        }
                        String aid2 = "";
                        if (textExtraStruct2.getType() == 65285) {
                            Aweme aweme2 = c21586219Td.d;
                            if (aweme2 == null) {
                                authorUid2 = "";
                            } else {
                                aid2 = aweme2.getAid();
                                authorUid2 = c21586219Td.d.getAuthorUid();
                            }
                            if (TextUtils.isEmpty(textExtraStruct2.getSchema())) {
                                schema = "//search";
                            } else {
                                schema = textExtraStruct2.getSchema();
                            }
                            C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.newBuilder();
                            c1179030gg6NewBuilder.LIZIZ = c21586219Td.e;
                            c1179030gg6NewBuilder.LJ = aid2;
                            c1179030gg6NewBuilder.LJIIJ = authorUid2;
                            SearchEnterParam searchEnterParamLJ = c1179030gg6NewBuilder.LJ();
                            SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(c21586219Td.i, schema);
                            smartRouteBuildRoute3.withParam("enter_from", c21586219Td.e);
                            smartRouteBuildRoute3.withParam("search_from", "click_caption");
                            smartRouteBuildRoute3.withParam("enter_method", "click_caption");
                            smartRouteBuildRoute3.withParam("search_enter_param", searchEnterParamLJ);
                            Context context = c21586219Td.i;
                            if (context instanceof Activity) {
                                smartRouteBuildRoute3.withBundleAnimation(ActivityOptionsCompat.makeSceneTransitionAnimation((Activity) context, new Pair[0]).toBundle());
                            }
                            smartRouteBuildRoute3.open();
                            return;
                        }
                        if (textExtraStruct2.getType() == 65286) {
                            if (AwemeRawAdExtensions.LIZIZ(c21586219Td.d).getAdDislikeModel() == null) {
                                return;
                            }
                            String dislikeUrl = AwemeRawAdExtensions.LIZIZ(c21586219Td.d).getAdDislikeModel().getDislikeUrl(0);
                            if (TextUtils.isEmpty(dislikeUrl)) {
                                return;
                            }
                            C433270Gs6.LIZ(c21586219Td.i, c21586219Td.f4519m, dislikeUrl);
                            return;
                        }
                        Aweme aweme3 = c21586219Td.d;
                        if (aweme3 != null && aweme3.getVideoReplyStruct() != null) {
                            DescCommonHelper.LIZIZ(c21586219Td.i, c21586219Td.d, c21586219Td.e, c21586219Td.g);
                            return;
                        }
                        MobClickHelper.onEvent(c21586219Td.i, "name", "video_at", c21586219Td.d.getAid(), textExtraStruct2.getUserId());
                        if (c21586219Td.d.getCommerceVideoAuthInfo() != null && c21586219Td.d.getCommerceVideoAuthInfo().getAdSource() == 1) {
                            FeedRawAdLogServiceImpl.LJLLI().LJIIJ(c21586219Td.i, c21586219Td.d, "name");
                        }
                        if (c21586219Td.d.getForwardItem() != null && TextUtils.equals(c21586219Td.d.getForwardItem().getAuthorUid(), textExtraStruct2.getUserId())) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        if (TextUtils.isEmpty(C1994307ko.Yk1(c21586219Td.i).getVsResultId())) {
                            vsResultId = C16EO.LIZIZ(c21586219Td.d);
                        } else {
                            vsResultId = C1994307ko.Yk1(c21586219Td.i).getVsResultId();
                        }
                        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
                        enterPersonalDetailEvent.LJJJJLL(c21586219Td.g, c21586219Td.d);
                        String str2 = c21586219Td.e;
                        enterPersonalDetailEvent.LIZJ = str2;
                        enterPersonalDetailEvent.LLIIJI = str2;
                        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = C1994307ko.Yk1(c21586219Td.i).getPreviousPage();
                        enterPersonalDetailEvent.LJJLJLI = c21586219Td.d.isForwardAweme() ? 1 : 0;
                        enterPersonalDetailEvent.LJJZZI = i2;
                        if (c21586219Td.d.getForwardItem() == null) {
                            aid = "";
                        } else {
                            aid = c21586219Td.d.getForwardItem().getAid();
                        }
                        enterPersonalDetailEvent.LJJLL = aid;
                        if (c21586219Td.d.getForwardItem() == null) {
                            authorUid = "";
                        } else {
                            authorUid = c21586219Td.d.getForwardItem().getAuthorUid();
                        }
                        enterPersonalDetailEvent.LJJZ = authorUid;
                        enterPersonalDetailEvent.LJJLI = textExtraStruct2.getUserId();
                        C21629519e6.LJJJJLI(c21586219Td.d);
                        enterPersonalDetailEvent.LJJJJIZL("video_at");
                        enterPersonalDetailEvent.LJJIL = C1994307ko.Yk1(c21586219Td.i).getSearchId();
                        enterPersonalDetailEvent.LJJIZ = C1994307ko.Yk1(c21586219Td.i).getVsEnterFrom();
                        enterPersonalDetailEvent.LJJJ = C1994307ko.Yk1(c21586219Td.i).getVsEntranceType();
                        enterPersonalDetailEvent.LJJJI = C1994307ko.Yk1(c21586219Td.i).getVsSessionId();
                        enterPersonalDetailEvent.LJJJIL = vsResultId;
                        enterPersonalDetailEvent.LJJJJLI(c21586219Td.i);
                        enterPersonalDetailEvent.appendExtraParams(C0YR2.LIZLLL(c21586219Td.d, "enter_personal_detail", c21586219Td.e));
                        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
                        VideoItemParams videoItemParams = c21586219Td.q;
                        c1067490dmC.getClass();
                        enterPersonalDetailEvent.LJIJJ(C1067490dmC.LIZIZ(videoItemParams), new String[0]);
                        enterPersonalDetailEvent.post();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("group_id", "");
                            jSONObject.put("request_id", c21586219Td.f.opt("request_id"));
                            jSONObject.put("enter_from", c21586219Td.e);
                            jSONObject.put("enter_method", "click_head");
                            jSONObject.put("enter_type", "normal_way");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid14", "odou2spacl", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (c21586219Td.d.getAuthor() != null) {
                            MobClick mobClickObtain2 = MobClick.obtain();
                            mobClickObtain2.setEventName("enter_detail");
                            mobClickObtain2.setLabelName("personal_homepage");
                            mobClickObtain2.setValue(c21586219Td.d.getAuthor().getUid());
                            mobClickObtain2.setJsonObject(jSONObject);
                            MobClickHelper.onEvent(mobClickObtain2);
                            EnterPersonalDetailBackupEvent enterPersonalDetailBackupEvent = new EnterPersonalDetailBackupEvent();
                            enterPersonalDetailBackupEvent.LJIJJLI(c21586219Td.d);
                            enterPersonalDetailBackupEvent.LIZJ = "personal_homepage";
                            enterPersonalDetailBackupEvent.LJIJJ = c21586219Td.d.getAuthorUid();
                            enterPersonalDetailBackupEvent.LJIL = c21586219Td.e;
                            enterPersonalDetailBackupEvent.post();
                        }
                        SmartRoute smartRouteBuildRoute4 = SmartRouter.buildRoute(c21586219Td.i, "aweme://user/profile/");
                        smartRouteBuildRoute4.withParam("uid", textExtraStruct2.getUserId());
                        smartRouteBuildRoute4.withParam("sec_user_id", textExtraStruct2.getSecUid());
                        smartRouteBuildRoute4.withParam("profile_from", "video_at");
                        smartRouteBuildRoute4.withParam("video_id", c21586219Td.d.getAid());
                        smartRouteBuildRoute4.withParam("enter_from", c21586219Td.e);
                        smartRouteBuildRoute4.withParam("profile_enterprise_type", c21586219Td.d.getEnterpriseType());
                        smartRouteBuildRoute4.withParam("extra_aweme_type", c21586219Td.d.getAwemeType());
                        smartRouteBuildRoute4.withParam("last_previous_page", c21586219Td.e);
                        if (RelationService.INSTANCE.isAwemeFamiliar(c21586219Td.d)) {
                            smartRouteBuildRoute4.withParam("extra_previous_page_position", "friend_video_mention");
                            smartRouteBuildRoute4.withParam("extra_follow_from_familiar_path", 3);
                        } else {
                            smartRouteBuildRoute4.withParam("extra_follow_from_familiar_path", 1);
                        }
                        smartRouteBuildRoute4.open();
                    }
                }
            });
        }
    }

    public C21586219Td(View view) {
        super(view);
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZ(VideoItemParams videoItemParams) {
        LJ(videoItemParams);
    }

    public static boolean LJIJI(Aweme aweme) {
        if (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme).getLabel() != null && AwemeRawAdExtensions.LIZIZ(aweme).isRightStyle()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC21601019Yv
    public final void LJ(VideoItemParams videoItemParams) {
        super.LJ(videoItemParams);
        if (videoItemParams != null) {
            this.y = videoItemParams.LIZJ();
            this.v = videoItemParams.LJ();
        }
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        this.E = c1318760kJT;
        c1318760kJT.al1("on_page_selected", this.b, false);
        c1318760kJT.al1("on_page_unselected", this.b, false);
        c1318760kJT.al1("holder_on_resume", this.b, false);
        c1318760kJT.al1("video_on_render_first_frame", this.b, false);
    }

    public final int LJJII(Aweme aweme) {
        if (C1975207hj.LIZ(aweme)) {
            return aweme.getAdDescMaxLines();
        }
        return C19MA.LIZ(aweme, this.e);
    }

    @Subscribe
    public void onLiveStatusEvent(RoomStatusEvent roomStatusEvent) {
        if (this.F && this.H != null) {
            Long.toString(roomStatusEvent.b).equals(this.H.getUserId());
        }
    }

    public final ReplacementSpan LJJIFFI(AwemeTextLabelModel awemeTextLabelModel) {
        if (awemeTextLabelModel.getStyleType() == 3) {
            Context context = this.i;
            Intrinsics.checkNotNullParameter(context, "context");
            return new C04G9(context, awemeTextLabelModel.getBgColor(), awemeTextLabelModel.getLabelName(), awemeTextLabelModel.getTextColor(), R.drawable.__res_0x7f081478, null);
        }
        C04BV c04bv = new C04BV(this.i, awemeTextLabelModel.getBgColor(), awemeTextLabelModel.getLabelName(), awemeTextLabelModel.getTextColor());
        c04bv.l = awemeTextLabelModel.isAdHollowText();
        return c04bv;
    }

    public final void LJJIJ(CharSequence charSequence) {
        try {
            if (C701902hq.LIZ()) {
                CrashlyticsWrapper.log(4, "VideoDescView", "VideoDescView_setDescSafely desc:" + ((Object) charSequence));
            }
            this.r.setText(charSequence);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid14", "sedes1saf1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public static String LJJI(Aweme aweme) {
        if (C1975207hj.LIZ(aweme) && AwemeRawAdExtensions.LIZIZ(aweme).getLabel() != null && !TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(aweme).getLabel().getLabelName())) {
            StringBuilder sb = new StringBuilder(" ");
            sb.append(AwemeRawAdExtensions.LIZIZ(aweme).getLabel().getLabelName());
            if (AwemeRawAdExtensions.LIZIZ(aweme).getLabel().getStyleType() == 3) {
                sb.append("   ");
            }
            return sb.toString();
        }
        return " [t]";
    }

    public final void LJIJJLI(Map<String, Object> map) {
        Aweme aweme = (Aweme) map.get("aweme_state");
        map.get("event_type_state");
        if (map.get("page_type_state") != null) {
            try {
                ((Integer) map.get("page_type_state")).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid14", "convides1omaith", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LJJIJIIJI(aweme);
        if (this.i != null) {
            if (LJJIIJZLJL()) {
                this.r.setCanScroll(false);
            } else {
                this.r.setCanScroll(true);
            }
            try {
                this.r.setMovementMethod(C1210830hVO.LIZ());
            } catch (IndexOutOfBoundsException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.vid14", "convides1omaith", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.r.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC21586319Te(this, aweme, map));
        }
    }

    @Override // X.AbstractC21601019Yv
    public final void LJFF(View view) {
        this.I = view;
        View view2 = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(this.i, R.layout.__res_0x7f0d08fc);
        this.f4505J = view2;
        this.r = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.desc);
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fv__res_0x7f0a2a33);
        if (this.r == null) {
            view2 = C462270Hxm.LIZ(C21586219Td.class.getName(), view2, this.i, R.layout.__res_0x7f0d08fc);
            this.r = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.desc);
            this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fv__res_0x7f0a2a33);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3gd_res_0x7f0abf59);
        this.s = textView;
        textView.setTypeface(Typeface.defaultFromStyle(1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, new ACListenerS81S0100000_44(this, 26));
        this.f4506t = (TranslationStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._054_res_0x7f0ab084);
        this.u = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fxh);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIL(C09BC c09bc) throws JSONException {
        MentionTextView mentionTextView;
        if (c09bc == null) {
            return;
        }
        String str = c09bc.LIZ;
        str.getClass();
        switch (str.hashCode()) {
            case 175757201:
                if (!str.equals("video_on_render_first_frame")) {
                    return;
                }
                break;
            case 350216171:
                if (!str.equals("on_page_selected")) {
                    return;
                }
                C1IUN.LIZJ.LLLLZLLIL(this.d, this.e);
                return;
            case 1628582276:
                if (!str.equals("on_page_unselected") || (mentionTextView = this.r) == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(mentionTextView, new ARunnableS380S0100000_44(this, 64));
                return;
            case 1652477882:
                if (!str.equals("holder_on_resume")) {
                    return;
                }
                break;
            default:
                return;
        }
        if (!this.F || System.currentTimeMillis() - this.G <= 100) {
            return;
        }
        this.G = System.currentTimeMillis();
        GifImageSpanUtilsKt.liveVideoPointEvent(this.d, this.H, "show");
        GifImageSpanUtilsKt.logLiveShow(this.d, this.H, this.e);
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZLLL(C09BC c09bc) {
        if (!this.K) {
            View view = this.I;
            if (view instanceof FrameLayout) {
                ((ViewGroup) view).addView(this.f4505J);
                CrashlyticsWrapper.log("VideoDescView", "desc dispathDiffStateOnMainThread addView");
                this.K = true;
            }
        }
        if (c09bc == null) {
            return;
        }
        Object obj = c09bc.LIZIZ;
        Object obj2 = null;
        if (obj == null) {
            obj = null;
        }
        Aweme aweme = (Aweme) ((Map) obj).get("aweme_state");
        if (aweme == null) {
            CrashlyticsWrapper.log(6, "VideoDescView", "desc dispathDiffStateOnMainThread ");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispathDiffStateOnMainThread aid: ");
        sb.append(aweme.getAid());
        sb.append(" desc: ");
        sb.append(aweme.getDesc());
        CrashlyticsWrapper.log("VideoDescView", StringBuilderCache.release(sb));
        Object obj3 = c09bc.LIZIZ;
        if (obj3 != null) {
            obj2 = obj3;
        }
        Map<String, Object> map = (Map) obj2;
        Aweme aweme2 = (Aweme) map.get("aweme_state");
        this.s.setVisibility(4);
        this.s.setText(this.i.getString(R.string.__res_0x7f112c77));
        this.r.setMaxLines(LJJII(aweme2));
        this.r.setMinLines(0);
        LJJIJ("");
        if (((Boolean) map.get("shouldShowLinkLogo")).booleanValue()) {
            this.j.setVisibility(0);
            LJJIJ((SpannableString) map.get("spannableString"));
            MentionTextView mentionTextView = this.r;
            mentionTextView.setSpanColor(mentionTextView.getCurrentTextColor());
            C10787043q.LIZ(this.u);
            LJIJJLI(map);
        } else if (((Boolean) map.get("isShowVideoDesc")).booleanValue()) {
            this.j.setVisibility(0);
            LJJIJ((CharSequence) map.get("desc"));
            LJIJJLI(map);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("desc isShowVideoDesc ");
            sb2.append(aweme2.getAid());
            CrashlyticsWrapper.log(6, "VideoDescView", StringBuilderCache.release(sb2));
            this.j.setVisibility(8);
        }
        if (((Boolean) map.get("shouldShowLongVideoLogo")).booleanValue()) {
            this.j.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) map.get("descSpanBuilder");
            SpannableString spannableString = (SpannableString) map.get("descSpanString");
            if (TextUtils.equals(Build.BRAND.toLowerCase(), "gionee")) {
                try {
                    spannableStringBuilder.append((CharSequence) spannableString);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid14", "apspabuisaf1", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            } else {
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            LJJIJ(spannableStringBuilder);
            MentionTextView mentionTextView2 = this.r;
            mentionTextView2.setSpanColor(mentionTextView2.getCurrentTextColor());
            LJIJJLI(map);
        }
        if (((Boolean) map.get("isAllowShowSearchCaption")).booleanValue()) {
            C1IUN.LIZJ.O(this.i, this.r, aweme2, (String) map.get("event_type_state"));
        }
    }

    public final void LJJIJIIJI(Aweme aweme) {
        List<TextExtraStruct> listLIZLLL;
        C21571919Nq gifSpan4LiveUser;
        int length;
        if (aweme != null && this.i != null) {
            if (LJJIIJ()) {
                listLIZLLL = C1070980drp.LIZJ(aweme, this.x, this.r);
            } else {
                listLIZLLL = C1070980drp.LIZLLL(aweme);
            }
            if (C1975207hj.LIZ(aweme) && AwemeRawAdExtensions.LIZIZ(aweme).getAdDislikeModel() != null && AwemeRawAdExtensions.LIZIZ(aweme).getAdDislikeModel().getLabelClickable()) {
                if (listLIZLLL == null) {
                    listLIZLLL = new ArrayList<>();
                }
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setType(65286);
                int length2 = 0;
                if (!TextUtils.isEmpty(aweme.getDesc())) {
                    length = aweme.getDesc().length();
                } else {
                    length = 0;
                }
                MentionTextView mentionTextView = this.r;
                if (mentionTextView != null && mentionTextView.getText() != null) {
                    length2 = this.r.getText().length();
                }
                textExtraStruct.setStart(length);
                textExtraStruct.setEnd(length2);
                listLIZLLL.add(textExtraStruct);
            }
            this.r.LJJIFFI(listLIZLLL, new C861070XjS(true));
            if (LJJIIZ() && listLIZLLL != null && !TextUtils.isEmpty(aweme.getDesc())) {
                Iterator<TextExtraStruct> it = listLIZLLL.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TextExtraStruct next = it.next();
                    if (LJJIII(aweme, next) && next.getType() == 0 && (!TextUtils.isEmpty(next.getAwemeId()) || next.getSubtype() == 2 || next.getSubtype() == 5)) {
                        if (!TextUtils.isEmpty(next.getAwemeId()) && aweme.getDesc().charAt(next.getStart()) == '@') {
                            C19U0 c19u0 = new C19U0(this.i, Math.round(UIUtils.getScreenWidth(r6) - (UIUtils.dip2Px(this.i, 100.0f) + this.i.getResources().getDimension(R.dimen.__res_0x7f070313))), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.i.getResources(), R.color.__res_0x7f06008e), next);
                            c19u0.g = UIUtils.dip2Px(this.i, 12.0f);
                            c19u0.h = UIUtils.dip2Px(this.i, 2.0f);
                            c19u0.f = UIUtils.dip2Px(this.i, 13.0f);
                            this.r.LJJI(next.getStart(), next.getEnd(), c19u0);
                            break;
                        }
                    }
                }
            }
            if (!CollectionUtils.isEmpty(listLIZLLL) && (gifSpan4LiveUser = GifImageSpanUtilsKt.setGifSpan4LiveUser(this.r, listLIZLLL, aweme, this.E)) != null) {
                this.F = gifSpan4LiveUser.LIZIZ;
                this.H = gifSpan4LiveUser.LIZJ;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    @Override // X.AbstractC21601019Yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C09BC LJIILLIIL(X.C09BC r15) throws java.lang.NegativeArraySizeException {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21586219Td.LJIILLIIL(X.09BC):X.09BC");
    }

    public final boolean LJJIII(Aweme aweme, TextExtraStruct textExtraStruct) {
        if ((aweme != null || (aweme = this.d) != null) && aweme.getDesc() != null && textExtraStruct.getStart() >= 0 && textExtraStruct.getEnd() >= 0 && textExtraStruct.getEnd() <= aweme.getDesc().length() && textExtraStruct.getStart() < aweme.getDesc().length() && textExtraStruct.getStart() < textExtraStruct.getEnd()) {
            return true;
        }
        return false;
    }

    public final void LJIL(SpannableStringBuilder spannableStringBuilder, final boolean z) {
        String str;
        final int iLJJII;
        ValueAnimator valueAnimatorOfInt;
        int transDescLines = this.A;
        if (this.f4506t.getVisibility() == 0 && this.f4506t.getStatus() == 2 && this.d.getTransDesc() != null) {
            transDescLines = (this.C * this.d.getTransDescLines()) / LJJII(this.d);
            if (z) {
                spannableStringBuilder = new SpannableStringBuilder(this.d.getTransDesc());
                str = "spread";
            } else {
                spannableStringBuilder = new SpannableStringBuilder(this.d.getEllipsizeTransDesc());
                str = "fold";
            }
        } else if (z) {
            str = "spread";
        } else {
            str = "fold";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
        eventMapBuilderNewBuilder.appendParam("group_id", this.d.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", this.d.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.VideoDescView", "com.ss.android.ugc.aweme.feed.ui.VideoDescView", "doClick", "(Landroid/text/SpannableStringBuilder;Z)V", "0");
        if (z) {
            iLJJII = 12;
        } else {
            iLJJII = LJJII(this.d);
        }
        LJJIJ(spannableStringBuilder);
        if (z) {
            valueAnimatorOfInt = ValueAnimator.ofInt(this.C, transDescLines);
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(transDescLines, this.C);
        }
        valueAnimatorOfInt.addUpdateListener(new AUListenerS227S0100000_44(this, 4));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.19Tg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.c.r.setMaxLines(iLJJII);
                this.c.s.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                int i;
                TextView textView = this.c.s;
                if (z) {
                    i = R.string.__res_0x7f11314c;
                } else {
                    i = R.string.__res_0x7f112c77;
                }
                textView.setText(i);
                this.c.s.setVisibility(4);
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, this.D);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS227S0100000_44(this, 5));
        valueAnimatorOfInt2.setDuration(100L);
        valueAnimatorOfInt2.setStartDelay(150L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2);
        animatorSet.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.19Td, X.19Yv] */
    public final void LJJIIZI(int i, Map<String, Object> map) {
        Aweme aweme;
        if (map != null) {
            aweme = (Aweme) map.get("aweme_state");
            map.get("event_type_state");
            if (map.get("page_type_state") != null) {
                try {
                    ((Integer) map.get("page_type_state")).intValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.vid14", "reseaddes1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } else {
            aweme = this.d;
        }
        this.r.setMaxLines(i);
        this.r.setLines(i);
        if (aweme != null) {
            aweme.setAdDescMaxLines(i);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(aweme.getDesc());
        if (LJIJI(aweme)) {
            spannableStringBuilder.append((CharSequence) LJJI(aweme));
        }
        SpannableStringBuilder spannableStringBuilderLJIJ = spannableStringBuilder;
        if (LJIJI(aweme)) {
            spannableStringBuilderLJIJ = LJIJ(spannableStringBuilder, spannableStringBuilder.length() - LJJI(aweme).length(), aweme);
        }
        try {
            if (C701902hq.LIZ()) {
                CrashlyticsWrapper.log(4, "VideoDescView", "VideoDescView_setDescSafely desc:" + ((Object) spannableStringBuilderLJIJ));
            }
            this.r.setText(spannableStringBuilderLJIJ);
            LJJIJIIJI(this.d);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.vid14", "seaddes1saf1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
    }

    public final CharSequence LJIJ(CharSequence charSequence, int i, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeTextLabelModel label;
        SpannableStringBuilder spannableStringBuilder;
        if (aweme == null) {
            aweme = this.d;
        }
        int length = LJJI(aweme).length() + i;
        if (charSequence == null || i < 0 || charSequence.length() < length || !TextUtils.equals(charSequence.subSequence(i, length).toString(), LJJI(aweme)) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (label = awemeRawAdLIZIZ.getLabel()) == null) {
            return charSequence;
        }
        if (charSequence instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        spannableStringBuilder.setSpan(LJJIFFI(label), i + 1, i + LJJI(aweme).length(), 17);
        return spannableStringBuilder;
    }
}
