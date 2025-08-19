package X;

import X.C0XNL;
import X.C1754050vdY;
import X.C1866710yZG;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS50S0100000_13;
import Y.ACListenerS71S0100000_34;
import Y.AConsumerS100S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.view.SmartAvatarBorderView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.ImGroupAQSetting;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.DefaultViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.AITextStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.plog.AIPlogStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.bullet.BulletViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.call.ChatCallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend.ShareCloseFriendViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment.CommentViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment.HotspotCommentShareViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.coupon.ShareEnterpriseViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.GuideStickTopMsgViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.XPlanGifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.GroupMuteGuideViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.GroupStrengthenGuidanceFirstInviteViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.RecommendGroupInviteCardViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.noticereply.ModularNoticeReplyVH;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share.ShareMergeViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share.SharePhotoViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.StoryVideoViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.changepicturre.StoryGroupPFPViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.changevideo.StoryGroupPFPVideoViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.RecallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextBigEmojiAnimationViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyForRefViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextWelcomeViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.update.VideoUpdateTipsContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeMergedViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.BaseRedEnvelopeHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanCardViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanOeRecallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonCreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImExchangeAnswerSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IThirdShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareEmojiResourceContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodWindowV3Content;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiRankContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTrendsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.thread.ThreadRootMessageDividerViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTrans;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AnswerTransList;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.BackgroundInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PromptSource;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayoutX;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.widget.MsgTimeLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.split.mv_lib.IViewTypeCollect;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchConstraintLayout;
import com.ss.android.ugc.aweme.views.InterceptTouchFrameLayout;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* renamed from: X.0MeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577570MeG {
    public static final Map<Class<?>, Pair<Integer, Integer>> LIZ;
    public static final Map<Integer, String> LIZIZ;
    public static final Map<Integer, AbstractC578430Mfe<?>> LIZJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZJ = linkedHashMap3;
        int iLIZ = LIZ();
        int i = iLIZ + 1;
        linkedHashMap.put(C575170MaO.class, new Pair(Integer.valueOf(iLIZ), Integer.valueOf(i)));
        Integer numValueOf = Integer.valueOf(iLIZ);
        AbstractC1704780uM5<AIPlogStreamViewHolder> abstractC1704780uM5 = new AbstractC1704780uM5<AIPlogStreamViewHolder>() { // from class: X.0Mfa
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1980;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AIPlogStreamViewHolder(itemView);
            }
        };
        abstractC1704780uM5.LIZJ(true);
        linkedHashMap3.put(numValueOf, abstractC1704780uM5);
        Integer numValueOf2 = Integer.valueOf(i);
        AbstractC1704780uM5<AIPlogStreamViewHolder> abstractC1704780uM52 = new AbstractC1704780uM5<AIPlogStreamViewHolder>() { // from class: X.0Mfa
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1980;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AIPlogStreamViewHolder(itemView);
            }
        };
        abstractC1704780uM52.LIZJ(false);
        linkedHashMap3.put(numValueOf2, abstractC1704780uM52);
        linkedHashMap2.put(Integer.valueOf(iLIZ), "AIPlogStreamData");
        linkedHashMap2.put(Integer.valueOf(i), "AIPlogStreamData");
        int iLIZ2 = LIZ();
        int i2 = iLIZ2 + 1;
        linkedHashMap.put(C0MTB.class, new Pair(Integer.valueOf(iLIZ2), Integer.valueOf(i2)));
        Integer numValueOf3 = Integer.valueOf(iLIZ2);
        AbstractC1704780uM5<ThreadRootMessageDividerViewHolder> abstractC1704780uM53 = new AbstractC1704780uM5<ThreadRootMessageDividerViewHolder>() { // from class: X.0MfR
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9980);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ThreadRootMessageDividerViewHolder(itemView);
            }
        };
        abstractC1704780uM53.LIZJ(true);
        linkedHashMap3.put(numValueOf3, abstractC1704780uM53);
        Integer numValueOf4 = Integer.valueOf(i2);
        AbstractC1704780uM5<ThreadRootMessageDividerViewHolder> abstractC1704780uM54 = new AbstractC1704780uM5<ThreadRootMessageDividerViewHolder>() { // from class: X.0MfR
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9980);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ThreadRootMessageDividerViewHolder(itemView);
            }
        };
        abstractC1704780uM54.LIZJ(false);
        linkedHashMap3.put(numValueOf4, abstractC1704780uM54);
        linkedHashMap2.put(Integer.valueOf(iLIZ2), "ThreadRootMessageDividerData");
        linkedHashMap2.put(Integer.valueOf(i2), "ThreadRootMessageDividerData");
        int iLIZ3 = LIZ();
        int i3 = iLIZ3 + 1;
        linkedHashMap.put(C574430MYc.class, new Pair(Integer.valueOf(iLIZ3), Integer.valueOf(i3)));
        Integer numValueOf5 = Integer.valueOf(iLIZ3);
        AbstractC1704780uM5<DefaultViewHolder> abstractC1704780uM55 = new AbstractC1704780uM5<DefaultViewHolder>() { // from class: X.0MeD
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(0);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new DefaultViewHolder(itemView);
            }
        };
        abstractC1704780uM55.LIZJ(true);
        linkedHashMap3.put(numValueOf5, abstractC1704780uM55);
        Integer numValueOf6 = Integer.valueOf(i3);
        AbstractC1704780uM5<DefaultViewHolder> abstractC1704780uM56 = new AbstractC1704780uM5<DefaultViewHolder>() { // from class: X.0MeD
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(0);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new DefaultViewHolder(itemView);
            }
        };
        abstractC1704780uM56.LIZJ(false);
        linkedHashMap3.put(numValueOf6, abstractC1704780uM56);
        linkedHashMap2.put(Integer.valueOf(iLIZ3), "DefaultData");
        linkedHashMap2.put(Integer.valueOf(i3), "DefaultData");
        int iLIZ4 = LIZ();
        int i4 = iLIZ4 + 1;
        linkedHashMap.put(C0MUA.class, new Pair(Integer.valueOf(iLIZ4), Integer.valueOf(i4)));
        Integer numValueOf7 = Integer.valueOf(iLIZ4);
        AbstractC578430Mfe<C577590MeI> abstractC578430Mfe = new AbstractC578430Mfe<C577590MeI>() { // from class: X.0MeH
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                DmtStatusView dmtStatusView = new DmtStatusView(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, parent.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height)));
                View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(R.string.load_status_click_retry);
                textView.setGravity(17);
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
                builderCreateDefaultBuilder.setErrorView(textView);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                return new C577590MeI(dmtStatusView);
            }
        };
        abstractC578430Mfe.LIZJ(true);
        linkedHashMap3.put(numValueOf7, abstractC578430Mfe);
        Integer numValueOf8 = Integer.valueOf(i4);
        AbstractC578430Mfe<C577590MeI> abstractC578430Mfe2 = new AbstractC578430Mfe<C577590MeI>() { // from class: X.0MeH
            @Override // X.AbstractC578430Mfe
            public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                DmtStatusView dmtStatusView = new DmtStatusView(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new RecyclerView.LayoutParams(-1, parent.getResources().getDimensionPixelSize(R.dimen.default_list_loadmore_height)));
                View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(R.string.load_status_click_retry);
                textView.setGravity(17);
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
                builderCreateDefaultBuilder.setErrorView(textView);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                return new C577590MeI(dmtStatusView);
            }
        };
        abstractC578430Mfe2.LIZJ(false);
        linkedHashMap3.put(numValueOf8, abstractC578430Mfe2);
        linkedHashMap2.put(Integer.valueOf(iLIZ4), "LoadMoreData");
        linkedHashMap2.put(Integer.valueOf(i4), "LoadMoreData");
        int iLIZ5 = LIZ();
        int i5 = iLIZ5 + 1;
        linkedHashMap.put(C0MUS.class, new Pair(Integer.valueOf(iLIZ5), Integer.valueOf(i5)));
        Integer numValueOf9 = Integer.valueOf(iLIZ5);
        AbstractC1704780uM5<C575800MbP> abstractC1704780uM57 = new AbstractC1704780uM5<C575800MbP>() { // from class: X.0MfY
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193c;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0MbP
                    public final LottieAnimationView T4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean L2() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void U3(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id._0a4_res_0x7f0aab8e, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        this.T4.pauseAnimation();
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        String str;
                        super.onAttachedToWindow();
                        LottieAnimationView lottieAnimationView = this.T4;
                        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                            str = "ai_response_loading_night.json";
                        } else {
                            str = "ai_response_loading.json";
                        }
                        lottieAnimationView.setAnimation(str);
                        this.T4.playAnimation();
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void l4(C1702080uHj c1702080uHj) {
                        MsgTimeLayout msgTimeLayout = this.u;
                        if (msgTimeLayout != null) {
                            msgTimeLayout.setVisibility(8);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.T4 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.abu);
                    }
                };
            }
        };
        abstractC1704780uM57.LIZJ(true);
        linkedHashMap3.put(numValueOf9, abstractC1704780uM57);
        Integer numValueOf10 = Integer.valueOf(i5);
        AbstractC1704780uM5<C575800MbP> abstractC1704780uM58 = new AbstractC1704780uM5<C575800MbP>() { // from class: X.0MfY
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193c;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0MbP
                    public final LottieAnimationView T4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean L2() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void U3(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id._0a4_res_0x7f0aab8e, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        this.T4.pauseAnimation();
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        String str;
                        super.onAttachedToWindow();
                        LottieAnimationView lottieAnimationView = this.T4;
                        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                            str = "ai_response_loading_night.json";
                        } else {
                            str = "ai_response_loading.json";
                        }
                        lottieAnimationView.setAnimation(str);
                        this.T4.playAnimation();
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void l4(C1702080uHj c1702080uHj) {
                        MsgTimeLayout msgTimeLayout = this.u;
                        if (msgTimeLayout != null) {
                            msgTimeLayout.setVisibility(8);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.T4 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.abu);
                    }
                };
            }
        };
        abstractC1704780uM58.LIZJ(false);
        linkedHashMap3.put(numValueOf10, abstractC1704780uM58);
        linkedHashMap2.put(Integer.valueOf(iLIZ5), "AILoadingData");
        linkedHashMap2.put(Integer.valueOf(i5), "AILoadingData");
        int iLIZ6 = LIZ();
        int i6 = iLIZ6 + 1;
        linkedHashMap.put(C0MT6.class, new Pair(Integer.valueOf(iLIZ6), Integer.valueOf(i6)));
        Integer numValueOf11 = Integer.valueOf(iLIZ6);
        AbstractC1704780uM5<C575810MbQ> abstractC1704780uM59 = new AbstractC1704780uM5<C575810MbQ>() { // from class: X.0MeC
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MT6>(itemView) { // from class: X.0MbQ
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean P2() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void l4(C1702080uHj c1702080uHj) {
                        MsgTimeLayout msgTimeLayout = this.u;
                        if (msgTimeLayout != null) {
                            msgTimeLayout.setVisibility(8);
                        }
                    }
                };
            }
        };
        abstractC1704780uM59.LIZJ(true);
        linkedHashMap3.put(numValueOf11, abstractC1704780uM59);
        Integer numValueOf12 = Integer.valueOf(i6);
        AbstractC1704780uM5<C575810MbQ> abstractC1704780uM510 = new AbstractC1704780uM5<C575810MbQ>() { // from class: X.0MeC
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MT6>(itemView) { // from class: X.0MbQ
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean P2() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void l4(C1702080uHj c1702080uHj) {
                        MsgTimeLayout msgTimeLayout = this.u;
                        if (msgTimeLayout != null) {
                            msgTimeLayout.setVisibility(8);
                        }
                    }
                };
            }
        };
        abstractC1704780uM510.LIZJ(false);
        linkedHashMap3.put(numValueOf12, abstractC1704780uM510);
        linkedHashMap2.put(Integer.valueOf(iLIZ6), "AISayHelloData");
        linkedHashMap2.put(Integer.valueOf(i6), "AISayHelloData");
        int iLIZ7 = LIZ();
        int i7 = iLIZ7 + 1;
        linkedHashMap.put(C0MV6.class, new Pair(Integer.valueOf(iLIZ7), Integer.valueOf(i7)));
        Integer numValueOf13 = Integer.valueOf(iLIZ7);
        AbstractC1704780uM5<C0MZT> abstractC1704780uM511 = new AbstractC1704780uM5<C0MZT>() { // from class: X.0MfZ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0MZT
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean P2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id._0a4_res_0x7f0aab8e, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1702180uHt U2() {
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null && sessionInfo.isFormatChat()) {
                            return super.U2();
                        }
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        return new C1706310uOY(itemView2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0MZS
                            public final boolean LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LIZ() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIJJI() {
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return this.LJIIIZ;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return this.LJIIIZ;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                TextContent textContent;
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                                if (baseContent instanceof TextContent) {
                                    textContent = (TextContent) baseContent;
                                } else {
                                    textContent = null;
                                }
                                boolean z = true;
                                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                                    z = false;
                                }
                                this.LJIIIZ = z;
                            }
                        };
                    }
                };
            }
        };
        abstractC1704780uM511.LIZJ(true);
        linkedHashMap3.put(numValueOf13, abstractC1704780uM511);
        Integer numValueOf14 = Integer.valueOf(i7);
        AbstractC1704780uM5<C0MZT> abstractC1704780uM512 = new AbstractC1704780uM5<C0MZT>() { // from class: X.0MfZ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0MZT
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean P2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id._0a4_res_0x7f0aab8e, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1702180uHt U2() {
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null && sessionInfo.isFormatChat()) {
                            return super.U2();
                        }
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        return new C1706310uOY(itemView2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0MZS
                            public final boolean LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LIZ() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIJJI() {
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return this.LJIIIZ;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return this.LJIIIZ;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                TextContent textContent;
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                                if (baseContent instanceof TextContent) {
                                    textContent = (TextContent) baseContent;
                                } else {
                                    textContent = null;
                                }
                                boolean z = true;
                                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                                    z = false;
                                }
                                this.LJIIIZ = z;
                            }
                        };
                    }
                };
            }
        };
        abstractC1704780uM512.LIZJ(false);
        linkedHashMap3.put(numValueOf14, abstractC1704780uM512);
        linkedHashMap2.put(Integer.valueOf(iLIZ7), "AITextOnlyData");
        linkedHashMap2.put(Integer.valueOf(i7), "AITextOnlyData");
        int iLIZ8 = LIZ();
        int i8 = iLIZ8 + 1;
        linkedHashMap.put(C0MUT.class, new Pair(Integer.valueOf(iLIZ8), Integer.valueOf(i8)));
        Integer numValueOf15 = Integer.valueOf(iLIZ8);
        AbstractC1704780uM5<AITextStreamViewHolder> abstractC1704780uM513 = new AbstractC1704780uM5<AITextStreamViewHolder>() { // from class: X.0MgK
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AITextStreamViewHolder(itemView);
            }
        };
        abstractC1704780uM513.LIZJ(true);
        linkedHashMap3.put(numValueOf15, abstractC1704780uM513);
        Integer numValueOf16 = Integer.valueOf(i8);
        AbstractC1704780uM5<AITextStreamViewHolder> abstractC1704780uM514 = new AbstractC1704780uM5<AITextStreamViewHolder>() { // from class: X.0MgK
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new AITextStreamViewHolder(itemView);
            }
        };
        abstractC1704780uM514.LIZJ(false);
        linkedHashMap3.put(numValueOf16, abstractC1704780uM514);
        linkedHashMap2.put(Integer.valueOf(iLIZ8), "AIStreamTextOnlyData");
        linkedHashMap2.put(Integer.valueOf(i8), "AIStreamTextOnlyData");
        int iLIZ9 = LIZ();
        int i9 = iLIZ9 + 1;
        linkedHashMap.put(C1730500v1Z.class, new Pair(Integer.valueOf(iLIZ9), Integer.valueOf(i9)));
        Integer numValueOf17 = Integer.valueOf(iLIZ9);
        AbstractC1704780uM5<BulletViewHolder> abstractC1704780uM515 = new AbstractC1704780uM5<BulletViewHolder>() { // from class: X.0Mgc
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                if (ABImBulletHunterRefactorExp.LIZ()) {
                    return R.layout.__res_0x7f0d191b;
                }
                return R.layout.__res_0x7f0d18ed;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BulletViewHolder(itemView);
            }
        };
        abstractC1704780uM515.LIZJ(true);
        linkedHashMap3.put(numValueOf17, abstractC1704780uM515);
        Integer numValueOf18 = Integer.valueOf(i9);
        AbstractC1704780uM5<BulletViewHolder> abstractC1704780uM516 = new AbstractC1704780uM5<BulletViewHolder>() { // from class: X.0Mgc
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                if (ABImBulletHunterRefactorExp.LIZ()) {
                    return R.layout.__res_0x7f0d191b;
                }
                return R.layout.__res_0x7f0d18ed;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BulletViewHolder(itemView);
            }
        };
        abstractC1704780uM516.LIZJ(false);
        linkedHashMap3.put(numValueOf18, abstractC1704780uM516);
        linkedHashMap2.put(Integer.valueOf(iLIZ9), "BulletData");
        linkedHashMap2.put(Integer.valueOf(i9), "BulletData");
        int iLIZ10 = LIZ();
        int i10 = iLIZ10 + 1;
        linkedHashMap.put(C0MO8.class, new Pair(Integer.valueOf(iLIZ10), Integer.valueOf(i10)));
        Integer numValueOf19 = Integer.valueOf(iLIZ10);
        AbstractC1704780uM5<ChatCallViewHolder> abstractC1704780uM517 = new AbstractC1704780uM5<ChatCallViewHolder>() { // from class: X.0MeE
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1945;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(73);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ChatCallViewHolder(itemView);
            }
        };
        abstractC1704780uM517.LIZJ(true);
        linkedHashMap3.put(numValueOf19, abstractC1704780uM517);
        Integer numValueOf20 = Integer.valueOf(i10);
        AbstractC1704780uM5<ChatCallViewHolder> abstractC1704780uM518 = new AbstractC1704780uM5<ChatCallViewHolder>() { // from class: X.0MeE
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1945;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(73);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ChatCallViewHolder(itemView);
            }
        };
        abstractC1704780uM518.LIZJ(false);
        linkedHashMap3.put(numValueOf20, abstractC1704780uM518);
        linkedHashMap2.put(Integer.valueOf(iLIZ10), "ChatCallData");
        linkedHashMap2.put(Integer.valueOf(i10), "ChatCallData");
        int iLIZ11 = LIZ();
        int i11 = iLIZ11 + 1;
        linkedHashMap.put(C570770MKa.class, new Pair(Integer.valueOf(iLIZ11), Integer.valueOf(i11)));
        Integer numValueOf21 = Integer.valueOf(iLIZ11);
        AbstractC1704780uM5<C570930MKq> abstractC1704780uM519 = new AbstractC1704780uM5<C570930MKq>() { // from class: X.0MeF
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1948;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(107);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C570770MKa>(itemView) { // from class: X.0MKq
                    public final TextView M4;
                    public final C1722340uoP N4;
                    public final IMMsgTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
                        View view = this.y;
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view == null ? itemView : view, R.id.rm0);
                        View view2 = this.y;
                        this.O4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2 == null ? itemView : view2, R.id.content_layout);
                        this.N4 = new C1722340uoP(recyclerView, itemView, this.y);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (this.N4 != null && msg.isSelf()) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                C1722340uoP c1722340uoP = this.N4;
                                Intrinsics.checkNotNull(c1722340uoP);
                                contentViewContainer.LIZ(c1722340uoP);
                            }
                        } else {
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
                            }
                        }
                        TextView textView = this.M4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LIZLLL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0MFR
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                Integer numValueOf22;
                                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{10701, 10702, 10703, 10704});
                                BaseContent baseContent2 = this.LJIIIZ;
                                if (baseContent2 != null) {
                                    numValueOf22 = Integer.valueOf(baseContent2.getType());
                                } else {
                                    numValueOf22 = null;
                                }
                                if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf22) || !super.LJIL()) {
                                    return false;
                                }
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r18, int r19, java.util.List r20) {
                        /*
                            Method dump skipped, instructions count: 343
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C570930MKq.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM519.LIZJ(true);
        linkedHashMap3.put(numValueOf21, abstractC1704780uM519);
        Integer numValueOf22 = Integer.valueOf(i11);
        AbstractC1704780uM5<C570930MKq> abstractC1704780uM520 = new AbstractC1704780uM5<C570930MKq>() { // from class: X.0MeF
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1948;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(107);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C570770MKa>(itemView) { // from class: X.0MKq
                    public final TextView M4;
                    public final C1722340uoP N4;
                    public final IMMsgTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
                        View view = this.y;
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view == null ? itemView : view, R.id.rm0);
                        View view2 = this.y;
                        this.O4 = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2 == null ? itemView : view2, R.id.content_layout);
                        this.N4 = new C1722340uoP(recyclerView, itemView, this.y);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (this.N4 != null && msg.isSelf()) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                C1722340uoP c1722340uoP = this.N4;
                                Intrinsics.checkNotNull(c1722340uoP);
                                contentViewContainer.LIZ(c1722340uoP);
                            }
                        } else {
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
                            }
                        }
                        TextView textView = this.M4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LIZLLL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0MFR
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                Integer numValueOf222;
                                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{10701, 10702, 10703, 10704});
                                BaseContent baseContent2 = this.LJIIIZ;
                                if (baseContent2 != null) {
                                    numValueOf222 = Integer.valueOf(baseContent2.getType());
                                } else {
                                    numValueOf222 = null;
                                }
                                if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf222) || !super.LJIL()) {
                                    return false;
                                }
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 343
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C570930MKq.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM520.LIZJ(false);
        linkedHashMap3.put(numValueOf22, abstractC1704780uM520);
        linkedHashMap2.put(Integer.valueOf(iLIZ11), "CommonLinkCardData");
        linkedHashMap2.put(Integer.valueOf(i11), "CommonLinkCardData");
        int iLIZ12 = LIZ();
        int i12 = iLIZ12 + 1;
        linkedHashMap.put(C573210MTk.class, new Pair(Integer.valueOf(iLIZ12), Integer.valueOf(i12)));
        Integer numValueOf23 = Integer.valueOf(iLIZ12);
        AbstractC1704780uM5<C1706700uPB> abstractC1704780uM521 = new AbstractC1704780uM5<C1706700uPB>() { // from class: X.0Mfb
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d17da;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9992);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1706700uPB(itemView);
            }
        };
        abstractC1704780uM521.LIZJ(true);
        linkedHashMap3.put(numValueOf23, abstractC1704780uM521);
        Integer numValueOf24 = Integer.valueOf(i12);
        AbstractC1704780uM5<C1706700uPB> abstractC1704780uM522 = new AbstractC1704780uM5<C1706700uPB>() { // from class: X.0Mfb
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d17da;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9992);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1706700uPB(itemView);
            }
        };
        abstractC1704780uM522.LIZJ(false);
        linkedHashMap3.put(numValueOf24, abstractC1704780uM522);
        linkedHashMap2.put(Integer.valueOf(iLIZ12), "FansGroupMileStoneCardData");
        linkedHashMap2.put(Integer.valueOf(i12), "FansGroupMileStoneCardData");
        int iLIZ13 = LIZ();
        int i13 = iLIZ13 + 1;
        linkedHashMap.put(C0MTC.class, new Pair(Integer.valueOf(iLIZ13), Integer.valueOf(i13)));
        Integer numValueOf25 = Integer.valueOf(iLIZ13);
        AbstractC1704780uM5<C573220MTl> abstractC1704780uM523 = new AbstractC1704780uM5<C573220MTl>() { // from class: X.0MeN
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d17da;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9988);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTC>(itemView) { // from class: X.0MTl
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View viewH2 = H2(R.id.root_view);
                        if (viewH2 != null) {
                            viewH2.setVisibility(8);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM523.LIZJ(true);
        linkedHashMap3.put(numValueOf25, abstractC1704780uM523);
        Integer numValueOf26 = Integer.valueOf(i13);
        AbstractC1704780uM5<C573220MTl> abstractC1704780uM524 = new AbstractC1704780uM5<C573220MTl>() { // from class: X.0MeN
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d17da;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9988);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTC>(itemView) { // from class: X.0MTl
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View viewH2 = H2(R.id.root_view);
                        if (viewH2 != null) {
                            viewH2.setVisibility(8);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM524.LIZJ(false);
        linkedHashMap3.put(numValueOf26, abstractC1704780uM524);
        linkedHashMap2.put(Integer.valueOf(iLIZ13), "NewYearCelebrateCardData");
        linkedHashMap2.put(Integer.valueOf(i13), "NewYearCelebrateCardData");
        int iLIZ14 = LIZ();
        int i14 = iLIZ14 + 1;
        linkedHashMap.put(C0MKI.class, new Pair(Integer.valueOf(iLIZ14), Integer.valueOf(i14)));
        Integer numValueOf27 = Integer.valueOf(iLIZ14);
        AbstractC1704780uM5<C570290MIe> abstractC1704780uM525 = new AbstractC1704780uM5<C570290MIe>() { // from class: X.0Mey
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(19);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MK7>(itemView) { // from class: X.0MIe
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.im_share_compilation_cover_opt);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 275));
                            this.V1.LJIIL(this.x);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            Context context = dmtTextView.getContext();
                            Intrinsics.checkNotNull(context);
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            Context context2 = dmtTextView2.getContext();
                            Intrinsics.checkNotNull(context2);
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
                        }
                        DmtTextView dmtTextView3 = this.P4;
                        if (dmtTextView3 != null) {
                            Context context3 = dmtTextView3.getContext();
                            Intrinsics.checkNotNull(context3);
                            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, c0mysLIZ.LJIILIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i15, List payloads) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i15, payloads);
                        ShareChallengeContent shareChallengeContent = (ShareChallengeContent) item.LIZIZ;
                        if (shareChallengeContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareChallengeContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.O4;
                            if (dmtTextView3 != null) {
                                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f113c14);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{C1HGM.LIZ(shareChallengeContent.getUserCount())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView3.setText(str);
                            }
                            DmtTextView dmtTextView4 = this.P4;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setText(R.string.__res_0x7f113c13);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM525.LIZJ(true);
        linkedHashMap3.put(numValueOf27, abstractC1704780uM525);
        Integer numValueOf28 = Integer.valueOf(i14);
        AbstractC1704780uM5<C570290MIe> abstractC1704780uM526 = new AbstractC1704780uM5<C570290MIe>() { // from class: X.0Mey
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(19);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MK7>(itemView) { // from class: X.0MIe
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.im_share_compilation_cover_opt);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 275));
                            this.V1.LJIIL(this.x);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            Context context = dmtTextView.getContext();
                            Intrinsics.checkNotNull(context);
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            Context context2 = dmtTextView2.getContext();
                            Intrinsics.checkNotNull(context2);
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
                        }
                        DmtTextView dmtTextView3 = this.P4;
                        if (dmtTextView3 != null) {
                            Context context3 = dmtTextView3.getContext();
                            Intrinsics.checkNotNull(context3);
                            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, c0mysLIZ.LJIILIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i15, List payloads) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i15, payloads);
                        ShareChallengeContent shareChallengeContent = (ShareChallengeContent) item.LIZIZ;
                        if (shareChallengeContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareChallengeContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.O4;
                            if (dmtTextView3 != null) {
                                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f113c14);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{C1HGM.LIZ(shareChallengeContent.getUserCount())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView3.setText(str);
                            }
                            DmtTextView dmtTextView4 = this.P4;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setText(R.string.__res_0x7f113c13);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM526.LIZJ(false);
        linkedHashMap3.put(numValueOf28, abstractC1704780uM526);
        linkedHashMap2.put(Integer.valueOf(iLIZ14), "SimpleChallengeData");
        linkedHashMap2.put(Integer.valueOf(i14), "SimpleChallengeData");
        int iLIZ15 = LIZ();
        int i15 = iLIZ15 + 1;
        linkedHashMap.put(C0MK7.class, new Pair(Integer.valueOf(iLIZ15), Integer.valueOf(i15)));
        Integer numValueOf29 = Integer.valueOf(iLIZ15);
        AbstractC1704780uM5<C570280MId> abstractC1704780uM527 = new AbstractC1704780uM5<C570280MId>() { // from class: X.0Mex
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(19);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MK7>(itemView) { // from class: X.0MId
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.im_icon_share_challenge_default_opt);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 276));
                            this.V1.LJIIL(this.x);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            Context context = dmtTextView.getContext();
                            Intrinsics.checkNotNull(context);
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            Context context2 = dmtTextView2.getContext();
                            Intrinsics.checkNotNull(context2);
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i16, List payloads) throws Resources.NotFoundException {
                        List<C1746200vQt> listLJIIJJI;
                        UrlModel urlModel;
                        UrlModel urlModel2;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i16, payloads);
                        ShareChallengeContent shareChallengeContent = (ShareChallengeContent) item.LIZIZ;
                        if (shareChallengeContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareChallengeContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.O4;
                            if (dmtTextView3 != null) {
                                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f113c14);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{C1HGM.LIZ(shareChallengeContent.getUserCount())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView3.setText(str);
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            UrlModel urlModel3 = null;
                            if (c577040MdP != null) {
                                listLJIIJJI = c577040MdP.LJIIJJI();
                            } else {
                                listLJIIJJI = null;
                            }
                            if (listLJIIJJI != null && listLJIIJJI.size() > 2) {
                                ImFrescoHelper.LJIIIZ(listLJIIJJI.get(0), this.P4, null, null, null, false);
                                ImFrescoHelper.LJIIIZ(listLJIIJJI.get(1), this.Q4, null, null, null, false);
                                ImFrescoHelper.LJIIIZ(listLJIIJJI.get(2), this.R4, null, null, null, false);
                                return;
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(this.P4);
                            List<UrlModel> coverUrl = shareChallengeContent.getCoverUrl();
                            if (coverUrl != null) {
                                urlModel = coverUrl.get(0);
                            } else {
                                urlModel = null;
                            }
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ("cause_ShareChallengeViewHolder1");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.Q4);
                            List<UrlModel> coverUrl2 = shareChallengeContent.getCoverUrl();
                            if (coverUrl2 != null) {
                                urlModel2 = coverUrl2.get(1);
                            } else {
                                urlModel2 = null;
                            }
                            c555440Ljf2.LIZ.setUrlModel(urlModel2);
                            c555440Ljf2.LIZ("cause_ShareChallengeViewHolder2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                            C555440Ljf c555440Ljf3 = new C555440Ljf(this.R4);
                            List<UrlModel> coverUrl3 = shareChallengeContent.getCoverUrl();
                            if (coverUrl3 != null) {
                                urlModel3 = coverUrl3.get(2);
                            }
                            c555440Ljf3.LIZ.setUrlModel(urlModel3);
                            c555440Ljf3.LIZ("cause_ShareChallengeViewHolder3");
                            ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM527.LIZJ(true);
        linkedHashMap3.put(numValueOf29, abstractC1704780uM527);
        Integer numValueOf30 = Integer.valueOf(i15);
        AbstractC1704780uM5<C570280MId> abstractC1704780uM528 = new AbstractC1704780uM5<C570280MId>() { // from class: X.0Mex
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(19);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MK7>(itemView) { // from class: X.0MId
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.im_icon_share_challenge_default_opt);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 276));
                            this.V1.LJIIL(this.x);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            Context context = dmtTextView.getContext();
                            Intrinsics.checkNotNull(context);
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            Context context2 = dmtTextView2.getContext();
                            Intrinsics.checkNotNull(context2);
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i16, List payloads) throws Resources.NotFoundException {
                        List<C1746200vQt> listLJIIJJI;
                        UrlModel urlModel;
                        UrlModel urlModel2;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i16, payloads);
                        ShareChallengeContent shareChallengeContent = (ShareChallengeContent) item.LIZIZ;
                        if (shareChallengeContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareChallengeContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.O4;
                            if (dmtTextView3 != null) {
                                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f113c14);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{C1HGM.LIZ(shareChallengeContent.getUserCount())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView3.setText(str);
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            UrlModel urlModel3 = null;
                            if (c577040MdP != null) {
                                listLJIIJJI = c577040MdP.LJIIJJI();
                            } else {
                                listLJIIJJI = null;
                            }
                            if (listLJIIJJI != null && listLJIIJJI.size() > 2) {
                                ImFrescoHelper.LJIIIZ(listLJIIJJI.get(0), this.P4, null, null, null, false);
                                ImFrescoHelper.LJIIIZ(listLJIIJJI.get(1), this.Q4, null, null, null, false);
                                ImFrescoHelper.LJIIIZ(listLJIIJJI.get(2), this.R4, null, null, null, false);
                                return;
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(this.P4);
                            List<UrlModel> coverUrl = shareChallengeContent.getCoverUrl();
                            if (coverUrl != null) {
                                urlModel = coverUrl.get(0);
                            } else {
                                urlModel = null;
                            }
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ("cause_ShareChallengeViewHolder1");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.Q4);
                            List<UrlModel> coverUrl2 = shareChallengeContent.getCoverUrl();
                            if (coverUrl2 != null) {
                                urlModel2 = coverUrl2.get(1);
                            } else {
                                urlModel2 = null;
                            }
                            c555440Ljf2.LIZ.setUrlModel(urlModel2);
                            c555440Ljf2.LIZ("cause_ShareChallengeViewHolder2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                            C555440Ljf c555440Ljf3 = new C555440Ljf(this.R4);
                            List<UrlModel> coverUrl3 = shareChallengeContent.getCoverUrl();
                            if (coverUrl3 != null) {
                                urlModel3 = coverUrl3.get(2);
                            }
                            c555440Ljf3.LIZ.setUrlModel(urlModel3);
                            c555440Ljf3.LIZ("cause_ShareChallengeViewHolder3");
                            ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM528.LIZJ(false);
        linkedHashMap3.put(numValueOf30, abstractC1704780uM528);
        linkedHashMap2.put(Integer.valueOf(iLIZ15), "ChallengeData");
        linkedHashMap2.put(Integer.valueOf(i15), "ChallengeData");
        int iLIZ16 = LIZ();
        int i16 = iLIZ16 + 1;
        linkedHashMap.put(C0MU9.class, new Pair(Integer.valueOf(iLIZ16), Integer.valueOf(i16)));
        Integer numValueOf31 = Integer.valueOf(iLIZ16);
        AbstractC1704780uM5<C574700MZd> abstractC1704780uM529 = new AbstractC1704780uM5<C574700MZd>() { // from class: X.0Mf0
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1955;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(118);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MU9>(itemView) { // from class: X.0MZd
                    public DmtTextView M4;
                    public DmtTextView N4;
                    public SmartImageView O4;
                    public final AdapterController<Message> P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean G3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean R2(boolean z) {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void B3() {
                        super.B3();
                        String singleChatFromUserId = null;
                        if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                            SessionInfo sessionInfo = this.n4;
                            if (sessionInfo != null) {
                                singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                            c1849320y7D.LJJIFFI("to_user_id", singleChatFromUserId);
                            c1849320y7D.LJJIFFI("chat_type", "private");
                            c1849320y7D.LJJIFFI("event_type", "show");
                            C1866710yZG.LJFF("chat_exchange_answer_quick_forward", c1849320y7D.builder());
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.k5c);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.k5b);
                        this.O4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.k5a);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.P4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Subscribe(threadMode = ThreadMode.MAIN)
                    public final void onLockStatusUpdate(C574730MZg event) {
                        T t2;
                        Conversation conversationLJII;
                        ExchangeAnswerContent exchangeAnswerContent;
                        Intrinsics.checkNotNullParameter(event, "event");
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ) && (t2 = this.v2) != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(t2.LIZ.getConversationId())) != null && conversationLJII.isGroupChat() && (exchangeAnswerContent = (ExchangeAnswerContent) t2.LIZIZ) != null) {
                            o4(exchangeAnswerContent, t2.LIZ);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MZe
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                if (this.LIZLLL) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    public final void o4(ExchangeAnswerContent exchangeAnswerContent, Message message) {
                        String strLIZ;
                        int type = exchangeAnswerContent.getType();
                        if ((type == 11800 || type == 11801) && C1729600v07.LJIJJ(message, exchangeAnswerContent)) {
                            strLIZ = exchangeAnswerContent.getAnswer();
                        } else {
                            strLIZ = ImExchangeAnswerSetting.LIZ();
                        }
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            int iLIZIZ = UExKt.LIZIZ(112);
                            try {
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.cha61.exc13", "cal2tevlin2", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJFF("calculateTextViewLines error", false, false, false, 14);
                            }
                            if (new StaticLayout(strLIZ, dmtTextView.getPaint(), iLIZIZ, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount() <= 1) {
                                int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 15.5f);
                                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), iDip2Px, dmtTextView.getPaddingRight(), iDip2Px);
                            } else {
                                int iLIZIZ2 = UExKt.LIZIZ(12);
                                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), iLIZIZ2, dmtTextView.getPaddingRight(), iLIZIZ2);
                            }
                            dmtTextView.setText(strLIZ);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i17, List payloads) {
                        AnswerTransList answerTransList;
                        List<AnswerTrans> listLIZ;
                        int color;
                        C0MU9 item = (C0MU9) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i17, payloads);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS26S0200000_13(item, this, 96));
                        }
                        ExchangeAnswerContent exchangeAnswerContent = (ExchangeAnswerContent) item.LIZIZ;
                        if (exchangeAnswerContent != null) {
                            DmtTextView dmtTextView = this.M4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(exchangeAnswerContent.getQuestion());
                            }
                            o4(exchangeAnswerContent, item.LIZ);
                            Message message = item.LIZ;
                            AhaUtil.Companion.getClass();
                            float fLIZ = C1865690yXc.LIZ(12.0f);
                            if (exchangeAnswerContent.getBgId() != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setCornerRadius(fLIZ);
                                try {
                                    String bgColor = exchangeAnswerContent.getBgColor();
                                    if (bgColor != null) {
                                        color = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor)).intValue();
                                    } else {
                                        color = ImResUtilKt.getColor(R.color.__res_0x7f060f44);
                                    }
                                    gradientDrawable.setColor(color);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.cha61.exc13", "showCardBg", "java/lang/Exception", ProfileManager.VERSION);
                                    IMLog.i("showCardBg e: " + e);
                                }
                                String strLIZ = message.getLocalExt().get("exchange_answer_card_bg_url");
                                String str = strLIZ;
                                if (str == null || str.length() == 0) {
                                    IBusinessData iBusinessDataLJIIJ = StrategyConfigManager.LJIIJ(StrategyConfigManager.a, "answer_trans", null, 14);
                                    if ((iBusinessDataLJIIJ instanceof AnswerTransList) && (answerTransList = (AnswerTransList) iBusinessDataLJIIJ) != null && (listLIZ = answerTransList.LIZ()) != null) {
                                        Iterator<T> it = listLIZ.iterator();
                                        while (it.hasNext()) {
                                            List<BackgroundInfo> listLIZIZ = ((AnswerTrans) it.next()).LIZIZ();
                                            if (listLIZIZ != null) {
                                                for (BackgroundInfo backgroundInfo : listLIZIZ) {
                                                    if (Intrinsics.areEqual(backgroundInfo.getId(), exchangeAnswerContent.getBgId()) && backgroundInfo.LIZ() != null) {
                                                        strLIZ = backgroundInfo.LIZ();
                                                        Map<String, String> localExt = message.getLocalExt();
                                                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                                                        localExt.put("exchange_answer_card_bg_url", backgroundInfo.LIZ());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                String str2 = strLIZ;
                                if (str2 == null) {
                                    SmartImageView smartImageView = this.O4;
                                    if (smartImageView != null) {
                                        smartImageView.setImageDrawable(gradientDrawable);
                                        return;
                                    }
                                    return;
                                }
                                SmartImageView smartImageView2 = this.O4;
                                if (smartImageView2 != null) {
                                    smartImageView2.setBackgroundColor(0);
                                }
                                C555440Ljf c555440Ljf = new C555440Ljf(this.O4);
                                c555440Ljf.LIZ("cause_ExchangeAnswerCardViewHolder");
                                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                                builderNewBuilder.cornersRadius(fLIZ);
                                CircleOptions circleOptionsBuild = builderNewBuilder.build();
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LJJ = circleOptionsBuild;
                                frescoLoadParams.LJJIIJ = gradientDrawable;
                                frescoLoadParams.LJJIIZ = gradientDrawable;
                                frescoLoadParams.LIZLLL = str2;
                                ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
                                return;
                            }
                            try {
                                String bgColor2 = exchangeAnswerContent.getBgColor();
                                if (bgColor2 != null) {
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor2);
                                    SmartImageView smartImageView3 = this.O4;
                                    if (smartImageView3 != null) {
                                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                                        gradientDrawable2.setCornerRadius(fLIZ);
                                        gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                        smartImageView3.setImageDrawable(gradientDrawable2);
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.cha61.exc13", "showCardBg", "java/lang/Exception", ProfileManager.VERSION);
                                IMLog.i("showCardBg2 e: " + e2);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM529.LIZJ(true);
        linkedHashMap3.put(numValueOf31, abstractC1704780uM529);
        Integer numValueOf32 = Integer.valueOf(i16);
        AbstractC1704780uM5<C574700MZd> abstractC1704780uM530 = new AbstractC1704780uM5<C574700MZd>() { // from class: X.0Mf0
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1955;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(118);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MU9>(itemView) { // from class: X.0MZd
                    public DmtTextView M4;
                    public DmtTextView N4;
                    public SmartImageView O4;
                    public final AdapterController<Message> P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean G3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean R2(boolean z) {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void B3() {
                        super.B3();
                        String singleChatFromUserId = null;
                        if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                            SessionInfo sessionInfo = this.n4;
                            if (sessionInfo != null) {
                                singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                            c1849320y7D.LJJIFFI("to_user_id", singleChatFromUserId);
                            c1849320y7D.LJJIFFI("chat_type", "private");
                            c1849320y7D.LJJIFFI("event_type", "show");
                            C1866710yZG.LJFF("chat_exchange_answer_quick_forward", c1849320y7D.builder());
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.k5c);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.k5b);
                        this.O4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.k5a);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.P4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Subscribe(threadMode = ThreadMode.MAIN)
                    public final void onLockStatusUpdate(C574730MZg event) {
                        T t2;
                        Conversation conversationLJII;
                        ExchangeAnswerContent exchangeAnswerContent;
                        Intrinsics.checkNotNullParameter(event, "event");
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ) && (t2 = this.v2) != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(t2.LIZ.getConversationId())) != null && conversationLJII.isGroupChat() && (exchangeAnswerContent = (ExchangeAnswerContent) t2.LIZIZ) != null) {
                            o4(exchangeAnswerContent, t2.LIZ);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MZe
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                if (this.LIZLLL) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    public final void o4(ExchangeAnswerContent exchangeAnswerContent, Message message) {
                        String strLIZ;
                        int type = exchangeAnswerContent.getType();
                        if ((type == 11800 || type == 11801) && C1729600v07.LJIJJ(message, exchangeAnswerContent)) {
                            strLIZ = exchangeAnswerContent.getAnswer();
                        } else {
                            strLIZ = ImExchangeAnswerSetting.LIZ();
                        }
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            int iLIZIZ = UExKt.LIZIZ(112);
                            try {
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.cha61.exc13", "cal2tevlin2", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJFF("calculateTextViewLines error", false, false, false, 14);
                            }
                            if (new StaticLayout(strLIZ, dmtTextView.getPaint(), iLIZIZ, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount() <= 1) {
                                int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 15.5f);
                                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), iDip2Px, dmtTextView.getPaddingRight(), iDip2Px);
                            } else {
                                int iLIZIZ2 = UExKt.LIZIZ(12);
                                dmtTextView.setPadding(dmtTextView.getPaddingLeft(), iLIZIZ2, dmtTextView.getPaddingRight(), iLIZIZ2);
                            }
                            dmtTextView.setText(strLIZ);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i17, List payloads) {
                        AnswerTransList answerTransList;
                        List<AnswerTrans> listLIZ;
                        int color;
                        C0MU9 item = (C0MU9) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i17, payloads);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS26S0200000_13(item, this, 96));
                        }
                        ExchangeAnswerContent exchangeAnswerContent = (ExchangeAnswerContent) item.LIZIZ;
                        if (exchangeAnswerContent != null) {
                            DmtTextView dmtTextView = this.M4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(exchangeAnswerContent.getQuestion());
                            }
                            o4(exchangeAnswerContent, item.LIZ);
                            Message message = item.LIZ;
                            AhaUtil.Companion.getClass();
                            float fLIZ = C1865690yXc.LIZ(12.0f);
                            if (exchangeAnswerContent.getBgId() != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setCornerRadius(fLIZ);
                                try {
                                    String bgColor = exchangeAnswerContent.getBgColor();
                                    if (bgColor != null) {
                                        color = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor)).intValue();
                                    } else {
                                        color = ImResUtilKt.getColor(R.color.__res_0x7f060f44);
                                    }
                                    gradientDrawable.setColor(color);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.cha61.exc13", "showCardBg", "java/lang/Exception", ProfileManager.VERSION);
                                    IMLog.i("showCardBg e: " + e);
                                }
                                String strLIZ = message.getLocalExt().get("exchange_answer_card_bg_url");
                                String str = strLIZ;
                                if (str == null || str.length() == 0) {
                                    IBusinessData iBusinessDataLJIIJ = StrategyConfigManager.LJIIJ(StrategyConfigManager.a, "answer_trans", null, 14);
                                    if ((iBusinessDataLJIIJ instanceof AnswerTransList) && (answerTransList = (AnswerTransList) iBusinessDataLJIIJ) != null && (listLIZ = answerTransList.LIZ()) != null) {
                                        Iterator<T> it = listLIZ.iterator();
                                        while (it.hasNext()) {
                                            List<BackgroundInfo> listLIZIZ = ((AnswerTrans) it.next()).LIZIZ();
                                            if (listLIZIZ != null) {
                                                for (BackgroundInfo backgroundInfo : listLIZIZ) {
                                                    if (Intrinsics.areEqual(backgroundInfo.getId(), exchangeAnswerContent.getBgId()) && backgroundInfo.LIZ() != null) {
                                                        strLIZ = backgroundInfo.LIZ();
                                                        Map<String, String> localExt = message.getLocalExt();
                                                        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                                                        localExt.put("exchange_answer_card_bg_url", backgroundInfo.LIZ());
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                String str2 = strLIZ;
                                if (str2 == null) {
                                    SmartImageView smartImageView = this.O4;
                                    if (smartImageView != null) {
                                        smartImageView.setImageDrawable(gradientDrawable);
                                        return;
                                    }
                                    return;
                                }
                                SmartImageView smartImageView2 = this.O4;
                                if (smartImageView2 != null) {
                                    smartImageView2.setBackgroundColor(0);
                                }
                                C555440Ljf c555440Ljf = new C555440Ljf(this.O4);
                                c555440Ljf.LIZ("cause_ExchangeAnswerCardViewHolder");
                                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                                builderNewBuilder.cornersRadius(fLIZ);
                                CircleOptions circleOptionsBuild = builderNewBuilder.build();
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LJJ = circleOptionsBuild;
                                frescoLoadParams.LJJIIJ = gradientDrawable;
                                frescoLoadParams.LJJIIZ = gradientDrawable;
                                frescoLoadParams.LIZLLL = str2;
                                ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
                                return;
                            }
                            try {
                                String bgColor2 = exchangeAnswerContent.getBgColor();
                                if (bgColor2 != null) {
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bgColor2);
                                    SmartImageView smartImageView3 = this.O4;
                                    if (smartImageView3 != null) {
                                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                                        gradientDrawable2.setCornerRadius(fLIZ);
                                        gradientDrawable2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                        smartImageView3.setImageDrawable(gradientDrawable2);
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.cha61.exc13", "showCardBg", "java/lang/Exception", ProfileManager.VERSION);
                                IMLog.i("showCardBg2 e: " + e2);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM530.LIZJ(false);
        linkedHashMap3.put(numValueOf32, abstractC1704780uM530);
        linkedHashMap2.put(Integer.valueOf(iLIZ16), "ExchangeAnswerCardData");
        linkedHashMap2.put(Integer.valueOf(i16), "ExchangeAnswerCardData");
        int iLIZ17 = LIZ();
        int i17 = iLIZ17 + 1;
        linkedHashMap.put(C571980MOr.class, new Pair(Integer.valueOf(iLIZ17), Integer.valueOf(i17)));
        Integer numValueOf33 = Integer.valueOf(iLIZ17);
        AbstractC1704780uM5<C572030MOw> abstractC1704780uM531 = new AbstractC1704780uM5<C572030MOw>() { // from class: X.0Mg8
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ae;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C572030MOw(itemView);
            }
        };
        abstractC1704780uM531.LIZJ(true);
        linkedHashMap3.put(numValueOf33, abstractC1704780uM531);
        Integer numValueOf34 = Integer.valueOf(i17);
        AbstractC1704780uM5<C572030MOw> abstractC1704780uM532 = new AbstractC1704780uM5<C572030MOw>() { // from class: X.0Mg8
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ae;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C572030MOw(itemView);
            }
        };
        abstractC1704780uM532.LIZJ(false);
        linkedHashMap3.put(numValueOf34, abstractC1704780uM532);
        linkedHashMap2.put(Integer.valueOf(iLIZ17), "ChapterShareData");
        linkedHashMap2.put(Integer.valueOf(i17), "ChapterShareData");
        int iLIZ18 = LIZ();
        int i18 = iLIZ18 + 1;
        linkedHashMap.put(C0MKF.class, new Pair(Integer.valueOf(iLIZ18), Integer.valueOf(i18)));
        Integer numValueOf35 = Integer.valueOf(iLIZ18);
        AbstractC1704780uM5<C569490MFc> abstractC1704780uM533 = new AbstractC1704780uM5<C569490MFc>() { // from class: X.0Mf1
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(115);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C569490MFc(itemView);
            }
        };
        abstractC1704780uM533.LIZJ(true);
        linkedHashMap3.put(numValueOf35, abstractC1704780uM533);
        Integer numValueOf36 = Integer.valueOf(i18);
        AbstractC1704780uM5<C569490MFc> abstractC1704780uM534 = new AbstractC1704780uM5<C569490MFc>() { // from class: X.0Mf1
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(115);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C569490MFc(itemView);
            }
        };
        abstractC1704780uM534.LIZJ(false);
        linkedHashMap3.put(numValueOf36, abstractC1704780uM534);
        linkedHashMap2.put(Integer.valueOf(iLIZ18), "ChatWallpaperCardData");
        linkedHashMap2.put(Integer.valueOf(i18), "ChatWallpaperCardData");
        int iLIZ19 = LIZ();
        int i19 = iLIZ19 + 1;
        linkedHashMap.put(C0MLU.class, new Pair(Integer.valueOf(iLIZ19), Integer.valueOf(i19)));
        Integer numValueOf37 = Integer.valueOf(iLIZ19);
        AbstractC1704780uM5<ShareCloseFriendViewHolder> abstractC1704780uM535 = new AbstractC1704780uM5<ShareCloseFriendViewHolder>() { // from class: X.0MeO
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(108);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareCloseFriendViewHolder(itemView);
            }
        };
        abstractC1704780uM535.LIZJ(true);
        linkedHashMap3.put(numValueOf37, abstractC1704780uM535);
        Integer numValueOf38 = Integer.valueOf(i19);
        AbstractC1704780uM5<ShareCloseFriendViewHolder> abstractC1704780uM536 = new AbstractC1704780uM5<ShareCloseFriendViewHolder>() { // from class: X.0MeO
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(108);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareCloseFriendViewHolder(itemView);
            }
        };
        abstractC1704780uM536.LIZJ(false);
        linkedHashMap3.put(numValueOf38, abstractC1704780uM536);
        linkedHashMap2.put(Integer.valueOf(iLIZ19), "ShareCloseFriendData");
        linkedHashMap2.put(Integer.valueOf(i19), "ShareCloseFriendData");
        int iLIZ20 = LIZ();
        int i20 = iLIZ20 + 1;
        linkedHashMap.put(C0MKG.class, new Pair(Integer.valueOf(iLIZ20), Integer.valueOf(i20)));
        Integer numValueOf39 = Integer.valueOf(iLIZ20);
        AbstractC1704780uM5<C0MFE> abstractC1704780uM537 = new AbstractC1704780uM5<C0MFE>() { // from class: X.0Mf7
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b6;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(102);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MKG>(itemView) { // from class: X.0MFE
                    public TextView M4;
                    public TextView N4;
                    public View O4;
                    public C1732510v4o P4;
                    public Boolean Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        this.Q4 = null;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        super.onAttachedToWindow();
                        LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                        boolean zLIZ = C0MC4.LIZ(Z2(), this.C1);
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJIL(zLIZ ? 1 : 0, "is_visible");
                        C1866710yZG.LJFF("chat_favourite_folder_show", c1849320y7D.builder());
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d71);
                        this.O4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d73);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d72);
                        this.P4 = new C1732510v4o();
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            C1732510v4o c1732510v4o = this.P4;
                            if (c1732510v4o != null) {
                                View itemView2 = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                                C1732510v4o.LJ(c1732510v4o, itemView2, contentViewContainer);
                            }
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 286));
                        }
                        View view = this.O4;
                        if (view != null) {
                            Context context = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            if (ZoomUtils.LJIIIZ(context)) {
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                int i21 = view.getLayoutParams().width;
                                Context context2 = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                layoutParams.width = Math.min(i21, C1743720vMt.LIZ(-1, context2, false));
                                view.requestLayout();
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFO
                            public final /* synthetic */ Message LJIIIZ;
                            public final /* synthetic */ BaseContent LJIIJ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && (!(this instanceof C570260MIb))) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && (this instanceof C0MFT)) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = message;
                                this.LJIIJ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i21, List payloads) {
                        ShareCollectsContent shareCollectsContent;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i21, payloads);
                        BaseContent baseContent = this.C1;
                        if ((baseContent instanceof ShareCollectsContent) && (shareCollectsContent = (ShareCollectsContent) baseContent) != null) {
                            String strLIZ = C0FEA.LIZ(R.string.__res_0x7f114479);
                            TextView textView = this.M4;
                            if (textView != null) {
                                String collectsName = shareCollectsContent.getCollectsName();
                                if (collectsName != null) {
                                    strLIZ = collectsName;
                                }
                                textView.setText(strLIZ);
                            }
                            TextView textView2 = this.N4;
                            if (textView2 != null) {
                                String str = String.format(C0FEA.LIZ(R.string.__res_0x7f114478), Arrays.copyOf(new Object[]{Integer.valueOf(shareCollectsContent.getCollectsCount())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                textView2.setText(str);
                            }
                            LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                            boolean zLIZ = C0MC4.LIZ(item.LIZ, shareCollectsContent);
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(payloads);
                            Boolean bool = this.Q4;
                            if (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(zLIZ))) {
                                arrayList.add(0, "payload_tag_aweme_invalid");
                            }
                            this.Q4 = Boolean.valueOf(zLIZ);
                            C1732510v4o c1732510v4o = this.P4;
                            if (c1732510v4o != null) {
                                c1732510v4o.LIZ(this.itemView, item.LIZ, shareCollectsContent, arrayList);
                            }
                            if (!zLIZ) {
                                Q3();
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM537.LIZJ(true);
        linkedHashMap3.put(numValueOf39, abstractC1704780uM537);
        Integer numValueOf40 = Integer.valueOf(i20);
        AbstractC1704780uM5<C0MFE> abstractC1704780uM538 = new AbstractC1704780uM5<C0MFE>() { // from class: X.0Mf7
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b6;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(102);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MKG>(itemView) { // from class: X.0MFE
                    public TextView M4;
                    public TextView N4;
                    public View O4;
                    public C1732510v4o P4;
                    public Boolean Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        this.Q4 = null;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        super.onAttachedToWindow();
                        LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                        boolean zLIZ = C0MC4.LIZ(Z2(), this.C1);
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJIL(zLIZ ? 1 : 0, "is_visible");
                        C1866710yZG.LJFF("chat_favourite_folder_show", c1849320y7D.builder());
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d71);
                        this.O4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
                        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d73);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d72);
                        this.P4 = new C1732510v4o();
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            C1732510v4o c1732510v4o = this.P4;
                            if (c1732510v4o != null) {
                                View itemView2 = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                                C1732510v4o.LJ(c1732510v4o, itemView2, contentViewContainer);
                            }
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 286));
                        }
                        View view = this.O4;
                        if (view != null) {
                            Context context = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            if (ZoomUtils.LJIIIZ(context)) {
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                int i21 = view.getLayoutParams().width;
                                Context context2 = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                layoutParams.width = Math.min(i21, C1743720vMt.LIZ(-1, context2, false));
                                view.requestLayout();
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFO
                            public final /* synthetic */ Message LJIIIZ;
                            public final /* synthetic */ BaseContent LJIIJ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && (!(this instanceof C570260MIb))) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && (this instanceof C0MFT)) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = message;
                                this.LJIIJ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i21, List payloads) {
                        ShareCollectsContent shareCollectsContent;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i21, payloads);
                        BaseContent baseContent = this.C1;
                        if ((baseContent instanceof ShareCollectsContent) && (shareCollectsContent = (ShareCollectsContent) baseContent) != null) {
                            String strLIZ = C0FEA.LIZ(R.string.__res_0x7f114479);
                            TextView textView = this.M4;
                            if (textView != null) {
                                String collectsName = shareCollectsContent.getCollectsName();
                                if (collectsName != null) {
                                    strLIZ = collectsName;
                                }
                                textView.setText(strLIZ);
                            }
                            TextView textView2 = this.N4;
                            if (textView2 != null) {
                                String str = String.format(C0FEA.LIZ(R.string.__res_0x7f114478), Arrays.copyOf(new Object[]{Integer.valueOf(shareCollectsContent.getCollectsCount())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                textView2.setText(str);
                            }
                            LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                            boolean zLIZ = C0MC4.LIZ(item.LIZ, shareCollectsContent);
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(payloads);
                            Boolean bool = this.Q4;
                            if (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(zLIZ))) {
                                arrayList.add(0, "payload_tag_aweme_invalid");
                            }
                            this.Q4 = Boolean.valueOf(zLIZ);
                            C1732510v4o c1732510v4o = this.P4;
                            if (c1732510v4o != null) {
                                c1732510v4o.LIZ(this.itemView, item.LIZ, shareCollectsContent, arrayList);
                            }
                            if (!zLIZ) {
                                Q3();
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM538.LIZJ(false);
        linkedHashMap3.put(numValueOf40, abstractC1704780uM538);
        linkedHashMap2.put(Integer.valueOf(iLIZ20), "ShareCollectsData");
        linkedHashMap2.put(Integer.valueOf(i20), "ShareCollectsData");
        int iLIZ21 = LIZ();
        int i21 = iLIZ21 + 1;
        linkedHashMap.put(C0MK4.class, new Pair(Integer.valueOf(iLIZ21), Integer.valueOf(i21)));
        Integer numValueOf41 = Integer.valueOf(iLIZ21);
        AbstractC1704780uM5<C0MIF> abstractC1704780uM539 = new AbstractC1704780uM5<C0MIF>() { // from class: X.0Mf9
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1a98;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(13);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MIF(itemView);
            }
        };
        abstractC1704780uM539.LIZJ(true);
        linkedHashMap3.put(numValueOf41, abstractC1704780uM539);
        Integer numValueOf42 = Integer.valueOf(i21);
        AbstractC1704780uM5<C0MIF> abstractC1704780uM540 = new AbstractC1704780uM5<C0MIF>() { // from class: X.0Mf9
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1a98;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(13);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MIF(itemView);
            }
        };
        abstractC1704780uM540.LIZJ(false);
        linkedHashMap3.put(numValueOf42, abstractC1704780uM540);
        linkedHashMap2.put(Integer.valueOf(iLIZ21), "CommandShareData");
        linkedHashMap2.put(Integer.valueOf(i21), "CommandShareData");
        int iLIZ22 = LIZ();
        int i22 = iLIZ22 + 1;
        linkedHashMap.put(C571550MNa.class, new Pair(Integer.valueOf(iLIZ22), Integer.valueOf(i22)));
        Integer numValueOf43 = Integer.valueOf(iLIZ22);
        AbstractC1704780uM5<C571560MNb> abstractC1704780uM541 = new AbstractC1704780uM5<C571560MNb>() { // from class: X.0Mfh
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571560MNb(itemView);
            }
        };
        abstractC1704780uM541.LIZJ(true);
        linkedHashMap3.put(numValueOf43, abstractC1704780uM541);
        Integer numValueOf44 = Integer.valueOf(i22);
        AbstractC1704780uM5<C571560MNb> abstractC1704780uM542 = new AbstractC1704780uM5<C571560MNb>() { // from class: X.0Mfh
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571560MNb(itemView);
            }
        };
        abstractC1704780uM542.LIZJ(false);
        linkedHashMap3.put(numValueOf44, abstractC1704780uM542);
        linkedHashMap2.put(Integer.valueOf(iLIZ22), "CommentShareData");
        linkedHashMap2.put(Integer.valueOf(i22), "CommentShareData");
        int iLIZ23 = LIZ();
        int i23 = iLIZ23 + 1;
        linkedHashMap.put(C0MK5.class, new Pair(Integer.valueOf(iLIZ23), Integer.valueOf(i23)));
        Integer numValueOf45 = Integer.valueOf(iLIZ23);
        AbstractC1704780uM5<CommentViewHolder> abstractC1704780uM543 = new AbstractC1704780uM5<CommentViewHolder>() { // from class: X.0MeP
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1947;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(16);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new CommentViewHolder(itemView);
            }
        };
        abstractC1704780uM543.LIZJ(true);
        linkedHashMap3.put(numValueOf45, abstractC1704780uM543);
        Integer numValueOf46 = Integer.valueOf(i23);
        AbstractC1704780uM5<CommentViewHolder> abstractC1704780uM544 = new AbstractC1704780uM5<CommentViewHolder>() { // from class: X.0MeP
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1947;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(16);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new CommentViewHolder(itemView);
            }
        };
        abstractC1704780uM544.LIZJ(false);
        linkedHashMap3.put(numValueOf46, abstractC1704780uM544);
        linkedHashMap2.put(Integer.valueOf(iLIZ23), "CommentData");
        linkedHashMap2.put(Integer.valueOf(i23), "CommentData");
        int iLIZ24 = LIZ();
        int i24 = iLIZ24 + 1;
        linkedHashMap.put(C571650MNk.class, new Pair(Integer.valueOf(iLIZ24), Integer.valueOf(i24)));
        Integer numValueOf47 = Integer.valueOf(iLIZ24);
        AbstractC1704780uM5<HotspotCommentShareViewHolder> abstractC1704780uM545 = new AbstractC1704780uM5<HotspotCommentShareViewHolder>() { // from class: X.0MeQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b8;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(120);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new HotspotCommentShareViewHolder(itemView);
            }
        };
        abstractC1704780uM545.LIZJ(true);
        linkedHashMap3.put(numValueOf47, abstractC1704780uM545);
        Integer numValueOf48 = Integer.valueOf(i24);
        AbstractC1704780uM5<HotspotCommentShareViewHolder> abstractC1704780uM546 = new AbstractC1704780uM5<HotspotCommentShareViewHolder>() { // from class: X.0MeQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b8;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(120);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new HotspotCommentShareViewHolder(itemView);
            }
        };
        abstractC1704780uM546.LIZJ(false);
        linkedHashMap3.put(numValueOf48, abstractC1704780uM546);
        linkedHashMap2.put(Integer.valueOf(iLIZ24), "HotspotCommentShareData");
        linkedHashMap2.put(Integer.valueOf(i24), "HotspotCommentShareData");
        int iLIZ25 = LIZ();
        int i25 = iLIZ25 + 1;
        linkedHashMap.put(C0MN0.class, new Pair(Integer.valueOf(iLIZ25), Integer.valueOf(i25)));
        Integer numValueOf49 = Integer.valueOf(iLIZ25);
        AbstractC1704780uM5<C571490MMu> abstractC1704780uM547 = new AbstractC1704780uM5<C571490MMu>() { // from class: X.0MfC
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(71);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571540MMz>(itemView) { // from class: X.0MMu
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 293));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                            DmtTextView dmtTextView6 = this.P4;
                            if (dmtTextView6 != null) {
                                dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView6.getContext(), c0mysLIZ.LJIILIIL));
                            }
                        }
                    }

                    public final void o4(RemoteImageView remoteImageView, UrlModel urlModel, boolean z) {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        if (remoteImageView == null) {
                            return;
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                        } else {
                            c1746200vQt = null;
                        }
                        if (z && c1746200vQt != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_share_compilation_cover_opt);
                            c555440Ljf.LIZ("cause_ShareCompilationSimpleViewHolder1");
                            ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, c555440Ljf.LIZ, null, null, false);
                            return;
                        }
                        if (urlModel != null) {
                            C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                            c555440Ljf2.LIZ.setUrlModel(urlModel);
                            c555440Ljf2.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_share_compilation_cover_opt);
                            c555440Ljf2.LIZ("cause_ShareCompilationSimpleViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                            return;
                        }
                        C555440Ljf c555440Ljf3 = new C555440Ljf(remoteImageView);
                        c555440Ljf3.LIZ.LJ = R.drawable.im_share_compilation_cover_opt;
                        c555440Ljf3.LIZ("cause_ShareCompilationSimpleViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x0094 A[PHI: r3
                      0x0094: PHI (r3v4 java.lang.Long) = (r3v0 java.lang.Long), (r3v5 java.lang.Long) binds: [B:89:0x0156, B:38:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x00df  */
                    /* JADX WARN: Removed duplicated region for block: B:71:0x0120  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x014e  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x0151 A[PHI: r1 r3
                      0x0151: PHI (r1v5 java.lang.String) = (r1v17 java.lang.String), (r1v18 java.lang.String) binds: [B:40:0x0095, B:38:0x0092] A[DONT_GENERATE, DONT_INLINE]
                      0x0151: PHI (r3v1 java.lang.Long) = (r3v4 java.lang.Long), (r3v5 java.lang.Long) binds: [B:40:0x0095, B:38:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r18, int r19, java.util.List r20) {
                        /*
                            Method dump skipped, instructions count: 404
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571490MMu.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM547.LIZJ(true);
        linkedHashMap3.put(numValueOf49, abstractC1704780uM547);
        Integer numValueOf50 = Integer.valueOf(i25);
        AbstractC1704780uM5<C571490MMu> abstractC1704780uM548 = new AbstractC1704780uM5<C571490MMu>() { // from class: X.0MfC
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(71);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571540MMz>(itemView) { // from class: X.0MMu
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 293));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                            DmtTextView dmtTextView6 = this.P4;
                            if (dmtTextView6 != null) {
                                dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView6.getContext(), c0mysLIZ.LJIILIIL));
                            }
                        }
                    }

                    public final void o4(RemoteImageView remoteImageView, UrlModel urlModel, boolean z) {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        if (remoteImageView == null) {
                            return;
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                        } else {
                            c1746200vQt = null;
                        }
                        if (z && c1746200vQt != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_share_compilation_cover_opt);
                            c555440Ljf.LIZ("cause_ShareCompilationSimpleViewHolder1");
                            ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, c555440Ljf.LIZ, null, null, false);
                            return;
                        }
                        if (urlModel != null) {
                            C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                            c555440Ljf2.LIZ.setUrlModel(urlModel);
                            c555440Ljf2.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_share_compilation_cover_opt);
                            c555440Ljf2.LIZ("cause_ShareCompilationSimpleViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                            return;
                        }
                        C555440Ljf c555440Ljf3 = new C555440Ljf(remoteImageView);
                        c555440Ljf3.LIZ.LJ = R.drawable.im_share_compilation_cover_opt;
                        c555440Ljf3.LIZ("cause_ShareCompilationSimpleViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 404
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571490MMu.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM548.LIZJ(false);
        linkedHashMap3.put(numValueOf50, abstractC1704780uM548);
        linkedHashMap2.put(Integer.valueOf(iLIZ25), "SimpleCompilationData");
        linkedHashMap2.put(Integer.valueOf(i25), "SimpleCompilationData");
        int iLIZ26 = LIZ();
        int i26 = iLIZ26 + 1;
        linkedHashMap.put(C571540MMz.class, new Pair(Integer.valueOf(iLIZ26), Integer.valueOf(i26)));
        Integer numValueOf51 = Integer.valueOf(iLIZ26);
        AbstractC1704780uM5<C571510MMw> abstractC1704780uM549 = new AbstractC1704780uM5<C571510MMw>() { // from class: X.0MfA
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(71);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571540MMz>(itemView) { // from class: X.0MMw
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.content, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        if (ABIMExperienceOptPart1.LJFF()) {
                            RemoteImageView remoteImageView = this.M4;
                            if (remoteImageView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                                remoteImageView = null;
                            }
                            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                            if (hierarchy != null) {
                                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                            }
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 294));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    public final void p4(RemoteImageView remoteImageView, UrlModel urlModel) {
                        if (remoteImageView == null) {
                            return;
                        }
                        if (urlModel != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_share_compilation_cover_opt);
                            c555440Ljf.LIZ("cause_ShareCompilationViewHolder6");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            return;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                        c555440Ljf2.LIZ.LJ = R.drawable.im_share_compilation_cover_opt;
                        c555440Ljf2.LIZ("cause_ShareCompilationViewHolder7");
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:102:0x0213  */
                    /* JADX WARN: Removed duplicated region for block: B:135:0x028d  */
                    /* JADX WARN: Removed duplicated region for block: B:137:0x0290  */
                    /* JADX WARN: Removed duplicated region for block: B:147:0x02bb A[PHI: r11
                      0x02bb: PHI (r11v3 java.lang.Integer) = (r11v2 java.lang.Integer), (r11v9 java.lang.Integer) binds: [B:145:0x02b7, B:58:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:153:0x02c8  */
                    /* JADX WARN: Removed duplicated region for block: B:155:0x02cc  */
                    /* JADX WARN: Removed duplicated region for block: B:157:0x02d9  */
                    /* JADX WARN: Removed duplicated region for block: B:175:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x01a4  */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x01ae  */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x01f2  */
                    /* JADX WARN: Removed duplicated region for block: B:99:0x0204  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r24, int r25, java.util.List r26) {
                        /*
                            Method dump skipped, instructions count: 833
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571510MMw.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }

                    public final void o4(RemoteImageView remoteImageView, String str, UrlModel urlModel, int i27) {
                        if (str == null || remoteImageView == null) {
                            return;
                        }
                        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                        Intrinsics.checkNotNullExpressionValue(hierarchy, "getHierarchy(...)");
                        GenericDraweeHierarchy genericDraweeHierarchy = hierarchy;
                        if (RealTimeUpdateUtil.LJ(Z2(), str) && urlModel != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ("cause_ShareCompilationViewHolder4");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                            return;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                        c555440Ljf2.LIZ.LJ = R.drawable.im_ic_placeholder_attention;
                        c555440Ljf2.LIZ("cause_ShareCompilationViewHolder5");
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        remoteImageView.setBackground(RealTimeUpdateUtil.LIZJ(i27));
                        genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
                    }
                };
            }
        };
        abstractC1704780uM549.LIZJ(true);
        linkedHashMap3.put(numValueOf51, abstractC1704780uM549);
        Integer numValueOf52 = Integer.valueOf(i26);
        AbstractC1704780uM5<C571510MMw> abstractC1704780uM550 = new AbstractC1704780uM5<C571510MMw>() { // from class: X.0MfA
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(71);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571540MMz>(itemView) { // from class: X.0MMw
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.content, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        if (ABIMExperienceOptPart1.LJFF()) {
                            RemoteImageView remoteImageView = this.M4;
                            if (remoteImageView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                                remoteImageView = null;
                            }
                            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                            if (hierarchy != null) {
                                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                            }
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 294));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    public final void p4(RemoteImageView remoteImageView, UrlModel urlModel) {
                        if (remoteImageView == null) {
                            return;
                        }
                        if (urlModel != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_share_compilation_cover_opt);
                            c555440Ljf.LIZ("cause_ShareCompilationViewHolder6");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            return;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                        c555440Ljf2.LIZ.LJ = R.drawable.im_share_compilation_cover_opt;
                        c555440Ljf2.LIZ("cause_ShareCompilationViewHolder7");
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 833
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571510MMw.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }

                    public final void o4(RemoteImageView remoteImageView, String str, UrlModel urlModel, int i27) {
                        if (str == null || remoteImageView == null) {
                            return;
                        }
                        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
                        Intrinsics.checkNotNullExpressionValue(hierarchy, "getHierarchy(...)");
                        GenericDraweeHierarchy genericDraweeHierarchy = hierarchy;
                        if (RealTimeUpdateUtil.LJ(Z2(), str) && urlModel != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ("cause_ShareCompilationViewHolder4");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                            return;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                        c555440Ljf2.LIZ.LJ = R.drawable.im_ic_placeholder_attention;
                        c555440Ljf2.LIZ("cause_ShareCompilationViewHolder5");
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        remoteImageView.setBackground(RealTimeUpdateUtil.LIZJ(i27));
                        genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
                    }
                };
            }
        };
        abstractC1704780uM550.LIZJ(false);
        linkedHashMap3.put(numValueOf52, abstractC1704780uM550);
        linkedHashMap2.put(Integer.valueOf(iLIZ26), "CompilationData");
        linkedHashMap2.put(Integer.valueOf(i26), "CompilationData");
        int iLIZ27 = LIZ();
        int i27 = iLIZ27 + 1;
        linkedHashMap.put(C571470MMs.class, new Pair(Integer.valueOf(iLIZ27), Integer.valueOf(i27)));
        Integer numValueOf53 = Integer.valueOf(iLIZ27);
        AbstractC1704780uM5<C571390MMk> abstractC1704780uM551 = new AbstractC1704780uM5<C571390MMk>() { // from class: X.0MfD
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(86);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571480MMt>(itemView) { // from class: X.0MMk
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 295));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    public final void o4(UrlModel urlModel) {
                        RemoteImageView remoteImageView = null;
                        if (urlModel != null) {
                            RemoteImageView remoteImageView2 = this.M4;
                            if (remoteImageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                            } else {
                                remoteImageView = remoteImageView2;
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_playlet_icon_optimize);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_playlet_icon_optimize);
                            c555440Ljf.LIZ("cause_SharePlayletSimpleViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            return;
                        }
                        RemoteImageView remoteImageView3 = this.M4;
                        if (remoteImageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iconView");
                        } else {
                            remoteImageView = remoteImageView3;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                        c555440Ljf2.LIZ.LJ = R.drawable.im_ic_playlet_icon_optimize;
                        c555440Ljf2.LIZ("cause_SharePlayletSimpleViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8 A[PHI: r2
                      0x00a8: PHI (r2v4 java.lang.Long) = (r2v0 java.lang.Long), (r2v5 java.lang.Long) binds: [B:81:0x015c, B:37:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x00ec  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x012d  */
                    /* JADX WARN: Removed duplicated region for block: B:78:0x0155  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x0157 A[PHI: r1 r2
                      0x0157: PHI (r1v1 java.lang.String) = (r1v10 java.lang.String), (r1v11 java.lang.String) binds: [B:39:0x00aa, B:37:0x00a6] A[DONT_GENERATE, DONT_INLINE]
                      0x0157: PHI (r2v1 java.lang.Long) = (r2v4 java.lang.Long), (r2v5 java.lang.Long) binds: [B:39:0x00aa, B:37:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r18, int r19, java.util.List r20) {
                        /*
                            Method dump skipped, instructions count: 365
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571390MMk.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM551.LIZJ(true);
        linkedHashMap3.put(numValueOf53, abstractC1704780uM551);
        Integer numValueOf54 = Integer.valueOf(i27);
        AbstractC1704780uM5<C571390MMk> abstractC1704780uM552 = new AbstractC1704780uM5<C571390MMk>() { // from class: X.0MfD
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(86);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571480MMt>(itemView) { // from class: X.0MMk
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 295));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    public final void o4(UrlModel urlModel) {
                        RemoteImageView remoteImageView = null;
                        if (urlModel != null) {
                            RemoteImageView remoteImageView2 = this.M4;
                            if (remoteImageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("iconView");
                            } else {
                                remoteImageView = remoteImageView2;
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                            c555440Ljf.LIZ.setUrlModel(urlModel);
                            c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_playlet_icon_optimize);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_playlet_icon_optimize);
                            c555440Ljf.LIZ("cause_SharePlayletSimpleViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            return;
                        }
                        RemoteImageView remoteImageView3 = this.M4;
                        if (remoteImageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("iconView");
                        } else {
                            remoteImageView = remoteImageView3;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                        c555440Ljf2.LIZ.LJ = R.drawable.im_ic_playlet_icon_optimize;
                        c555440Ljf2.LIZ("cause_SharePlayletSimpleViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 365
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571390MMk.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM552.LIZJ(false);
        linkedHashMap3.put(numValueOf54, abstractC1704780uM552);
        linkedHashMap2.put(Integer.valueOf(iLIZ27), "SimplePlayletData");
        linkedHashMap2.put(Integer.valueOf(i27), "SimplePlayletData");
        int iLIZ28 = LIZ();
        int i28 = iLIZ28 + 1;
        linkedHashMap.put(C571480MMt.class, new Pair(Integer.valueOf(iLIZ28), Integer.valueOf(i28)));
        Integer numValueOf55 = Integer.valueOf(iLIZ28);
        AbstractC1704780uM5<C571430MMo> abstractC1704780uM553 = new AbstractC1704780uM5<C571430MMo>() { // from class: X.0MfB
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(86);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571480MMt>(itemView) { // from class: X.0MMo
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 296));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x0149  */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x01d7 A[PHI: r10
                      0x01d7: PHI (r10v4 java.lang.Integer) = (r10v3 java.lang.Integer), (r10v8 java.lang.Integer) binds: [B:89:0x01d3, B:36:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r19, int r20, java.util.List r21) {
                        /*
                            Method dump skipped, instructions count: 487
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571430MMo.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM553.LIZJ(true);
        linkedHashMap3.put(numValueOf55, abstractC1704780uM553);
        Integer numValueOf56 = Integer.valueOf(i28);
        AbstractC1704780uM5<C571430MMo> abstractC1704780uM554 = new AbstractC1704780uM5<C571430MMo>() { // from class: X.0MfB
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(86);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571480MMt>(itemView) { // from class: X.0MMo
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 296));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            DmtTextView dmtTextView2 = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            DmtTextView dmtTextView3 = this.N4;
                            if (dmtTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView3 = null;
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIIJJI));
                            DmtTextView dmtTextView4 = this.O4;
                            if (dmtTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView4 = null;
                            }
                            DmtTextView dmtTextView5 = this.O4;
                            if (dmtTextView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                            } else {
                                dmtTextView2 = dmtTextView5;
                            }
                            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 487
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571430MMo.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM554.LIZJ(false);
        linkedHashMap3.put(numValueOf56, abstractC1704780uM554);
        linkedHashMap2.put(Integer.valueOf(iLIZ28), "PlayletData");
        linkedHashMap2.put(Integer.valueOf(i28), "PlayletData");
        int iLIZ29 = LIZ();
        int i29 = iLIZ29 + 1;
        linkedHashMap.put(C0MKC.class, new Pair(Integer.valueOf(iLIZ29), Integer.valueOf(i29)));
        Integer numValueOf57 = Integer.valueOf(iLIZ29);
        AbstractC1704780uM5<C570340MIj> abstractC1704780uM555 = new AbstractC1704780uM5<C570340MIj>() { // from class: X.0MeR
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(28);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570330MIi<C0MKC>(itemView) { // from class: X.0MIj
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i30, List payloads) {
                        String strLIZ;
                        String strLIZ2;
                        String poiName;
                        String couponDesc;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i30, payloads);
                        ShareCouponContent shareCouponContent = (ShareCouponContent) item.LIZIZ;
                        DmtTextView dmtTextView = this.N4;
                        UrlModel merchantIconUrl = null;
                        if (dmtTextView != null) {
                            if (shareCouponContent != null) {
                                couponDesc = shareCouponContent.getCouponDesc();
                            } else {
                                couponDesc = null;
                            }
                            dmtTextView.setText(couponDesc);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            if (shareCouponContent != null) {
                                poiName = shareCouponContent.getPoiName();
                            } else {
                                poiName = null;
                            }
                            dmtTextView3.setText(poiName);
                        }
                        DmtTextView dmtTextView4 = this.P4;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setText(R.string.__res_0x7f113db2);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        if (shareCouponContent != null) {
                            merchantIconUrl = shareCouponContent.getMerchantIconUrl();
                        }
                        c555440Ljf.LIZ.setUrlModel(merchantIconUrl);
                        c555440Ljf.LIZ("cause_ShareCouponViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        if (shareCouponContent != null) {
                            if (this.u2) {
                                strLIZ = this.Z;
                                strLIZ2 = C0FQE.LIZ();
                                strLIZ2.toString();
                            } else {
                                strLIZ = C0FQE.LIZ();
                                strLIZ.toString();
                                strLIZ2 = this.Z;
                            }
                            HashMap map = new HashMap();
                            map.put("enter_from", "chat");
                            map.put("from_user_id", strLIZ2);
                            map.put("conversation_id", Z2().getConversationId());
                            map.put("to_user_id", strLIZ);
                            String poiId = shareCouponContent.getPoiId();
                            String str = "";
                            if (poiId == null) {
                                poiId = "";
                            }
                            map.put("poi_id", poiId);
                            String couponId = shareCouponContent.getCouponId();
                            if (couponId == null) {
                                couponId = "";
                            }
                            map.put("coupon_id", couponId);
                            String activityId = shareCouponContent.getActivityId();
                            if (activityId != null) {
                                str = activityId;
                            }
                            map.put("activity_id", str);
                            C1866710yZG.LJFF("show_receive_coupon_inner", map);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 133));
                        }
                        this.V1.LJIIL(this.x);
                    }
                };
            }
        };
        abstractC1704780uM555.LIZJ(true);
        linkedHashMap3.put(numValueOf57, abstractC1704780uM555);
        Integer numValueOf58 = Integer.valueOf(i29);
        AbstractC1704780uM5<C570340MIj> abstractC1704780uM556 = new AbstractC1704780uM5<C570340MIj>() { // from class: X.0MeR
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(28);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570330MIi<C0MKC>(itemView) { // from class: X.0MIj
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i30, List payloads) {
                        String strLIZ;
                        String strLIZ2;
                        String poiName;
                        String couponDesc;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i30, payloads);
                        ShareCouponContent shareCouponContent = (ShareCouponContent) item.LIZIZ;
                        DmtTextView dmtTextView = this.N4;
                        UrlModel merchantIconUrl = null;
                        if (dmtTextView != null) {
                            if (shareCouponContent != null) {
                                couponDesc = shareCouponContent.getCouponDesc();
                            } else {
                                couponDesc = null;
                            }
                            dmtTextView.setText(couponDesc);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            if (shareCouponContent != null) {
                                poiName = shareCouponContent.getPoiName();
                            } else {
                                poiName = null;
                            }
                            dmtTextView3.setText(poiName);
                        }
                        DmtTextView dmtTextView4 = this.P4;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setText(R.string.__res_0x7f113db2);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        if (shareCouponContent != null) {
                            merchantIconUrl = shareCouponContent.getMerchantIconUrl();
                        }
                        c555440Ljf.LIZ.setUrlModel(merchantIconUrl);
                        c555440Ljf.LIZ("cause_ShareCouponViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        if (shareCouponContent != null) {
                            if (this.u2) {
                                strLIZ = this.Z;
                                strLIZ2 = C0FQE.LIZ();
                                strLIZ2.toString();
                            } else {
                                strLIZ = C0FQE.LIZ();
                                strLIZ.toString();
                                strLIZ2 = this.Z;
                            }
                            HashMap map = new HashMap();
                            map.put("enter_from", "chat");
                            map.put("from_user_id", strLIZ2);
                            map.put("conversation_id", Z2().getConversationId());
                            map.put("to_user_id", strLIZ);
                            String poiId = shareCouponContent.getPoiId();
                            String str = "";
                            if (poiId == null) {
                                poiId = "";
                            }
                            map.put("poi_id", poiId);
                            String couponId = shareCouponContent.getCouponId();
                            if (couponId == null) {
                                couponId = "";
                            }
                            map.put("coupon_id", couponId);
                            String activityId = shareCouponContent.getActivityId();
                            if (activityId != null) {
                                str = activityId;
                            }
                            map.put("activity_id", str);
                            C1866710yZG.LJFF("show_receive_coupon_inner", map);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 133));
                        }
                        this.V1.LJIIL(this.x);
                    }
                };
            }
        };
        abstractC1704780uM556.LIZJ(false);
        linkedHashMap3.put(numValueOf58, abstractC1704780uM556);
        linkedHashMap2.put(Integer.valueOf(iLIZ29), "ShareCouponData");
        linkedHashMap2.put(Integer.valueOf(i29), "ShareCouponData");
        int iLIZ30 = LIZ();
        int i30 = iLIZ30 + 1;
        linkedHashMap.put(C573430MUg.class, new Pair(Integer.valueOf(iLIZ30), Integer.valueOf(i30)));
        Integer numValueOf59 = Integer.valueOf(iLIZ30);
        AbstractC1704780uM5<ShareEnterpriseViewHolder> abstractC1704780uM557 = new AbstractC1704780uM5<ShareEnterpriseViewHolder>() { // from class: X.0Me4
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b5;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareEnterpriseViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 415));
            }
        };
        abstractC1704780uM557.LIZJ(true);
        linkedHashMap3.put(numValueOf59, abstractC1704780uM557);
        Integer numValueOf60 = Integer.valueOf(i30);
        AbstractC1704780uM5<ShareEnterpriseViewHolder> abstractC1704780uM558 = new AbstractC1704780uM5<ShareEnterpriseViewHolder>() { // from class: X.0Me4
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b5;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareEnterpriseViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 415));
            }
        };
        abstractC1704780uM558.LIZJ(false);
        linkedHashMap3.put(numValueOf60, abstractC1704780uM558);
        linkedHashMap2.put(Integer.valueOf(iLIZ30), "ShareEnterpriseCouponData");
        linkedHashMap2.put(Integer.valueOf(i30), "ShareEnterpriseCouponData");
        int iLIZ31 = LIZ();
        int i31 = iLIZ31 + 1;
        linkedHashMap.put(C573440MUh.class, new Pair(Integer.valueOf(iLIZ31), Integer.valueOf(i31)));
        Integer numValueOf61 = Integer.valueOf(iLIZ31);
        AbstractC1704780uM5<C577080MdT> abstractC1704780uM559 = new AbstractC1704780uM5<C577080MdT>() { // from class: X.0Me6
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(80);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C577080MdT(itemView);
            }
        };
        abstractC1704780uM559.LIZJ(true);
        linkedHashMap3.put(numValueOf61, abstractC1704780uM559);
        Integer numValueOf62 = Integer.valueOf(i31);
        AbstractC1704780uM5<C577080MdT> abstractC1704780uM560 = new AbstractC1704780uM5<C577080MdT>() { // from class: X.0Me6
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(80);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C577080MdT(itemView);
            }
        };
        abstractC1704780uM560.LIZJ(false);
        linkedHashMap3.put(numValueOf62, abstractC1704780uM560);
        linkedHashMap2.put(Integer.valueOf(iLIZ31), "ShareFansCouponData");
        linkedHashMap2.put(Integer.valueOf(i31), "ShareFansCouponData");
        int iLIZ32 = LIZ();
        int i32 = iLIZ32 + 1;
        linkedHashMap.put(C0MUR.class, new Pair(Integer.valueOf(iLIZ32), Integer.valueOf(i32)));
        Integer numValueOf63 = Integer.valueOf(iLIZ32);
        AbstractC1704780uM5<GuideStickTopMsgViewHolder> abstractC1704780uM561 = new AbstractC1704780uM5<GuideStickTopMsgViewHolder>() { // from class: X.0Mfi
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1965;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GuideStickTopMsgViewHolder(itemView);
            }
        };
        abstractC1704780uM561.LIZJ(true);
        linkedHashMap3.put(numValueOf63, abstractC1704780uM561);
        Integer numValueOf64 = Integer.valueOf(i32);
        AbstractC1704780uM5<GuideStickTopMsgViewHolder> abstractC1704780uM562 = new AbstractC1704780uM5<GuideStickTopMsgViewHolder>() { // from class: X.0Mfi
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1965;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GuideStickTopMsgViewHolder(itemView);
            }
        };
        abstractC1704780uM562.LIZJ(false);
        linkedHashMap3.put(numValueOf64, abstractC1704780uM562);
        linkedHashMap2.put(Integer.valueOf(iLIZ32), "GuideStickTopMsgData");
        linkedHashMap2.put(Integer.valueOf(i32), "GuideStickTopMsgData");
        int iLIZ33 = LIZ();
        int i33 = iLIZ33 + 1;
        linkedHashMap.put(C0MKB.class, new Pair(Integer.valueOf(iLIZ33), Integer.valueOf(i33)));
        Integer numValueOf65 = Integer.valueOf(iLIZ33);
        AbstractC1704780uM5<C0MIP> abstractC1704780uM563 = new AbstractC1704780uM5<C0MIP>() { // from class: X.0MeS
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1992;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(103);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MIP(itemView);
            }
        };
        abstractC1704780uM563.LIZJ(true);
        linkedHashMap3.put(numValueOf65, abstractC1704780uM563);
        Integer numValueOf66 = Integer.valueOf(i33);
        AbstractC1704780uM5<C0MIP> abstractC1704780uM564 = new AbstractC1704780uM5<C0MIP>() { // from class: X.0MeS
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1992;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(103);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MIP(itemView);
            }
        };
        abstractC1704780uM564.LIZJ(false);
        linkedHashMap3.put(numValueOf66, abstractC1704780uM564);
        linkedHashMap2.put(Integer.valueOf(iLIZ33), "OfficialIdentityInfoData");
        linkedHashMap2.put(Integer.valueOf(i33), "OfficialIdentityInfoData");
        int iLIZ34 = LIZ();
        int i34 = iLIZ34 + 1;
        linkedHashMap.put(C0MON.class, new Pair(Integer.valueOf(iLIZ34), Integer.valueOf(i34)));
        Integer numValueOf67 = Integer.valueOf(iLIZ34);
        AbstractC1704780uM5<C0MOH> abstractC1704780uM565 = new AbstractC1704780uM5<C0MOH>() { // from class: X.0MeT
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19aa;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(103);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MOH(itemView);
            }
        };
        abstractC1704780uM565.LIZJ(true);
        linkedHashMap3.put(numValueOf67, abstractC1704780uM565);
        Integer numValueOf68 = Integer.valueOf(i34);
        AbstractC1704780uM5<C0MOH> abstractC1704780uM566 = new AbstractC1704780uM5<C0MOH>() { // from class: X.0MeT
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19aa;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(103);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MOH(itemView);
            }
        };
        abstractC1704780uM566.LIZJ(false);
        linkedHashMap3.put(numValueOf68, abstractC1704780uM566);
        linkedHashMap2.put(Integer.valueOf(iLIZ34), "ServiceIdentityInfoData");
        linkedHashMap2.put(Integer.valueOf(i34), "ServiceIdentityInfoData");
        int iLIZ35 = LIZ();
        int i35 = iLIZ35 + 1;
        linkedHashMap.put(C1703790uKU.class, new Pair(Integer.valueOf(iLIZ35), Integer.valueOf(i35)));
        Integer numValueOf69 = Integer.valueOf(iLIZ35);
        AbstractC1704780uM5<C1733940v77> abstractC1704780uM567 = new AbstractC1704780uM5<C1733940v77>() { // from class: X.0Mfj
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d18f7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(100);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1733940v77(itemView);
            }
        };
        abstractC1704780uM567.LIZJ(true);
        linkedHashMap3.put(numValueOf69, abstractC1704780uM567);
        Integer numValueOf70 = Integer.valueOf(i35);
        AbstractC1704780uM5<C1733940v77> abstractC1704780uM568 = new AbstractC1704780uM5<C1733940v77>() { // from class: X.0Mfj
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d18f7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(100);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1733940v77(itemView);
            }
        };
        abstractC1704780uM568.LIZJ(false);
        linkedHashMap3.put(numValueOf70, abstractC1704780uM568);
        linkedHashMap2.put(Integer.valueOf(iLIZ35), "DynamicCardData");
        linkedHashMap2.put(Integer.valueOf(i35), "DynamicCardData");
        int iLIZ36 = LIZ();
        int i36 = iLIZ36 + 1;
        linkedHashMap.put(C1730850v28.class, new Pair(Integer.valueOf(iLIZ36), Integer.valueOf(i36)));
        Integer numValueOf71 = Integer.valueOf(iLIZ36);
        AbstractC1704780uM5<GifViewHolder> abstractC1704780uM569 = new AbstractC1704780uM5<GifViewHolder>() { // from class: X.0MgQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1940;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                ((ViewGroup) itemView.findViewWithTag("nita_wrapper")).setClipChildren(false);
                return new GifViewHolder(itemView);
            }
        };
        abstractC1704780uM569.LIZJ(true);
        linkedHashMap3.put(numValueOf71, abstractC1704780uM569);
        Integer numValueOf72 = Integer.valueOf(i36);
        AbstractC1704780uM5<GifViewHolder> abstractC1704780uM570 = new AbstractC1704780uM5<GifViewHolder>() { // from class: X.0MgQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1940;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                ((ViewGroup) itemView.findViewWithTag("nita_wrapper")).setClipChildren(false);
                return new GifViewHolder(itemView);
            }
        };
        abstractC1704780uM570.LIZJ(false);
        linkedHashMap3.put(numValueOf72, abstractC1704780uM570);
        linkedHashMap2.put(Integer.valueOf(iLIZ36), "GifData");
        linkedHashMap2.put(Integer.valueOf(i36), "GifData");
        int iLIZ37 = LIZ();
        int i37 = iLIZ37 + 1;
        linkedHashMap.put(C573990MWk.class, new Pair(Integer.valueOf(iLIZ37), Integer.valueOf(i37)));
        Integer numValueOf73 = Integer.valueOf(iLIZ37);
        AbstractC1704780uM5<GifViewHolder> abstractC1704780uM571 = new AbstractC1704780uM5<GifViewHolder>() { // from class: X.0MgR
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1940;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(5);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                ((ViewGroup) itemView.findViewWithTag("nita_wrapper")).setClipChildren(false);
                return new GifViewHolder(itemView) { // from class: X.0uMS
                    public C1705000uMR q5;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.k4v, false, true, 2);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.q5 = new C1705000uMR((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lat));
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS71S0100000_34(this, 25));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0uIW
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIJJI() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i38, List list) {
                        r2((C1730850v28) splitDataEx, i38, list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder
                    /* renamed from: p4 */
                    public final void r2(C1730850v28 item, int i38, List<Object> payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i38, payloads);
                        if (!this.u2) {
                            Message message = LightCameraInteractiveHelper.LIZ;
                            if (!LightCameraInteractiveHelper.LJIIIZ(Z2()) && (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ())) {
                                if (this.q5 != null) {
                                    Message currentMessage = Z2();
                                    Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                                }
                                C1705000uMR c1705000uMR = this.q5;
                                if (c1705000uMR != null) {
                                    c1705000uMR.setVisibility(0);
                                }
                                C1705000uMR c1705000uMR2 = this.q5;
                                if (c1705000uMR2 != null) {
                                    c1705000uMR2.LIZJ(isWallpaperFinalSet());
                                }
                                C1705410uN6.LIZ(new C1705400uN5(6, Z2(), this.C1, this.n4));
                                return;
                            }
                        }
                        C1705000uMR c1705000uMR3 = this.q5;
                        if (c1705000uMR3 != null) {
                            c1705000uMR3.setVisibility(8);
                        }
                    }
                };
            }
        };
        abstractC1704780uM571.LIZJ(true);
        linkedHashMap3.put(numValueOf73, abstractC1704780uM571);
        Integer numValueOf74 = Integer.valueOf(i37);
        AbstractC1704780uM5<GifViewHolder> abstractC1704780uM572 = new AbstractC1704780uM5<GifViewHolder>() { // from class: X.0MgR
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1940;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(5);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                ((ViewGroup) itemView.findViewWithTag("nita_wrapper")).setClipChildren(false);
                return new GifViewHolder(itemView) { // from class: X.0uMS
                    public C1705000uMR q5;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.k4v, false, true, 2);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.q5 = new C1705000uMR((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lat));
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS71S0100000_34(this, 25));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0uIW
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIJJI() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i38, List list) {
                        r2((C1730850v28) splitDataEx, i38, list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder
                    /* renamed from: p4 */
                    public final void r2(C1730850v28 item, int i38, List<Object> payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i38, payloads);
                        if (!this.u2) {
                            Message message = LightCameraInteractiveHelper.LIZ;
                            if (!LightCameraInteractiveHelper.LJIIIZ(Z2()) && (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ())) {
                                if (this.q5 != null) {
                                    Message currentMessage = Z2();
                                    Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                                }
                                C1705000uMR c1705000uMR = this.q5;
                                if (c1705000uMR != null) {
                                    c1705000uMR.setVisibility(0);
                                }
                                C1705000uMR c1705000uMR2 = this.q5;
                                if (c1705000uMR2 != null) {
                                    c1705000uMR2.LIZJ(isWallpaperFinalSet());
                                }
                                C1705410uN6.LIZ(new C1705400uN5(6, Z2(), this.C1, this.n4));
                                return;
                            }
                        }
                        C1705000uMR c1705000uMR3 = this.q5;
                        if (c1705000uMR3 != null) {
                            c1705000uMR3.setVisibility(8);
                        }
                    }
                };
            }
        };
        abstractC1704780uM572.LIZJ(false);
        linkedHashMap3.put(numValueOf74, abstractC1704780uM572);
        linkedHashMap2.put(Integer.valueOf(iLIZ37), "ShootInteractiveGifData");
        linkedHashMap2.put(Integer.valueOf(i37), "ShootInteractiveGifData");
        int iLIZ38 = LIZ();
        int i38 = iLIZ38 + 1;
        linkedHashMap.put(C573980MWj.class, new Pair(Integer.valueOf(iLIZ38), Integer.valueOf(i38)));
        Integer numValueOf75 = Integer.valueOf(iLIZ38);
        AbstractC1704780uM5<XPlanGifViewHolder> abstractC1704780uM573 = new AbstractC1704780uM5<XPlanGifViewHolder>() { // from class: X.0MgS
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1940;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                ((ViewGroup) itemView.findViewWithTag("nita_wrapper")).setClipChildren(false);
                return new XPlanGifViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 418));
            }
        };
        abstractC1704780uM573.LIZJ(true);
        linkedHashMap3.put(numValueOf75, abstractC1704780uM573);
        Integer numValueOf76 = Integer.valueOf(i38);
        AbstractC1704780uM5<XPlanGifViewHolder> abstractC1704780uM574 = new AbstractC1704780uM5<XPlanGifViewHolder>() { // from class: X.0MgS
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1940;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                ((ViewGroup) itemView.findViewWithTag("nita_wrapper")).setClipChildren(false);
                return new XPlanGifViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 418));
            }
        };
        abstractC1704780uM574.LIZJ(false);
        linkedHashMap3.put(numValueOf76, abstractC1704780uM574);
        linkedHashMap2.put(Integer.valueOf(iLIZ38), "XPlanGifData");
        linkedHashMap2.put(Integer.valueOf(i38), "XPlanGifData");
        int iLIZ39 = LIZ();
        int i39 = iLIZ39 + 1;
        linkedHashMap.put(C0MV9.class, new Pair(Integer.valueOf(iLIZ39), Integer.valueOf(i39)));
        Integer numValueOf77 = Integer.valueOf(iLIZ39);
        AbstractC1704780uM5<C0MVW> abstractC1704780uM575 = new AbstractC1704780uM5<C0MVW>() { // from class: X.0MfE
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(64);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MV9>(itemView) { // from class: X.0MVW
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 298));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareGoodWindowV3Content shareGoodWindowV3Content;
                        super.onAttachedToWindow();
                        T t2 = this.v2;
                        if (t2 != 0 && (shareGoodWindowV3Content = (ShareGoodWindowV3Content) t2.LIZIZ) != null) {
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            InterfaceC1849290y7A shopping = platformAbility.getShopping();
                            String ecomShareTrackParams = shareGoodWindowV3Content.getEcomShareTrackParams();
                            platformAbility.getShopping().LJIL();
                            int conversationType = Z2().getConversationType();
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "shop", conversationId);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i40, List payloads) {
                        List<C1746200vQt> listLJIIJJI;
                        C1746200vQt c1746200vQt;
                        GenericDraweeHierarchy hierarchy;
                        Context context;
                        String name;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i40, payloads);
                        ShareGoodWindowV3Content shareGoodWindowV3Content = (ShareGoodWindowV3Content) item.LIZIZ;
                        DmtTextView dmtTextView = this.N4;
                        UrlModel avatar = null;
                        if (dmtTextView != null) {
                            Locale locale = Locale.getDefault();
                            DmtTextView dmtTextView2 = this.N4;
                            if (dmtTextView2 == null || (context = dmtTextView2.getContext()) == null) {
                                context = this.itemView.getContext();
                            }
                            String string = context.getString(R.string.__res_0x7f114069);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Object[] objArr = new Object[1];
                            if (shareGoodWindowV3Content != null) {
                                name = shareGoodWindowV3Content.getName();
                            } else {
                                name = null;
                            }
                            objArr[0] = name;
                            String str = String.format(locale, string, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView.setText(str);
                        }
                        DmtTextView dmtTextView3 = this.P4;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setVisibility(0);
                            dmtTextView3.setText(R.string.__res_0x7f114068);
                        }
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.im_img_im_store_placeholder);
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                            ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, null, null, false);
                            return;
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        if (shareGoodWindowV3Content != null) {
                            avatar = shareGoodWindowV3Content.getAvatar();
                        }
                        c555440Ljf.LIZ.setUrlModel(avatar);
                        c555440Ljf.LIZ("cause_ShareGoodsShopViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    }
                };
            }
        };
        abstractC1704780uM575.LIZJ(true);
        linkedHashMap3.put(numValueOf77, abstractC1704780uM575);
        Integer numValueOf78 = Integer.valueOf(i39);
        AbstractC1704780uM5<C0MVW> abstractC1704780uM576 = new AbstractC1704780uM5<C0MVW>() { // from class: X.0MfE
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(64);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MV9>(itemView) { // from class: X.0MVW
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 298));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareGoodWindowV3Content shareGoodWindowV3Content;
                        super.onAttachedToWindow();
                        T t2 = this.v2;
                        if (t2 != 0 && (shareGoodWindowV3Content = (ShareGoodWindowV3Content) t2.LIZIZ) != null) {
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            InterfaceC1849290y7A shopping = platformAbility.getShopping();
                            String ecomShareTrackParams = shareGoodWindowV3Content.getEcomShareTrackParams();
                            platformAbility.getShopping().LJIL();
                            int conversationType = Z2().getConversationType();
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "shop", conversationId);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i40, List payloads) {
                        List<C1746200vQt> listLJIIJJI;
                        C1746200vQt c1746200vQt;
                        GenericDraweeHierarchy hierarchy;
                        Context context;
                        String name;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i40, payloads);
                        ShareGoodWindowV3Content shareGoodWindowV3Content = (ShareGoodWindowV3Content) item.LIZIZ;
                        DmtTextView dmtTextView = this.N4;
                        UrlModel avatar = null;
                        if (dmtTextView != null) {
                            Locale locale = Locale.getDefault();
                            DmtTextView dmtTextView2 = this.N4;
                            if (dmtTextView2 == null || (context = dmtTextView2.getContext()) == null) {
                                context = this.itemView.getContext();
                            }
                            String string = context.getString(R.string.__res_0x7f114069);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Object[] objArr = new Object[1];
                            if (shareGoodWindowV3Content != null) {
                                name = shareGoodWindowV3Content.getName();
                            } else {
                                name = null;
                            }
                            objArr[0] = name;
                            String str = String.format(locale, string, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView.setText(str);
                        }
                        DmtTextView dmtTextView3 = this.P4;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setVisibility(0);
                            dmtTextView3.setText(R.string.__res_0x7f114068);
                        }
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.im_img_im_store_placeholder);
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                            ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, null, null, false);
                            return;
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        if (shareGoodWindowV3Content != null) {
                            avatar = shareGoodWindowV3Content.getAvatar();
                        }
                        c555440Ljf.LIZ.setUrlModel(avatar);
                        c555440Ljf.LIZ("cause_ShareGoodsShopViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    }
                };
            }
        };
        abstractC1704780uM576.LIZJ(false);
        linkedHashMap3.put(numValueOf78, abstractC1704780uM576);
        linkedHashMap2.put(Integer.valueOf(iLIZ39), "ShareGoodsShopData");
        linkedHashMap2.put(Integer.valueOf(i39), "ShareGoodsShopData");
        int iLIZ40 = LIZ();
        int i40 = iLIZ40 + 1;
        linkedHashMap.put(C0MVV.class, new Pair(Integer.valueOf(iLIZ40), Integer.valueOf(i40)));
        Integer numValueOf79 = Integer.valueOf(iLIZ40);
        AbstractC1704780uM5<C2249591CuY> abstractC1704780uM577 = new AbstractC1704780uM5<C2249591CuY>() { // from class: X.0MfW
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(61);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2249591CuY(itemView);
            }
        };
        abstractC1704780uM577.LIZJ(true);
        linkedHashMap3.put(numValueOf79, abstractC1704780uM577);
        Integer numValueOf80 = Integer.valueOf(i40);
        AbstractC1704780uM5<C2249591CuY> abstractC1704780uM578 = new AbstractC1704780uM5<C2249591CuY>() { // from class: X.0MfW
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19b7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(61);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2249591CuY(itemView);
            }
        };
        abstractC1704780uM578.LIZJ(false);
        linkedHashMap3.put(numValueOf80, abstractC1704780uM578);
        linkedHashMap2.put(Integer.valueOf(iLIZ40), "ShareGoodsData");
        linkedHashMap2.put(Integer.valueOf(i40), "ShareGoodsData");
        int iLIZ41 = LIZ();
        int i41 = iLIZ41 + 1;
        linkedHashMap.put(C0MVC.class, new Pair(Integer.valueOf(iLIZ41), Integer.valueOf(i41)));
        Integer numValueOf81 = Integer.valueOf(iLIZ41);
        AbstractC1704780uM5<C0MVX> abstractC1704780uM579 = new AbstractC1704780uM5<C0MVX>() { // from class: X.0MfF
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(62);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MVC>(itemView) { // from class: X.0MVX
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 299));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareGoodWindowContent shareGoodWindowContent;
                        super.onAttachedToWindow();
                        T t2 = this.v2;
                        if (t2 != 0 && (shareGoodWindowContent = (ShareGoodWindowContent) t2.LIZIZ) != null) {
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            InterfaceC1849290y7A shopping = platformAbility.getShopping();
                            String ecomShareTrackParams = shareGoodWindowContent.getEcomShareTrackParams();
                            platformAbility.getShopping().LJIJ();
                            int conversationType = Z2().getConversationType();
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "showcase", conversationId);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i42, List payloads) {
                        List<C1746200vQt> listLJIIJJI;
                        C1746200vQt c1746200vQt;
                        GenericDraweeHierarchy hierarchy;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i42, payloads);
                        ShareGoodWindowContent shareGoodWindowContent = (ShareGoodWindowContent) item.LIZIZ;
                        if (shareGoodWindowContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                Locale locale = Locale.getDefault();
                                String string = this.itemView.getContext().getString(R.string.__res_0x7f114065);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(locale, string, Arrays.copyOf(new Object[]{shareGoodWindowContent.getName()}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView.setText(str);
                            }
                            DmtTextView dmtTextView2 = this.P4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                                dmtTextView2.setText(R.string.__res_0x7f114064);
                            }
                            RemoteImageView remoteImageView = this.M4;
                            if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                                hierarchy.setPlaceholderImage(R.drawable.im_img_im_store_placeholder);
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, null, null, false);
                                return;
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                            c555440Ljf.LIZ.setUrlModel(shareGoodWindowContent.getAvatar());
                            c555440Ljf.LIZ("cause_ShareGoodsWindowViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM579.LIZJ(true);
        linkedHashMap3.put(numValueOf81, abstractC1704780uM579);
        Integer numValueOf82 = Integer.valueOf(i41);
        AbstractC1704780uM5<C0MVX> abstractC1704780uM580 = new AbstractC1704780uM5<C0MVX>() { // from class: X.0MfF
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(62);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MVC>(itemView) { // from class: X.0MVX
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 299));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareGoodWindowContent shareGoodWindowContent;
                        super.onAttachedToWindow();
                        T t2 = this.v2;
                        if (t2 != 0 && (shareGoodWindowContent = (ShareGoodWindowContent) t2.LIZIZ) != null) {
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            InterfaceC1849290y7A shopping = platformAbility.getShopping();
                            String ecomShareTrackParams = shareGoodWindowContent.getEcomShareTrackParams();
                            platformAbility.getShopping().LJIJ();
                            int conversationType = Z2().getConversationType();
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "showcase", conversationId);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i42, List payloads) {
                        List<C1746200vQt> listLJIIJJI;
                        C1746200vQt c1746200vQt;
                        GenericDraweeHierarchy hierarchy;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i42, payloads);
                        ShareGoodWindowContent shareGoodWindowContent = (ShareGoodWindowContent) item.LIZIZ;
                        if (shareGoodWindowContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                Locale locale = Locale.getDefault();
                                String string = this.itemView.getContext().getString(R.string.__res_0x7f114065);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(locale, string, Arrays.copyOf(new Object[]{shareGoodWindowContent.getName()}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView.setText(str);
                            }
                            DmtTextView dmtTextView2 = this.P4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                                dmtTextView2.setText(R.string.__res_0x7f114064);
                            }
                            RemoteImageView remoteImageView = this.M4;
                            if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                                hierarchy.setPlaceholderImage(R.drawable.im_img_im_store_placeholder);
                            }
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, null, null, false);
                                return;
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                            c555440Ljf.LIZ.setUrlModel(shareGoodWindowContent.getAvatar());
                            c555440Ljf.LIZ("cause_ShareGoodsWindowViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM580.LIZJ(false);
        linkedHashMap3.put(numValueOf82, abstractC1704780uM580);
        linkedHashMap2.put(Integer.valueOf(iLIZ41), "ShareGoodsWindowData");
        linkedHashMap2.put(Integer.valueOf(i41), "ShareGoodsWindowData");
        int iLIZ42 = LIZ();
        int i42 = iLIZ42 + 1;
        linkedHashMap.put(C0MMT.class, new Pair(Integer.valueOf(iLIZ42), Integer.valueOf(i42)));
        Integer numValueOf83 = Integer.valueOf(iLIZ42);
        AbstractC1704780uM5<C0MMO> abstractC1704780uM581 = new AbstractC1704780uM5<C0MMO>() { // from class: X.0MeX
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(99);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MMO(itemView);
            }
        };
        abstractC1704780uM581.LIZJ(true);
        linkedHashMap3.put(numValueOf83, abstractC1704780uM581);
        Integer numValueOf84 = Integer.valueOf(i42);
        AbstractC1704780uM5<C0MMO> abstractC1704780uM582 = new AbstractC1704780uM5<C0MMO>() { // from class: X.0MeX
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d194c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(99);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MMO(itemView);
            }
        };
        abstractC1704780uM582.LIZJ(false);
        linkedHashMap3.put(numValueOf84, abstractC1704780uM582);
        linkedHashMap2.put(Integer.valueOf(iLIZ42), "CreatorBatchManagementInviteData");
        linkedHashMap2.put(Integer.valueOf(i42), "CreatorBatchManagementInviteData");
        int iLIZ43 = LIZ();
        int i43 = iLIZ43 + 1;
        linkedHashMap.put(C573520MUp.class, new Pair(Integer.valueOf(iLIZ43), Integer.valueOf(i43)));
        Integer numValueOf85 = Integer.valueOf(iLIZ43);
        AbstractC1704780uM5<BasicViewHolder<C573520MUp>> abstractC1704780uM583 = new AbstractC1704780uM5<BasicViewHolder<C573520MUp>>() { // from class: X.0MeL
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9995);
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                int i44 = C1748710vUw.R4;
                return R.layout.__res_0x7f0d1919;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1748710vUw(itemView);
            }
        };
        abstractC1704780uM583.LIZJ(true);
        linkedHashMap3.put(numValueOf85, abstractC1704780uM583);
        Integer numValueOf86 = Integer.valueOf(i43);
        AbstractC1704780uM5<BasicViewHolder<C573520MUp>> abstractC1704780uM584 = new AbstractC1704780uM5<BasicViewHolder<C573520MUp>>() { // from class: X.0MeL
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9995);
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                int i44 = C1748710vUw.R4;
                return R.layout.__res_0x7f0d1919;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1748710vUw(itemView);
            }
        };
        abstractC1704780uM584.LIZJ(false);
        linkedHashMap3.put(numValueOf86, abstractC1704780uM584);
        linkedHashMap2.put(Integer.valueOf(iLIZ43), "InviteData");
        linkedHashMap2.put(Integer.valueOf(i43), "InviteData");
        int iLIZ44 = LIZ();
        int i44 = iLIZ44 + 1;
        linkedHashMap.put(C0MP4.class, new Pair(Integer.valueOf(iLIZ44), Integer.valueOf(i44)));
        Integer numValueOf87 = Integer.valueOf(iLIZ44);
        AbstractC1704780uM5<C1712830uZ4> abstractC1704780uM585 = new AbstractC1704780uM5<C1712830uZ4>() { // from class: X.0MeJ
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195e;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1011, 1002, 9997, 1010}).iterator();
                while (it.hasNext()) {
                    if (C1731250v2m.LIZIZ(((Number) it.next()).intValue())) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1712830uZ4(itemView);
            }
        };
        abstractC1704780uM585.LIZJ(true);
        linkedHashMap3.put(numValueOf87, abstractC1704780uM585);
        Integer numValueOf88 = Integer.valueOf(i44);
        AbstractC1704780uM5<C1712830uZ4> abstractC1704780uM586 = new AbstractC1704780uM5<C1712830uZ4>() { // from class: X.0MeJ
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195e;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1011, 1002, 9997, 1010}).iterator();
                while (it.hasNext()) {
                    if (C1731250v2m.LIZIZ(((Number) it.next()).intValue())) {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1712830uZ4(itemView);
            }
        };
        abstractC1704780uM586.LIZJ(false);
        linkedHashMap3.put(numValueOf88, abstractC1704780uM586);
        linkedHashMap2.put(Integer.valueOf(iLIZ44), "GreetMessageData");
        linkedHashMap2.put(Integer.valueOf(i44), "GreetMessageData");
        int iLIZ45 = LIZ();
        int i45 = iLIZ45 + 1;
        linkedHashMap.put(C0MTF.class, new Pair(Integer.valueOf(iLIZ45), Integer.valueOf(i45)));
        Integer numValueOf89 = Integer.valueOf(iLIZ45);
        AbstractC1704780uM5<C0MV5> abstractC1704780uM587 = new AbstractC1704780uM5<C0MV5>() { // from class: X.0MeV
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1903;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1004);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTF>(itemView) { // from class: X.0MV5
                    public ImageView M4;
                    public DmtTextView N4;
                    public RichTextSpanInterceptNoTextView O4;
                    public View P4;
                    public final C1722340uoP Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.zub), "findViewById(...)");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.tv_title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.tv_content);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (RichTextSpanInterceptNoTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.evc);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.P4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        View viewH2 = H2(R.id.content);
                        Context context = itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        this.Q4 = new C1722340uoP((RecyclerView) InjectionViewModelKt.LIZIZ(context, "recycler_view"), itemView, viewH2);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (msg.isSelf()) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZ(this.Q4);
                            }
                        } else {
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                        }
                        DmtTextView dmtTextView = this.N4;
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = null;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                            dmtTextView = null;
                        }
                        DmtTextView dmtTextView2 = this.N4;
                        if (dmtTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                            dmtTextView2 = null;
                        }
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIJJLI));
                        View view = this.P4;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("divider");
                            view = null;
                        }
                        view.setBackgroundResource(c0mysLIZ.LJIL);
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.O4;
                        if (richTextSpanInterceptNoTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                            richTextSpanInterceptNoTextView2 = null;
                        }
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.O4;
                        if (richTextSpanInterceptNoTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                        } else {
                            richTextSpanInterceptNoTextView = richTextSpanInterceptNoTextView3;
                        }
                        richTextSpanInterceptNoTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(richTextSpanInterceptNoTextView.getContext(), c0mysLIZ.LIZLLL));
                        ContentViewContainer contentViewContainer3 = this.x;
                        if (contentViewContainer3 != null) {
                            contentViewContainer3.LIZJ(true);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i46, List payloads) {
                        FixWidthFrameLayout fixWidthFrameLayout;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i46, payloads);
                        GroupAnnouncementContent groupAnnouncementContent = (GroupAnnouncementContent) item.LIZIZ;
                        ImageView imageView = null;
                        if (groupAnnouncementContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                                dmtTextView = null;
                            }
                            dmtTextView.setText(groupAnnouncementContent.getTitle());
                            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(item.LIZIZ());
                            int i47 = c0mysLIZ.LJIILL;
                            boolean z = c0mysLIZ.LJIILLIIL;
                            T t2 = item.LIZIZ;
                            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent");
                            if (((GroupAnnouncementContent) t2).getLinkContent() != null) {
                                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.O4;
                                if (richTextSpanInterceptNoTextView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                    richTextSpanInterceptNoTextView = null;
                                }
                                T t3 = item.LIZIZ;
                                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent");
                                C574510MYk.LIZ(richTextSpanInterceptNoTextView, ((GroupAnnouncementContent) t3).getLinkContent(), null, z, i47);
                            } else {
                                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.O4;
                                if (richTextSpanInterceptNoTextView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                    richTextSpanInterceptNoTextView2 = null;
                                }
                                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.O4;
                                if (richTextSpanInterceptNoTextView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                    richTextSpanInterceptNoTextView3 = null;
                                }
                                richTextSpanInterceptNoTextView2.setText(C20848916bU.LJIIJ(richTextSpanInterceptNoTextView3, groupAnnouncementContent.getAnnouncement(), W2(), i47, z));
                            }
                            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView4 = this.O4;
                            if (richTextSpanInterceptNoTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                richTextSpanInterceptNoTextView4 = null;
                            }
                            richTextSpanInterceptNoTextView4.requestLayout();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                            fixWidthFrameLayout.setForceDoubleMargin(true);
                        }
                        if (!TiktokSkinHelper.isNightMode() && !this.u2) {
                            ImageView imageView2 = this.M4;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("icon");
                            } else {
                                imageView = imageView2;
                            }
                            imageView.setImageResource(R.drawable.im_icon_group_announcement_msg_dark);
                            return;
                        }
                        ImageView imageView3 = this.M4;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("icon");
                        } else {
                            imageView = imageView3;
                        }
                        imageView.setImageResource(R.drawable.im_icon_group_announcement_msg);
                    }
                };
            }
        };
        abstractC1704780uM587.LIZJ(true);
        linkedHashMap3.put(numValueOf89, abstractC1704780uM587);
        Integer numValueOf90 = Integer.valueOf(i45);
        AbstractC1704780uM5<C0MV5> abstractC1704780uM588 = new AbstractC1704780uM5<C0MV5>() { // from class: X.0MeV
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1903;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1004);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTF>(itemView) { // from class: X.0MV5
                    public ImageView M4;
                    public DmtTextView N4;
                    public RichTextSpanInterceptNoTextView O4;
                    public View P4;
                    public final C1722340uoP Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.zub), "findViewById(...)");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.tv_title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.tv_content);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (RichTextSpanInterceptNoTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.evc);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.P4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        View viewH2 = H2(R.id.content);
                        Context context = itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        this.Q4 = new C1722340uoP((RecyclerView) InjectionViewModelKt.LIZIZ(context, "recycler_view"), itemView, viewH2);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (msg.isSelf()) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZ(this.Q4);
                            }
                        } else {
                            ContentViewContainer contentViewContainer2 = this.x;
                            if (contentViewContainer2 != null) {
                                contentViewContainer2.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                        }
                        DmtTextView dmtTextView = this.N4;
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = null;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                            dmtTextView = null;
                        }
                        DmtTextView dmtTextView2 = this.N4;
                        if (dmtTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                            dmtTextView2 = null;
                        }
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIJJLI));
                        View view = this.P4;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("divider");
                            view = null;
                        }
                        view.setBackgroundResource(c0mysLIZ.LJIL);
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.O4;
                        if (richTextSpanInterceptNoTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                            richTextSpanInterceptNoTextView2 = null;
                        }
                        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.O4;
                        if (richTextSpanInterceptNoTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                        } else {
                            richTextSpanInterceptNoTextView = richTextSpanInterceptNoTextView3;
                        }
                        richTextSpanInterceptNoTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(richTextSpanInterceptNoTextView.getContext(), c0mysLIZ.LIZLLL));
                        ContentViewContainer contentViewContainer3 = this.x;
                        if (contentViewContainer3 != null) {
                            contentViewContainer3.LIZJ(true);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i46, List payloads) {
                        FixWidthFrameLayout fixWidthFrameLayout;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i46, payloads);
                        GroupAnnouncementContent groupAnnouncementContent = (GroupAnnouncementContent) item.LIZIZ;
                        ImageView imageView = null;
                        if (groupAnnouncementContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                                dmtTextView = null;
                            }
                            dmtTextView.setText(groupAnnouncementContent.getTitle());
                            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(item.LIZIZ());
                            int i47 = c0mysLIZ.LJIILL;
                            boolean z = c0mysLIZ.LJIILLIIL;
                            T t2 = item.LIZIZ;
                            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent");
                            if (((GroupAnnouncementContent) t2).getLinkContent() != null) {
                                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.O4;
                                if (richTextSpanInterceptNoTextView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                    richTextSpanInterceptNoTextView = null;
                                }
                                T t3 = item.LIZIZ;
                                Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent");
                                C574510MYk.LIZ(richTextSpanInterceptNoTextView, ((GroupAnnouncementContent) t3).getLinkContent(), null, z, i47);
                            } else {
                                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView2 = this.O4;
                                if (richTextSpanInterceptNoTextView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                    richTextSpanInterceptNoTextView2 = null;
                                }
                                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView3 = this.O4;
                                if (richTextSpanInterceptNoTextView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                    richTextSpanInterceptNoTextView3 = null;
                                }
                                richTextSpanInterceptNoTextView2.setText(C20848916bU.LJIIJ(richTextSpanInterceptNoTextView3, groupAnnouncementContent.getAnnouncement(), W2(), i47, z));
                            }
                            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView4 = this.O4;
                            if (richTextSpanInterceptNoTextView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                                richTextSpanInterceptNoTextView4 = null;
                            }
                            richTextSpanInterceptNoTextView4.requestLayout();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FixWidthFrameLayout) && (fixWidthFrameLayout = (FixWidthFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                            fixWidthFrameLayout.setForceDoubleMargin(true);
                        }
                        if (!TiktokSkinHelper.isNightMode() && !this.u2) {
                            ImageView imageView2 = this.M4;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("icon");
                            } else {
                                imageView = imageView2;
                            }
                            imageView.setImageResource(R.drawable.im_icon_group_announcement_msg_dark);
                            return;
                        }
                        ImageView imageView3 = this.M4;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("icon");
                        } else {
                            imageView = imageView3;
                        }
                        imageView.setImageResource(R.drawable.im_icon_group_announcement_msg);
                    }
                };
            }
        };
        abstractC1704780uM588.LIZJ(false);
        linkedHashMap3.put(numValueOf90, abstractC1704780uM588);
        linkedHashMap2.put(Integer.valueOf(iLIZ45), "AnnouncementData");
        linkedHashMap2.put(Integer.valueOf(i45), "AnnouncementData");
        int iLIZ46 = LIZ();
        int i46 = iLIZ46 + 1;
        linkedHashMap.put(C0MTI.class, new Pair(Integer.valueOf(iLIZ46), Integer.valueOf(i46)));
        Integer numValueOf91 = Integer.valueOf(iLIZ46);
        AbstractC1704780uM5<GroupMuteGuideViewHolder> abstractC1704780uM589 = new AbstractC1704780uM5<GroupMuteGuideViewHolder>() { // from class: X.0MeY
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1012);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GroupMuteGuideViewHolder(itemView);
            }
        };
        abstractC1704780uM589.LIZJ(true);
        linkedHashMap3.put(numValueOf91, abstractC1704780uM589);
        Integer numValueOf92 = Integer.valueOf(i46);
        AbstractC1704780uM5<GroupMuteGuideViewHolder> abstractC1704780uM590 = new AbstractC1704780uM5<GroupMuteGuideViewHolder>() { // from class: X.0MeY
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1012);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GroupMuteGuideViewHolder(itemView);
            }
        };
        abstractC1704780uM590.LIZJ(false);
        linkedHashMap3.put(numValueOf92, abstractC1704780uM590);
        linkedHashMap2.put(Integer.valueOf(iLIZ46), "GroupMuteGuideData");
        linkedHashMap2.put(Integer.valueOf(i46), "GroupMuteGuideData");
        int iLIZ47 = LIZ();
        int i47 = iLIZ47 + 1;
        linkedHashMap.put(C0MXD.class, new Pair(Integer.valueOf(iLIZ47), Integer.valueOf(i47)));
        Integer numValueOf93 = Integer.valueOf(iLIZ47);
        AbstractC1704780uM5<C581140Mk1> abstractC1704780uM591 = new AbstractC1704780uM5<C581140Mk1>() { // from class: X.0Mfo
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1960;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1001);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MXD>(itemView) { // from class: X.0Mk1
                    public final ChatListStillServiceLogic M4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        Message message;
                        GroupNoticeContent groupNoticeContent;
                        String enterFromForMob;
                        super.onAttachedToWindow();
                        BaseContent baseContent = this.C1;
                        Message message2 = null;
                        if ((baseContent instanceof GroupNoticeContent) && (groupNoticeContent = (GroupNoticeContent) baseContent) != null) {
                            int type = groupNoticeContent.getType();
                            if (type != 225) {
                                switch (type) {
                                    case 100122:
                                        C1854550yFe.LJLJJLL("admin");
                                        break;
                                    case 100123:
                                        C1854550yFe.LJLJJLL("announce");
                                        break;
                                }
                            } else {
                                SessionInfo sessionInfo = this.n4;
                                if (sessionInfo == null || (enterFromForMob = sessionInfo.getEnterFromForMob()) == null) {
                                    enterFromForMob = "";
                                }
                                C1854550yFe.LJJJLL(enterFromForMob, "show");
                            }
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            SystemNoticeMobHelper.LJ(Z2(), groupNoticeContent, new ALambdaS138S1100000_13(groupNoticeContent, conversationId, 19));
                        }
                        T t2 = this.v2;
                        if (t2 != 0 && (message = t2.LIZ) != null && CommonExtKt.LJI(message)) {
                            T t3 = this.v2;
                            if (t3 != 0) {
                                message2 = t3.LIZ;
                            }
                            C1854550yFe.LJLLJ(message2, this.n4);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final int a3(Message message) {
                        if (message != null) {
                            return 0;
                        }
                        return b3(2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Context context = itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        this.M4 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context, ChatListStillServiceLogic.class, RipsScene.ChatRoom);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchLinearLayout interceptTouchLinearLayout = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
                        if (interceptTouchLinearLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchLinearLayout.setIntercept(z);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void l4(C1702080uHj c1702080uHj) {
                        super.l4(c1702080uHj);
                        if (IMExperienceOpt.LIZ(9)) {
                            MsgTimeLayout msgTimeLayout = this.u;
                            if (msgTimeLayout != null) {
                                msgTimeLayout.setTimeTvMarginBottom(12);
                                return;
                            }
                            return;
                        }
                        MsgTimeLayout msgTimeLayout2 = this.u;
                        if (msgTimeLayout2 == null) {
                            return;
                        }
                        msgTimeLayout2.setTimeTvMarginBottom(14);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final int c3(Message message, boolean z) {
                        int iIntValue;
                        Integer num;
                        if (message != null) {
                            return d3(6);
                        }
                        int iD3 = d3(7);
                        ChatListStillServiceLogic chatListStillServiceLogic = this.M4;
                        if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        return iD3 + iIntValue;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i48, List payloads) throws Resources.NotFoundException {
                        boolean zContainsKey;
                        int i49;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i48, payloads);
                        GroupNoticeContent groupNoticeContent = (GroupNoticeContent) item.LIZIZ;
                        if (groupNoticeContent != null) {
                            Map<String, String> ext = Z2().getExt();
                            if (ext != null) {
                                zContainsKey = ext.containsKey("group_notice_show");
                            } else {
                                zContainsKey = false;
                            }
                            groupNoticeContent.setHasShow(zContainsKey);
                            if (!groupNoticeContent.getHasShow() && ImAddOrUpdateMsgOptExperiment.LIZ()) {
                                Map<String, String> localExt = Z2().getLocalExt();
                                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                                groupNoticeContent.setHasShow(localExt.containsKey("group_notice_show"));
                            }
                            boolean zIsWallpaperFinalSet = isWallpaperFinalSet();
                            int iLJI = MessageViewHelper.LJI(this.itemView.getContext(), zIsWallpaperFinalSet);
                            if (zIsWallpaperFinalSet) {
                                DmtTextView dmtTextView = this.s;
                                if (dmtTextView != null) {
                                    dmtTextView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
                                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
                                    ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    marginLayoutParams.leftMargin = UnitUtils.dp2px(40.0d);
                                    marginLayoutParams.rightMargin = UnitUtils.dp2px(40.0d);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
                                    int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
                                    int iDip2Px2 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 10.0f);
                                    dmtTextView.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
                                }
                            } else {
                                DmtTextView dmtTextView2 = this.s;
                                if (dmtTextView2 != null) {
                                    dmtTextView2.setBackgroundResource(0);
                                    Context context = this.itemView.getContext();
                                    if (C581150Mk2.LIZ) {
                                        i49 = R.color.__res_0x7f060198;
                                    } else {
                                        i49 = R.color.__res_0x7f060187;
                                    }
                                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i49));
                                    ViewGroup.LayoutParams layoutParams2 = dmtTextView2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                    marginLayoutParams2.leftMargin = UnitUtils.dp2px(40.0d);
                                    marginLayoutParams2.rightMargin = UnitUtils.dp2px(40.0d);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, marginLayoutParams2);
                                    int iDip2Px3 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
                                    int iDip2Px4 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 10.0f);
                                    dmtTextView2.setPadding(iDip2Px4, iDip2Px3, iDip2Px4, iDip2Px3);
                                }
                            }
                            DmtTextView dmtTextView3 = this.s;
                            if (dmtTextView3 != null) {
                                IMViewExtKt.setTopMargin(dmtTextView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            DmtTextView dmtTextView4 = this.s;
                            if (dmtTextView4 != null) {
                                IMViewExtKt.setBottomMargin(dmtTextView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            MessageViewHelper.LJIILL(this.itemView.getContext(), this.s, isWallpaperFinalSet());
                            String noticeText = groupNoticeContent.getNoticeText(item.LIZ.getConversationId());
                            int type = groupNoticeContent.getType();
                            if (type != 100127) {
                                if (type != 100131) {
                                    switch (type) {
                                        case 100121:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114196), groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                        case 100122:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143c7), groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                        case 100123:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111206), groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                        default:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, null, groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                    }
                                } else {
                                    MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, "去设置", groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                }
                            } else {
                                MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, "去查看", groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                            }
                            if (!groupNoticeContent.getHasShow()) {
                                if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
                                    Z2().addLocalExt("group_notice_show", "show");
                                } else {
                                    Map<String, String> ext2 = Z2().getExt();
                                    if (ext2 == null) {
                                        ext2 = new HashMap<>();
                                    }
                                    ext2.put("group_notice_show", "show");
                                    Z2().setExt(ext2);
                                }
                                item.LIZ.setContent(GsonUtil.LJIIJJI(item.LIZIZ));
                                Message message = item.LIZ;
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                                builder.LIZJ = true;
                                builder.LIZLLL = true;
                                C1736770vBg.LJJIFFI(message, builder.LIZ());
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM591.LIZJ(true);
        linkedHashMap3.put(numValueOf93, abstractC1704780uM591);
        Integer numValueOf94 = Integer.valueOf(i47);
        AbstractC1704780uM5<C581140Mk1> abstractC1704780uM592 = new AbstractC1704780uM5<C581140Mk1>() { // from class: X.0Mfo
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1960;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1001);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MXD>(itemView) { // from class: X.0Mk1
                    public final ChatListStillServiceLogic M4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        Message message;
                        GroupNoticeContent groupNoticeContent;
                        String enterFromForMob;
                        super.onAttachedToWindow();
                        BaseContent baseContent = this.C1;
                        Message message2 = null;
                        if ((baseContent instanceof GroupNoticeContent) && (groupNoticeContent = (GroupNoticeContent) baseContent) != null) {
                            int type = groupNoticeContent.getType();
                            if (type != 225) {
                                switch (type) {
                                    case 100122:
                                        C1854550yFe.LJLJJLL("admin");
                                        break;
                                    case 100123:
                                        C1854550yFe.LJLJJLL("announce");
                                        break;
                                }
                            } else {
                                SessionInfo sessionInfo = this.n4;
                                if (sessionInfo == null || (enterFromForMob = sessionInfo.getEnterFromForMob()) == null) {
                                    enterFromForMob = "";
                                }
                                C1854550yFe.LJJJLL(enterFromForMob, "show");
                            }
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            SystemNoticeMobHelper.LJ(Z2(), groupNoticeContent, new ALambdaS138S1100000_13(groupNoticeContent, conversationId, 19));
                        }
                        T t2 = this.v2;
                        if (t2 != 0 && (message = t2.LIZ) != null && CommonExtKt.LJI(message)) {
                            T t3 = this.v2;
                            if (t3 != 0) {
                                message2 = t3.LIZ;
                            }
                            C1854550yFe.LJLLJ(message2, this.n4);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final int a3(Message message) {
                        if (message != null) {
                            return 0;
                        }
                        return b3(2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Context context = itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        this.M4 = (ChatListStillServiceLogic) RipsDslKt.getRipsService(context, ChatListStillServiceLogic.class, RipsScene.ChatRoom);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchLinearLayout interceptTouchLinearLayout = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
                        if (interceptTouchLinearLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchLinearLayout.setIntercept(z);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void l4(C1702080uHj c1702080uHj) {
                        super.l4(c1702080uHj);
                        if (IMExperienceOpt.LIZ(9)) {
                            MsgTimeLayout msgTimeLayout = this.u;
                            if (msgTimeLayout != null) {
                                msgTimeLayout.setTimeTvMarginBottom(12);
                                return;
                            }
                            return;
                        }
                        MsgTimeLayout msgTimeLayout2 = this.u;
                        if (msgTimeLayout2 == null) {
                            return;
                        }
                        msgTimeLayout2.setTimeTvMarginBottom(14);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final int c3(Message message, boolean z) {
                        int iIntValue;
                        Integer num;
                        if (message != null) {
                            return d3(6);
                        }
                        int iD3 = d3(7);
                        ChatListStillServiceLogic chatListStillServiceLogic = this.M4;
                        if (chatListStillServiceLogic != null && (num = chatListStillServiceLogic.d) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        return iD3 + iIntValue;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i48, List payloads) throws Resources.NotFoundException {
                        boolean zContainsKey;
                        int i49;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i48, payloads);
                        GroupNoticeContent groupNoticeContent = (GroupNoticeContent) item.LIZIZ;
                        if (groupNoticeContent != null) {
                            Map<String, String> ext = Z2().getExt();
                            if (ext != null) {
                                zContainsKey = ext.containsKey("group_notice_show");
                            } else {
                                zContainsKey = false;
                            }
                            groupNoticeContent.setHasShow(zContainsKey);
                            if (!groupNoticeContent.getHasShow() && ImAddOrUpdateMsgOptExperiment.LIZ()) {
                                Map<String, String> localExt = Z2().getLocalExt();
                                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                                groupNoticeContent.setHasShow(localExt.containsKey("group_notice_show"));
                            }
                            boolean zIsWallpaperFinalSet = isWallpaperFinalSet();
                            int iLJI = MessageViewHelper.LJI(this.itemView.getContext(), zIsWallpaperFinalSet);
                            if (zIsWallpaperFinalSet) {
                                DmtTextView dmtTextView = this.s;
                                if (dmtTextView != null) {
                                    dmtTextView.setBackgroundResource(R.drawable.im_bg_notice_msg_wallpaper);
                                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
                                    ViewGroup.LayoutParams layoutParams = dmtTextView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    marginLayoutParams.leftMargin = UnitUtils.dp2px(40.0d);
                                    marginLayoutParams.rightMargin = UnitUtils.dp2px(40.0d);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
                                    int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
                                    int iDip2Px2 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 10.0f);
                                    dmtTextView.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
                                }
                            } else {
                                DmtTextView dmtTextView2 = this.s;
                                if (dmtTextView2 != null) {
                                    dmtTextView2.setBackgroundResource(0);
                                    Context context = this.itemView.getContext();
                                    if (C581150Mk2.LIZ) {
                                        i49 = R.color.__res_0x7f060198;
                                    } else {
                                        i49 = R.color.__res_0x7f060187;
                                    }
                                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i49));
                                    ViewGroup.LayoutParams layoutParams2 = dmtTextView2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                    marginLayoutParams2.leftMargin = UnitUtils.dp2px(40.0d);
                                    marginLayoutParams2.rightMargin = UnitUtils.dp2px(40.0d);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, marginLayoutParams2);
                                    int iDip2Px3 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 2.0f);
                                    int iDip2Px4 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 10.0f);
                                    dmtTextView2.setPadding(iDip2Px4, iDip2Px3, iDip2Px4, iDip2Px3);
                                }
                            }
                            DmtTextView dmtTextView3 = this.s;
                            if (dmtTextView3 != null) {
                                IMViewExtKt.setTopMargin(dmtTextView3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            DmtTextView dmtTextView4 = this.s;
                            if (dmtTextView4 != null) {
                                IMViewExtKt.setBottomMargin(dmtTextView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            MessageViewHelper.LJIILL(this.itemView.getContext(), this.s, isWallpaperFinalSet());
                            String noticeText = groupNoticeContent.getNoticeText(item.LIZ.getConversationId());
                            int type = groupNoticeContent.getType();
                            if (type != 100127) {
                                if (type != 100131) {
                                    switch (type) {
                                        case 100121:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114196), groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                        case 100122:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143c7), groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                        case 100123:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111206), groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                        default:
                                            MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, null, groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                            break;
                                    }
                                } else {
                                    MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, "去设置", groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                                }
                            } else {
                                MessageViewHelper.LJIIL(this.itemView.getContext(), this.s, noticeText, "去查看", groupNoticeContent, groupNoticeContent.getType(), item.LIZ.getConversationId(), iLJI);
                            }
                            if (!groupNoticeContent.getHasShow()) {
                                if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
                                    Z2().addLocalExt("group_notice_show", "show");
                                } else {
                                    Map<String, String> ext2 = Z2().getExt();
                                    if (ext2 == null) {
                                        ext2 = new HashMap<>();
                                    }
                                    ext2.put("group_notice_show", "show");
                                    Z2().setExt(ext2);
                                }
                                item.LIZ.setContent(GsonUtil.LJIIJJI(item.LIZIZ));
                                Message message = item.LIZ;
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                                builder.LIZJ = true;
                                builder.LIZLLL = true;
                                C1736770vBg.LJJIFFI(message, builder.LIZ());
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM592.LIZJ(false);
        linkedHashMap3.put(numValueOf94, abstractC1704780uM592);
        linkedHashMap2.put(Integer.valueOf(iLIZ47), "GroupNoticeData");
        linkedHashMap2.put(Integer.valueOf(i47), "GroupNoticeData");
        int iLIZ48 = LIZ();
        int i48 = iLIZ48 + 1;
        linkedHashMap.put(C573510MUo.class, new Pair(Integer.valueOf(iLIZ48), Integer.valueOf(i48)));
        Integer numValueOf95 = Integer.valueOf(iLIZ48);
        AbstractC1704780uM5<C0MFK> abstractC1704780uM593 = new AbstractC1704780uM5<C0MFK>() { // from class: X.0MeU
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1923;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1008);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MFK(itemView);
            }
        };
        abstractC1704780uM593.LIZJ(true);
        linkedHashMap3.put(numValueOf95, abstractC1704780uM593);
        Integer numValueOf96 = Integer.valueOf(i48);
        AbstractC1704780uM5<C0MFK> abstractC1704780uM594 = new AbstractC1704780uM5<C0MFK>() { // from class: X.0MeU
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1923;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1008);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MFK(itemView);
            }
        };
        abstractC1704780uM594.LIZJ(false);
        linkedHashMap3.put(numValueOf96, abstractC1704780uM594);
        linkedHashMap2.put(Integer.valueOf(iLIZ48), "GroupOwnerInvitePasswordData");
        linkedHashMap2.put(Integer.valueOf(i48), "GroupOwnerInvitePasswordData");
        int iLIZ49 = LIZ();
        int i49 = iLIZ49 + 1;
        linkedHashMap.put(C0MTJ.class, new Pair(Integer.valueOf(iLIZ49), Integer.valueOf(i49)));
        Integer numValueOf97 = Integer.valueOf(iLIZ49);
        AbstractC1704780uM5<C0MWG> abstractC1704780uM595 = new AbstractC1704780uM5<C0MWG>() { // from class: X.0MeW
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1962;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(143);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTJ>(itemView) { // from class: X.0MWG
                    public final RemoteImageView M4;
                    public final DuxTextView N4;
                    public final DuxTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
                        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
                        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DuxTextView duxTextView = this.N4;
                            if (duxTextView != null) {
                                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            C0MYS c0mysLIZ2 = MessageCellStyleHelper.LIZ(msg.isSelf());
                            DuxTextView duxTextView2 = this.O4;
                            if (duxTextView2 != null) {
                                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), c0mysLIZ2.LJIIL));
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MWI
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i50, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i50, payloads);
                        C0MWK c0mwk = (C0MWK) ImGroupAQSetting.LIZIZ.getValue();
                        if (c0mwk == null) {
                            c0mwk = ImGroupAQSetting.LIZ;
                        }
                        String strLIZ = c0mwk.LIZ();
                        if (!TextUtils.isEmpty(strLIZ)) {
                            C0MWH.LIZ(this.M4, strLIZ, "GroupQuestionInviteViewHolder");
                        }
                        this.N4.setText(this.itemView.getContext().getString(R.string.__res_0x7f11409c));
                        DuxTextView duxTextView = this.O4;
                        if (duxTextView != null) {
                            duxTextView.setText(this.itemView.getContext().getString(R.string.__res_0x7f11409b));
                        }
                        DuxTextView duxTextView2 = this.O4;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(0);
                        }
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(Z2().isSelf());
                        DuxTextView duxTextView3 = this.O4;
                        if (duxTextView3 != null) {
                            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView3.getContext(), c0mysLIZ.LJIIL));
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS40S0100000_2(this, 2436));
                        }
                    }
                };
            }
        };
        abstractC1704780uM595.LIZJ(true);
        linkedHashMap3.put(numValueOf97, abstractC1704780uM595);
        Integer numValueOf98 = Integer.valueOf(i49);
        AbstractC1704780uM5<C0MWG> abstractC1704780uM596 = new AbstractC1704780uM5<C0MWG>() { // from class: X.0MeW
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1962;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(143);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTJ>(itemView) { // from class: X.0MWG
                    public final RemoteImageView M4;
                    public final DuxTextView N4;
                    public final DuxTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
                        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
                        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DuxTextView duxTextView = this.N4;
                            if (duxTextView != null) {
                                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            C0MYS c0mysLIZ2 = MessageCellStyleHelper.LIZ(msg.isSelf());
                            DuxTextView duxTextView2 = this.O4;
                            if (duxTextView2 != null) {
                                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), c0mysLIZ2.LJIIL));
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MWI
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i50, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i50, payloads);
                        C0MWK c0mwk = (C0MWK) ImGroupAQSetting.LIZIZ.getValue();
                        if (c0mwk == null) {
                            c0mwk = ImGroupAQSetting.LIZ;
                        }
                        String strLIZ = c0mwk.LIZ();
                        if (!TextUtils.isEmpty(strLIZ)) {
                            C0MWH.LIZ(this.M4, strLIZ, "GroupQuestionInviteViewHolder");
                        }
                        this.N4.setText(this.itemView.getContext().getString(R.string.__res_0x7f11409c));
                        DuxTextView duxTextView = this.O4;
                        if (duxTextView != null) {
                            duxTextView.setText(this.itemView.getContext().getString(R.string.__res_0x7f11409b));
                        }
                        DuxTextView duxTextView2 = this.O4;
                        if (duxTextView2 != null) {
                            duxTextView2.setVisibility(0);
                        }
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(Z2().isSelf());
                        DuxTextView duxTextView3 = this.O4;
                        if (duxTextView3 != null) {
                            duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView3.getContext(), c0mysLIZ.LJIIL));
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS40S0100000_2(this, 2436));
                        }
                    }
                };
            }
        };
        abstractC1704780uM596.LIZJ(false);
        linkedHashMap3.put(numValueOf98, abstractC1704780uM596);
        linkedHashMap2.put(Integer.valueOf(iLIZ49), "GroupQuestionInviteData");
        linkedHashMap2.put(Integer.valueOf(i49), "GroupQuestionInviteData");
        int iLIZ50 = LIZ();
        int i50 = iLIZ50 + 1;
        linkedHashMap.put(C0MXE.class, new Pair(Integer.valueOf(iLIZ50), Integer.valueOf(i50)));
        Integer numValueOf99 = Integer.valueOf(iLIZ50);
        AbstractC1704780uM5<GroupStrengthenGuidanceFirstInviteViewHolder> abstractC1704780uM597 = new AbstractC1704780uM5<GroupStrengthenGuidanceFirstInviteViewHolder>() { // from class: X.0Mfl
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1001);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GroupStrengthenGuidanceFirstInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM597.LIZJ(true);
        linkedHashMap3.put(numValueOf99, abstractC1704780uM597);
        Integer numValueOf100 = Integer.valueOf(i50);
        AbstractC1704780uM5<GroupStrengthenGuidanceFirstInviteViewHolder> abstractC1704780uM598 = new AbstractC1704780uM5<GroupStrengthenGuidanceFirstInviteViewHolder>() { // from class: X.0Mfl
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d195b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1001);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GroupStrengthenGuidanceFirstInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM598.LIZJ(false);
        linkedHashMap3.put(numValueOf100, abstractC1704780uM598);
        linkedHashMap2.put(Integer.valueOf(iLIZ50), "GroupStrengthenGuidanceFirstInviteData");
        linkedHashMap2.put(Integer.valueOf(i50), "GroupStrengthenGuidanceFirstInviteData");
        int iLIZ51 = LIZ();
        int i51 = iLIZ51 + 1;
        linkedHashMap.put(C0MTK.class, new Pair(Integer.valueOf(iLIZ51), Integer.valueOf(i51)));
        Integer numValueOf101 = Integer.valueOf(iLIZ51);
        AbstractC1704780uM5<C1723240upr> abstractC1704780uM599 = new AbstractC1704780uM5<C1723240upr>() { // from class: X.0MfV
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1956;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9996);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1723240upr(itemView);
            }
        };
        abstractC1704780uM599.LIZJ(true);
        linkedHashMap3.put(numValueOf101, abstractC1704780uM599);
        Integer numValueOf102 = Integer.valueOf(i51);
        AbstractC1704780uM5<C1723240upr> abstractC1704780uM5100 = new AbstractC1704780uM5<C1723240upr>() { // from class: X.0MfV
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1956;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9996);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1723240upr(itemView);
            }
        };
        abstractC1704780uM5100.LIZJ(false);
        linkedHashMap3.put(numValueOf102, abstractC1704780uM5100);
        linkedHashMap2.put(Integer.valueOf(iLIZ51), "JoinFansGroupData");
        linkedHashMap2.put(Integer.valueOf(i51), "JoinFansGroupData");
        int iLIZ52 = LIZ();
        int i52 = iLIZ52 + 1;
        linkedHashMap.put(C0MTL.class, new Pair(Integer.valueOf(iLIZ52), Integer.valueOf(i52)));
        Integer numValueOf103 = Integer.valueOf(iLIZ52);
        AbstractC1704780uM5<C2249631Cuc> abstractC1704780uM5101 = new AbstractC1704780uM5<C2249631Cuc>() { // from class: X.0Mfn
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d192c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(84);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2249631Cuc(itemView);
            }
        };
        abstractC1704780uM5101.LIZJ(true);
        linkedHashMap3.put(numValueOf103, abstractC1704780uM5101);
        Integer numValueOf104 = Integer.valueOf(i52);
        AbstractC1704780uM5<C2249631Cuc> abstractC1704780uM5102 = new AbstractC1704780uM5<C2249631Cuc>() { // from class: X.0Mfn
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d192c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(84);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C2249631Cuc(itemView);
            }
        };
        abstractC1704780uM5102.LIZJ(false);
        linkedHashMap3.put(numValueOf104, abstractC1704780uM5102);
        linkedHashMap2.put(Integer.valueOf(iLIZ52), "LiveAdvancedAnnounceData");
        linkedHashMap2.put(Integer.valueOf(i52), "LiveAdvancedAnnounceData");
        int iLIZ53 = LIZ();
        int i53 = iLIZ53 + 1;
        linkedHashMap.put(C0MTO.class, new Pair(Integer.valueOf(iLIZ53), Integer.valueOf(i53)));
        Integer numValueOf105 = Integer.valueOf(iLIZ53);
        AbstractC1704780uM5<C1837350xnu> abstractC1704780uM5103 = new AbstractC1704780uM5<C1837350xnu>() { // from class: X.0Mfm
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d192d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9998);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1837350xnu(itemView);
            }
        };
        abstractC1704780uM5103.LIZJ(true);
        linkedHashMap3.put(numValueOf105, abstractC1704780uM5103);
        Integer numValueOf106 = Integer.valueOf(i53);
        AbstractC1704780uM5<C1837350xnu> abstractC1704780uM5104 = new AbstractC1704780uM5<C1837350xnu>() { // from class: X.0Mfm
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d192d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9998);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1837350xnu(itemView);
            }
        };
        abstractC1704780uM5104.LIZJ(false);
        linkedHashMap3.put(numValueOf106, abstractC1704780uM5104);
        linkedHashMap2.put(Integer.valueOf(iLIZ53), "LiveFansGroupOwnerInviteData");
        linkedHashMap2.put(Integer.valueOf(i53), "LiveFansGroupOwnerInviteData");
        int iLIZ54 = LIZ();
        int i54 = iLIZ54 + 1;
        linkedHashMap.put(C0MTR.class, new Pair(Integer.valueOf(iLIZ54), Integer.valueOf(i54)));
        Integer numValueOf107 = Integer.valueOf(iLIZ54);
        AbstractC1704780uM5<BasicViewHolder<C0MTR>> abstractC1704780uM5105 = new AbstractC1704780uM5<BasicViewHolder<C0MTR>>() { // from class: X.0MeM
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1a09;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1030);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new RecommendGroupInviteCardViewHolder(itemView);
            }
        };
        abstractC1704780uM5105.LIZJ(true);
        linkedHashMap3.put(numValueOf107, abstractC1704780uM5105);
        Integer numValueOf108 = Integer.valueOf(i54);
        AbstractC1704780uM5<BasicViewHolder<C0MTR>> abstractC1704780uM5106 = new AbstractC1704780uM5<BasicViewHolder<C0MTR>>() { // from class: X.0MeM
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1a09;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1030);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new RecommendGroupInviteCardViewHolder(itemView);
            }
        };
        abstractC1704780uM5106.LIZJ(false);
        linkedHashMap3.put(numValueOf108, abstractC1704780uM5106);
        linkedHashMap2.put(Integer.valueOf(iLIZ54), "RecommendGroupInviteCardData");
        linkedHashMap2.put(Integer.valueOf(i54), "RecommendGroupInviteCardData");
        int iLIZ55 = LIZ();
        int i55 = iLIZ55 + 1;
        linkedHashMap.put(C0MUM.class, new Pair(Integer.valueOf(iLIZ55), Integer.valueOf(i55)));
        Integer numValueOf109 = Integer.valueOf(iLIZ55);
        AbstractC1704780uM5<C574090MWu> abstractC1704780uM5107 = new AbstractC1704780uM5<C574090MWu>() { // from class: X.0MfG
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1727;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(142);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574090MWu(itemView);
            }
        };
        abstractC1704780uM5107.LIZJ(true);
        linkedHashMap3.put(numValueOf109, abstractC1704780uM5107);
        Integer numValueOf110 = Integer.valueOf(i55);
        AbstractC1704780uM5<C574090MWu> abstractC1704780uM5108 = new AbstractC1704780uM5<C574090MWu>() { // from class: X.0MfG
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1727;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(142);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574090MWu(itemView);
            }
        };
        abstractC1704780uM5108.LIZJ(false);
        linkedHashMap3.put(numValueOf110, abstractC1704780uM5108);
        linkedHashMap2.put(Integer.valueOf(iLIZ55), "AskForCardData");
        linkedHashMap2.put(Integer.valueOf(i55), "AskForCardData");
        int iLIZ56 = LIZ();
        int i56 = iLIZ56 + 1;
        linkedHashMap.put(C0MUN.class, new Pair(Integer.valueOf(iLIZ56), Integer.valueOf(i56)));
        Integer numValueOf111 = Integer.valueOf(iLIZ56);
        AbstractC1704780uM5<C574070MWs> abstractC1704780uM5109 = new AbstractC1704780uM5<C574070MWs>() { // from class: X.0MfH
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1728;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(142);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574070MWs(itemView);
            }
        };
        abstractC1704780uM5109.LIZJ(true);
        linkedHashMap3.put(numValueOf111, abstractC1704780uM5109);
        Integer numValueOf112 = Integer.valueOf(i56);
        AbstractC1704780uM5<C574070MWs> abstractC1704780uM5110 = new AbstractC1704780uM5<C574070MWs>() { // from class: X.0MfH
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1728;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(142);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574070MWs(itemView);
            }
        };
        abstractC1704780uM5110.LIZJ(false);
        linkedHashMap3.put(numValueOf112, abstractC1704780uM5110);
        linkedHashMap2.put(Integer.valueOf(iLIZ56), "DeliverCardData");
        linkedHashMap2.put(Integer.valueOf(i56), "DeliverCardData");
        int iLIZ57 = LIZ();
        int i57 = iLIZ57 + 1;
        linkedHashMap.put(C0MUO.class, new Pair(Integer.valueOf(iLIZ57), Integer.valueOf(i57)));
        Integer numValueOf113 = Integer.valueOf(iLIZ57);
        AbstractC1704780uM5<C574080MWt> abstractC1704780uM5111 = new AbstractC1704780uM5<C574080MWt>() { // from class: X.0MfI
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1729;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(142);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574080MWt(itemView);
            }
        };
        abstractC1704780uM5111.LIZJ(true);
        linkedHashMap3.put(numValueOf113, abstractC1704780uM5111);
        Integer numValueOf114 = Integer.valueOf(i57);
        AbstractC1704780uM5<C574080MWt> abstractC1704780uM5112 = new AbstractC1704780uM5<C574080MWt>() { // from class: X.0MfI
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1729;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(142);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574080MWt(itemView);
            }
        };
        abstractC1704780uM5112.LIZJ(false);
        linkedHashMap3.put(numValueOf114, abstractC1704780uM5112);
        linkedHashMap2.put(Integer.valueOf(iLIZ57), "DeliverSetofCardsData");
        linkedHashMap2.put(Integer.valueOf(i57), "DeliverSetofCardsData");
        int iLIZ58 = LIZ();
        int i58 = iLIZ58 + 1;
        linkedHashMap.put(C573380MUb.class, new Pair(Integer.valueOf(iLIZ58), Integer.valueOf(i58)));
        Integer numValueOf115 = Integer.valueOf(iLIZ58);
        AbstractC1704780uM5<C577150Mda> abstractC1704780uM5113 = new AbstractC1704780uM5<C577150Mda>() { // from class: X.0Mfp
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c5;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C577150Mda(itemView);
            }
        };
        abstractC1704780uM5113.LIZJ(true);
        linkedHashMap3.put(numValueOf115, abstractC1704780uM5113);
        Integer numValueOf116 = Integer.valueOf(i58);
        AbstractC1704780uM5<C577150Mda> abstractC1704780uM5114 = new AbstractC1704780uM5<C577150Mda>() { // from class: X.0Mfp
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c5;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C577150Mda(itemView);
            }
        };
        abstractC1704780uM5114.LIZJ(false);
        linkedHashMap3.put(numValueOf116, abstractC1704780uM5114);
        linkedHashMap2.put(Integer.valueOf(iLIZ58), "GroupInviteData");
        linkedHashMap2.put(Integer.valueOf(i58), "GroupInviteData");
        int iLIZ59 = LIZ();
        int i59 = iLIZ59 + 1;
        linkedHashMap.put(C0MU8.class, new Pair(Integer.valueOf(iLIZ59), Integer.valueOf(i59)));
        Integer numValueOf117 = Integer.valueOf(iLIZ59);
        AbstractC1704780uM5<FeedVoipShareInviteViewHolder> abstractC1704780uM5115 = new AbstractC1704780uM5<FeedVoipShareInviteViewHolder>() { // from class: X.0MgT
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1959;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(90);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FeedVoipShareInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM5115.LIZJ(true);
        linkedHashMap3.put(numValueOf117, abstractC1704780uM5115);
        Integer numValueOf118 = Integer.valueOf(i59);
        AbstractC1704780uM5<FeedVoipShareInviteViewHolder> abstractC1704780uM5116 = new AbstractC1704780uM5<FeedVoipShareInviteViewHolder>() { // from class: X.0MgT
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1959;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(90);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FeedVoipShareInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM5116.LIZJ(false);
        linkedHashMap3.put(numValueOf118, abstractC1704780uM5116);
        linkedHashMap2.put(Integer.valueOf(iLIZ59), "FeedVoipShareInviteData");
        linkedHashMap2.put(Integer.valueOf(i59), "FeedVoipShareInviteData");
        int iLIZ60 = LIZ();
        int i60 = iLIZ60 + 1;
        linkedHashMap.put(C573300MTt.class, new Pair(Integer.valueOf(iLIZ60), Integer.valueOf(i60)));
        Integer numValueOf119 = Integer.valueOf(iLIZ60);
        AbstractC1704780uM5<C0MVR> abstractC1704780uM5117 = new AbstractC1704780uM5<C0MVR>() { // from class: X.0MeZ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(106);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MVR(itemView);
            }
        };
        abstractC1704780uM5117.LIZJ(true);
        linkedHashMap3.put(numValueOf119, abstractC1704780uM5117);
        Integer numValueOf120 = Integer.valueOf(i60);
        AbstractC1704780uM5<C0MVR> abstractC1704780uM5118 = new AbstractC1704780uM5<C0MVR>() { // from class: X.0MeZ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196d;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(106);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MVR(itemView);
            }
        };
        abstractC1704780uM5118.LIZJ(false);
        linkedHashMap3.put(numValueOf120, abstractC1704780uM5118);
        linkedHashMap2.put(Integer.valueOf(iLIZ60), "LiveChatChannelShareData");
        linkedHashMap2.put(Integer.valueOf(i60), "LiveChatChannelShareData");
        int iLIZ61 = LIZ();
        int i61 = iLIZ61 + 1;
        linkedHashMap.put(C0MLE.class, new Pair(Integer.valueOf(iLIZ61), Integer.valueOf(i61)));
        Integer numValueOf121 = Integer.valueOf(iLIZ61);
        AbstractC1704780uM5<C0MIQ> abstractC1704780uM5119 = new AbstractC1704780uM5<C0MIQ>() { // from class: X.0MgA
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ba;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MLE>(itemView) { // from class: X.0MIQ
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View view = this.y;
                        if (view != null) {
                            o4(view);
                            return;
                        }
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        o4(itemView2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    public final void o4(View view) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lcg);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lci);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lch);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vj3);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i62, List payloads) {
                        C1746200vQt c1746200vQt;
                        UrlModel resourceUrl;
                        List<C1746200vQt> listLJIIJJI;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i62, payloads);
                        ShareLocationContent shareLocationContent = (ShareLocationContent) item.LIZIZ;
                        if (shareLocationContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            RemoteImageView remoteImageView = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            dmtTextView.setText(shareLocationContent.getPoiName());
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView2 = null;
                            }
                            dmtTextView2.setText(shareLocationContent.getPoiAddress());
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                            } else {
                                c1746200vQt = null;
                            }
                            if (c1746200vQt != null) {
                                RemoteImageView remoteImageView2 = this.M4;
                                if (remoteImageView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    remoteImageView2 = null;
                                }
                                ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView2, null, null, null, false);
                            } else {
                                String localPathFromExt = ShareLocationContent.Companion.getLocalPathFromExt(item.LIZ);
                                ShareLocationContent.CoverInfo coverInfo = shareLocationContent.getCoverInfo();
                                if (coverInfo != null) {
                                    resourceUrl = coverInfo.getResourceUrl();
                                } else {
                                    resourceUrl = null;
                                }
                                if (localPathFromExt != null && localPathFromExt.length() != 0) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("file://");
                                    sb.append(localPathFromExt);
                                    String string = Uri.parse(StringBuilderCache.release(sb)).toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    RemoteImageView remoteImageView3 = this.M4;
                                    if (remoteImageView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    } else {
                                        remoteImageView = remoteImageView3;
                                    }
                                    C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                                    c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                                    c555440Ljf.LIZ("cause_LocationNewStyleViewHolder");
                                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                    frescoLoadParams.LIZLLL = string;
                                    ImFrescoHelper.loadFresco(frescoLoadParams);
                                } else if (resourceUrl == null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("res:///");
                                    sb2.append(R.drawable.im_poi_error_img);
                                    Uri uri = Uri.parse(StringBuilderCache.release(sb2));
                                    RemoteImageView remoteImageView4 = this.M4;
                                    if (remoteImageView4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    } else {
                                        remoteImageView = remoteImageView4;
                                    }
                                    remoteImageView.setImageURI(uri);
                                } else {
                                    RemoteImageView remoteImageView5 = this.M4;
                                    if (remoteImageView5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    } else {
                                        remoteImageView = remoteImageView5;
                                    }
                                    C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                                    c555440Ljf2.LIZ.setUrlModel(resourceUrl);
                                    c555440Ljf2.LIZ("cause_LocationNewStyleViewHolder2");
                                    c555440Ljf2.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                                }
                            }
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 302));
                        }
                        if (this.C1 != null) {
                            this.V1.LJIIL(this.x);
                        }
                    }
                };
            }
        };
        abstractC1704780uM5119.LIZJ(true);
        linkedHashMap3.put(numValueOf121, abstractC1704780uM5119);
        Integer numValueOf122 = Integer.valueOf(i61);
        AbstractC1704780uM5<C0MIQ> abstractC1704780uM5120 = new AbstractC1704780uM5<C0MIQ>() { // from class: X.0MgA
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ba;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MLE>(itemView) { // from class: X.0MIQ
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View view = this.y;
                        if (view != null) {
                            o4(view);
                            return;
                        }
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        o4(itemView2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    public final void o4(View view) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lcg);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lci);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lch);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vj3);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i62, List payloads) {
                        C1746200vQt c1746200vQt;
                        UrlModel resourceUrl;
                        List<C1746200vQt> listLJIIJJI;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i62, payloads);
                        ShareLocationContent shareLocationContent = (ShareLocationContent) item.LIZIZ;
                        if (shareLocationContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            RemoteImageView remoteImageView = null;
                            if (dmtTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                                dmtTextView = null;
                            }
                            dmtTextView.setText(shareLocationContent.getPoiName());
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("descView");
                                dmtTextView2 = null;
                            }
                            dmtTextView2.setText(shareLocationContent.getPoiAddress());
                            C577040MdP c577040MdP = (C577040MdP) this.v2;
                            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                            } else {
                                c1746200vQt = null;
                            }
                            if (c1746200vQt != null) {
                                RemoteImageView remoteImageView2 = this.M4;
                                if (remoteImageView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    remoteImageView2 = null;
                                }
                                ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView2, null, null, null, false);
                            } else {
                                String localPathFromExt = ShareLocationContent.Companion.getLocalPathFromExt(item.LIZ);
                                ShareLocationContent.CoverInfo coverInfo = shareLocationContent.getCoverInfo();
                                if (coverInfo != null) {
                                    resourceUrl = coverInfo.getResourceUrl();
                                } else {
                                    resourceUrl = null;
                                }
                                if (localPathFromExt != null && localPathFromExt.length() != 0) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("file://");
                                    sb.append(localPathFromExt);
                                    String string = Uri.parse(StringBuilderCache.release(sb)).toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    RemoteImageView remoteImageView3 = this.M4;
                                    if (remoteImageView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    } else {
                                        remoteImageView = remoteImageView3;
                                    }
                                    C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
                                    c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                                    c555440Ljf.LIZ("cause_LocationNewStyleViewHolder");
                                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                    frescoLoadParams.LIZLLL = string;
                                    ImFrescoHelper.loadFresco(frescoLoadParams);
                                } else if (resourceUrl == null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("res:///");
                                    sb2.append(R.drawable.im_poi_error_img);
                                    Uri uri = Uri.parse(StringBuilderCache.release(sb2));
                                    RemoteImageView remoteImageView4 = this.M4;
                                    if (remoteImageView4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    } else {
                                        remoteImageView = remoteImageView4;
                                    }
                                    remoteImageView.setImageURI(uri);
                                } else {
                                    RemoteImageView remoteImageView5 = this.M4;
                                    if (remoteImageView5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("coverView");
                                    } else {
                                        remoteImageView = remoteImageView5;
                                    }
                                    C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView);
                                    c555440Ljf2.LIZ.setUrlModel(resourceUrl);
                                    c555440Ljf2.LIZ("cause_LocationNewStyleViewHolder2");
                                    c555440Ljf2.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                                }
                            }
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 302));
                        }
                        if (this.C1 != null) {
                            this.V1.LJIIL(this.x);
                        }
                    }
                };
            }
        };
        abstractC1704780uM5120.LIZJ(false);
        linkedHashMap3.put(numValueOf122, abstractC1704780uM5120);
        linkedHashMap2.put(Integer.valueOf(iLIZ61), "LocationNewStyleData");
        linkedHashMap2.put(Integer.valueOf(i61), "LocationNewStyleData");
        int iLIZ62 = LIZ();
        int i62 = iLIZ62 + 1;
        linkedHashMap.put(C571210MLs.class, new Pair(Integer.valueOf(iLIZ62), Integer.valueOf(i62)));
        Integer numValueOf123 = Integer.valueOf(iLIZ62);
        AbstractC1704780uM5<C558100Lnx> abstractC1704780uM5121 = new AbstractC1704780uM5<C558100Lnx>() { // from class: X.0MfJ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(91);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MJ2<C571210MLs>(itemView) { // from class: X.0Lnx
                    @Override // X.C0MJ2
                    public final AbstractC558080Lnv p4() {
                        return C558090Lnw.LIZ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5121.LIZJ(true);
        linkedHashMap3.put(numValueOf123, abstractC1704780uM5121);
        Integer numValueOf124 = Integer.valueOf(i62);
        AbstractC1704780uM5<C558100Lnx> abstractC1704780uM5122 = new AbstractC1704780uM5<C558100Lnx>() { // from class: X.0MfJ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(91);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MJ2<C571210MLs>(itemView) { // from class: X.0Lnx
                    @Override // X.C0MJ2
                    public final AbstractC558080Lnv p4() {
                        return C558090Lnw.LIZ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5122.LIZJ(false);
        linkedHashMap3.put(numValueOf124, abstractC1704780uM5122);
        linkedHashMap2.put(Integer.valueOf(iLIZ62), "SimplifyOnceViewPictureData");
        linkedHashMap2.put(Integer.valueOf(i62), "SimplifyOnceViewPictureData");
        int iLIZ63 = LIZ();
        int i63 = iLIZ63 + 1;
        linkedHashMap.put(C571220MLt.class, new Pair(Integer.valueOf(iLIZ63), Integer.valueOf(i63)));
        Integer numValueOf125 = Integer.valueOf(iLIZ63);
        AbstractC1704780uM5<C558110Lny> abstractC1704780uM5123 = new AbstractC1704780uM5<C558110Lny>() { // from class: X.0MfK
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(92);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MJ2<C571220MLt>(itemView) { // from class: X.0Lny
                    @Override // X.C0MJ2
                    public final AbstractC558080Lnv p4() {
                        return C558070Lnu.LIZ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5123.LIZJ(true);
        linkedHashMap3.put(numValueOf125, abstractC1704780uM5123);
        Integer numValueOf126 = Integer.valueOf(i63);
        AbstractC1704780uM5<C558110Lny> abstractC1704780uM5124 = new AbstractC1704780uM5<C558110Lny>() { // from class: X.0MfK
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d5;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(92);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MJ2<C571220MLt>(itemView) { // from class: X.0Lny
                    @Override // X.C0MJ2
                    public final AbstractC558080Lnv p4() {
                        return C558070Lnu.LIZ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5124.LIZJ(false);
        linkedHashMap3.put(numValueOf126, abstractC1704780uM5124);
        linkedHashMap2.put(Integer.valueOf(iLIZ63), "SimplifyOnceViewVideoData");
        linkedHashMap2.put(Integer.valueOf(i63), "SimplifyOnceViewVideoData");
        int iLIZ64 = LIZ();
        int i64 = iLIZ64 + 1;
        linkedHashMap.put(C0MKL.class, new Pair(Integer.valueOf(iLIZ64), Integer.valueOf(i64)));
        Integer numValueOf127 = Integer.valueOf(iLIZ64);
        AbstractC1704780uM5<C0MIU> abstractC1704780uM5125 = new AbstractC1704780uM5<C0MIU>() { // from class: X.0MfM
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(22);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MKK>(itemView) { // from class: X.0MIU
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;
                    public View Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.content, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        RemoteImageView remoteImageView;
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.c5w);
                        if (ABIMExperienceOptPart1.LJFF() && (remoteImageView = this.M4) != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 308));
                            this.V1.LJIIL(this.x);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
                            }
                            View view = this.Q4;
                            if (view != null) {
                                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean zIsSelf = message.isSelf();
                        return new C575070MaE(context, message, baseContent, zIsSelf) { // from class: X.0MIV
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, zIsSelf);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i65, List payloads) throws Resources.NotFoundException {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        long userCount;
                        String musicName;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i65, payloads);
                        DmtTextView dmtTextView = this.N4;
                        UrlModel coverThumb = null;
                        if (dmtTextView != null) {
                            ShareMusicContent shareMusicContent = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent != null) {
                                musicName = shareMusicContent.getMusicName();
                            } else {
                                musicName = null;
                            }
                            dmtTextView.setText(musicName);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f114507);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Object[] objArr = new Object[1];
                            ShareMusicContent shareMusicContent2 = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent2 != null) {
                                userCount = shareMusicContent2.getUserCount();
                            } else {
                                userCount = 0;
                            }
                            objArr[0] = C1HGM.LIZ(userCount);
                            String str = String.format(string, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView3.setText(str);
                        }
                        DmtTextView dmtTextView4 = this.P4;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setText(R.string.__res_0x7f114505);
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                        } else {
                            c1746200vQt = null;
                        }
                        if (c1746200vQt != null) {
                            ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt), null, false);
                            return;
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        ShareMusicContent shareMusicContent3 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent3 != null) {
                            coverThumb = shareMusicContent3.getCoverThumb();
                        }
                        c555440Ljf.LIZ.setUrlModel(coverThumb);
                        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt);
                        c555440Ljf.LIZ("cause_ShareMusicSimpleViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    }
                };
            }
        };
        abstractC1704780uM5125.LIZJ(true);
        linkedHashMap3.put(numValueOf127, abstractC1704780uM5125);
        Integer numValueOf128 = Integer.valueOf(i64);
        AbstractC1704780uM5<C0MIU> abstractC1704780uM5126 = new AbstractC1704780uM5<C0MIU>() { // from class: X.0MfM
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(22);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MKK>(itemView) { // from class: X.0MIU
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;
                    public View Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.content, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        RemoteImageView remoteImageView;
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.c5w);
                        if (ABIMExperienceOptPart1.LJFF() && (remoteImageView = this.M4) != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 308));
                            this.V1.LJIIL(this.x);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
                            }
                            View view = this.Q4;
                            if (view != null) {
                                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean zIsSelf = message.isSelf();
                        return new C575070MaE(context, message, baseContent, zIsSelf) { // from class: X.0MIV
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, zIsSelf);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i65, List payloads) throws Resources.NotFoundException {
                        C1746200vQt c1746200vQt;
                        List<C1746200vQt> listLJIIJJI;
                        long userCount;
                        String musicName;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i65, payloads);
                        DmtTextView dmtTextView = this.N4;
                        UrlModel coverThumb = null;
                        if (dmtTextView != null) {
                            ShareMusicContent shareMusicContent = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent != null) {
                                musicName = shareMusicContent.getMusicName();
                            } else {
                                musicName = null;
                            }
                            dmtTextView.setText(musicName);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f114507);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Object[] objArr = new Object[1];
                            ShareMusicContent shareMusicContent2 = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent2 != null) {
                                userCount = shareMusicContent2.getUserCount();
                            } else {
                                userCount = 0;
                            }
                            objArr[0] = C1HGM.LIZ(userCount);
                            String str = String.format(string, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView3.setText(str);
                        }
                        DmtTextView dmtTextView4 = this.P4;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setText(R.string.__res_0x7f114505);
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
                        } else {
                            c1746200vQt = null;
                        }
                        if (c1746200vQt != null) {
                            ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt), null, false);
                            return;
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        ShareMusicContent shareMusicContent3 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent3 != null) {
                            coverThumb = shareMusicContent3.getCoverThumb();
                        }
                        c555440Ljf.LIZ.setUrlModel(coverThumb);
                        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt);
                        c555440Ljf.LIZ("cause_ShareMusicSimpleViewHolder");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    }
                };
            }
        };
        abstractC1704780uM5126.LIZJ(false);
        linkedHashMap3.put(numValueOf128, abstractC1704780uM5126);
        linkedHashMap2.put(Integer.valueOf(iLIZ64), "SimpleMusicData");
        linkedHashMap2.put(Integer.valueOf(i64), "SimpleMusicData");
        int iLIZ65 = LIZ();
        int i65 = iLIZ65 + 1;
        linkedHashMap.put(C0MKK.class, new Pair(Integer.valueOf(iLIZ65), Integer.valueOf(i65)));
        Integer numValueOf129 = Integer.valueOf(iLIZ65);
        AbstractC1704780uM5<C0MIX> abstractC1704780uM5127 = new AbstractC1704780uM5<C0MIX>() { // from class: X.0MfL
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19be;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(22);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MKK>(itemView) { // from class: X.0MIX
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.content, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        GenericDraweeHierarchy hierarchy2;
                        GenericDraweeHierarchy hierarchy3;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        if (ABIMExperienceOptPart1.LJFF()) {
                            RemoteImageView remoteImageView = this.M4;
                            if (remoteImageView != null && (hierarchy3 = remoteImageView.getHierarchy()) != null) {
                                hierarchy3.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                            }
                            RemoteImageView remoteImageView2 = this.P4;
                            if (remoteImageView2 != null && (hierarchy2 = remoteImageView2.getHierarchy()) != null) {
                                hierarchy2.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                            }
                            RemoteImageView remoteImageView3 = this.R4;
                            if (remoteImageView3 != null && (hierarchy = remoteImageView3.getHierarchy()) != null) {
                                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), 0.0f));
                            }
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 309));
                            this.V1.LJIIL(contentViewContainer);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean zIsSelf = message.isSelf();
                        return new C575070MaE(context, message, baseContent, zIsSelf) { // from class: X.0MIY
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, zIsSelf);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i66, List payloads) throws Resources.NotFoundException {
                        UrlModel coverThumb;
                        List<C1746200vQt> listLJIIJJI;
                        UrlModel urlModel;
                        UrlModel urlModel2;
                        List<UrlModel> awemeCoverList;
                        List<UrlModel> awemeCoverList2;
                        List<UrlModel> awemeCoverList3;
                        long userCount;
                        String musicName;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i66, payloads);
                        DmtTextView dmtTextView = this.N4;
                        UrlModel urlModel3 = null;
                        if (dmtTextView != null) {
                            ShareMusicContent shareMusicContent = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent != null) {
                                musicName = shareMusicContent.getMusicName();
                            } else {
                                musicName = null;
                            }
                            dmtTextView.setText(musicName);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        ShareMusicContent shareMusicContent2 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent2 != null) {
                            coverThumb = shareMusicContent2.getCoverThumb();
                        } else {
                            coverThumb = null;
                        }
                        c555440Ljf.LIZ.setUrlModel(coverThumb);
                        c555440Ljf.LIZ("cause_ShareMusicViewHolder");
                        Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt);
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJJIIZ = drawable;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f114507);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Object[] objArr = new Object[1];
                            ShareMusicContent shareMusicContent3 = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent3 != null) {
                                userCount = shareMusicContent3.getUserCount();
                            } else {
                                userCount = 0;
                            }
                            objArr[0] = C1HGM.LIZ(userCount);
                            String str = String.format(string, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView3.setText(str);
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null) {
                            listLJIIJJI = c577040MdP.LJIIJJI();
                        } else {
                            listLJIIJJI = null;
                        }
                        if (listLJIIJJI != null && listLJIIJJI.size() > 2) {
                            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(0), this.P4, null, null, null, false);
                            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(1), this.Q4, null, null, null, false);
                            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(2), this.R4, null, null, null, false);
                            return;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(this.P4);
                        c555440Ljf2.LIZ("cause_ShareMusicViewHolder2");
                        ShareMusicContent shareMusicContent4 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent4 != null && (awemeCoverList3 = shareMusicContent4.getAwemeCoverList()) != null) {
                            urlModel = awemeCoverList3.get(0);
                        } else {
                            urlModel = null;
                        }
                        c555440Ljf2.LIZ.setUrlModel(urlModel);
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        C555440Ljf c555440Ljf3 = new C555440Ljf(this.Q4);
                        c555440Ljf3.LIZ("cause_ShareMusicViewHolder3");
                        ShareMusicContent shareMusicContent5 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent5 != null && (awemeCoverList2 = shareMusicContent5.getAwemeCoverList()) != null) {
                            urlModel2 = awemeCoverList2.get(1);
                        } else {
                            urlModel2 = null;
                        }
                        c555440Ljf3.LIZ.setUrlModel(urlModel2);
                        ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                        C555440Ljf c555440Ljf4 = new C555440Ljf(this.R4);
                        c555440Ljf4.LIZ("cause_ShareMusicViewHolder4");
                        ShareMusicContent shareMusicContent6 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent6 != null && (awemeCoverList = shareMusicContent6.getAwemeCoverList()) != null) {
                            urlModel3 = awemeCoverList.get(2);
                        }
                        c555440Ljf4.LIZ.setUrlModel(urlModel3);
                        ImFrescoHelper.loadFresco(c555440Ljf4.LIZ);
                    }
                };
            }
        };
        abstractC1704780uM5127.LIZJ(true);
        linkedHashMap3.put(numValueOf129, abstractC1704780uM5127);
        Integer numValueOf130 = Integer.valueOf(i65);
        AbstractC1704780uM5<C0MIX> abstractC1704780uM5128 = new AbstractC1704780uM5<C0MIX>() { // from class: X.0MfL
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19be;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(22);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MKK>(itemView) { // from class: X.0MIX
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C571770MNw O3() {
                        return new C571770MNw(R.id.content, false, false, 6);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        GenericDraweeHierarchy hierarchy2;
                        GenericDraweeHierarchy hierarchy3;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        if (ABIMExperienceOptPart1.LJFF()) {
                            RemoteImageView remoteImageView = this.M4;
                            if (remoteImageView != null && (hierarchy3 = remoteImageView.getHierarchy()) != null) {
                                hierarchy3.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                            }
                            RemoteImageView remoteImageView2 = this.P4;
                            if (remoteImageView2 != null && (hierarchy2 = remoteImageView2.getHierarchy()) != null) {
                                hierarchy2.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
                            }
                            RemoteImageView remoteImageView3 = this.R4;
                            if (remoteImageView3 != null && (hierarchy = remoteImageView3.getHierarchy()) != null) {
                                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), 0.0f));
                            }
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 309));
                            this.V1.LJIIL(contentViewContainer);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean zIsSelf = message.isSelf();
                        return new C575070MaE(context, message, baseContent, zIsSelf) { // from class: X.0MIY
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, zIsSelf);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i66, List payloads) throws Resources.NotFoundException {
                        UrlModel coverThumb;
                        List<C1746200vQt> listLJIIJJI;
                        UrlModel urlModel;
                        UrlModel urlModel2;
                        List<UrlModel> awemeCoverList;
                        List<UrlModel> awemeCoverList2;
                        List<UrlModel> awemeCoverList3;
                        long userCount;
                        String musicName;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i66, payloads);
                        DmtTextView dmtTextView = this.N4;
                        UrlModel urlModel3 = null;
                        if (dmtTextView != null) {
                            ShareMusicContent shareMusicContent = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent != null) {
                                musicName = shareMusicContent.getMusicName();
                            } else {
                                musicName = null;
                            }
                            dmtTextView.setText(musicName);
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        ShareMusicContent shareMusicContent2 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent2 != null) {
                            coverThumb = shareMusicContent2.getCoverThumb();
                        } else {
                            coverThumb = null;
                        }
                        c555440Ljf.LIZ.setUrlModel(coverThumb);
                        c555440Ljf.LIZ("cause_ShareMusicViewHolder");
                        Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt);
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJJIIZ = drawable;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f114507);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            Object[] objArr = new Object[1];
                            ShareMusicContent shareMusicContent3 = (ShareMusicContent) item.LIZIZ;
                            if (shareMusicContent3 != null) {
                                userCount = shareMusicContent3.getUserCount();
                            } else {
                                userCount = 0;
                            }
                            objArr[0] = C1HGM.LIZ(userCount);
                            String str = String.format(string, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView3.setText(str);
                        }
                        C577040MdP c577040MdP = (C577040MdP) this.v2;
                        if (c577040MdP != null) {
                            listLJIIJJI = c577040MdP.LJIIJJI();
                        } else {
                            listLJIIJJI = null;
                        }
                        if (listLJIIJJI != null && listLJIIJJI.size() > 2) {
                            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(0), this.P4, null, null, null, false);
                            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(1), this.Q4, null, null, null, false);
                            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(2), this.R4, null, null, null, false);
                            return;
                        }
                        C555440Ljf c555440Ljf2 = new C555440Ljf(this.P4);
                        c555440Ljf2.LIZ("cause_ShareMusicViewHolder2");
                        ShareMusicContent shareMusicContent4 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent4 != null && (awemeCoverList3 = shareMusicContent4.getAwemeCoverList()) != null) {
                            urlModel = awemeCoverList3.get(0);
                        } else {
                            urlModel = null;
                        }
                        c555440Ljf2.LIZ.setUrlModel(urlModel);
                        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        C555440Ljf c555440Ljf3 = new C555440Ljf(this.Q4);
                        c555440Ljf3.LIZ("cause_ShareMusicViewHolder3");
                        ShareMusicContent shareMusicContent5 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent5 != null && (awemeCoverList2 = shareMusicContent5.getAwemeCoverList()) != null) {
                            urlModel2 = awemeCoverList2.get(1);
                        } else {
                            urlModel2 = null;
                        }
                        c555440Ljf3.LIZ.setUrlModel(urlModel2);
                        ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                        C555440Ljf c555440Ljf4 = new C555440Ljf(this.R4);
                        c555440Ljf4.LIZ("cause_ShareMusicViewHolder4");
                        ShareMusicContent shareMusicContent6 = (ShareMusicContent) item.LIZIZ;
                        if (shareMusicContent6 != null && (awemeCoverList = shareMusicContent6.getAwemeCoverList()) != null) {
                            urlModel3 = awemeCoverList.get(2);
                        }
                        c555440Ljf4.LIZ.setUrlModel(urlModel3);
                        ImFrescoHelper.loadFresco(c555440Ljf4.LIZ);
                    }
                };
            }
        };
        abstractC1704780uM5128.LIZJ(false);
        linkedHashMap3.put(numValueOf130, abstractC1704780uM5128);
        linkedHashMap2.put(Integer.valueOf(iLIZ65), "MusicData");
        linkedHashMap2.put(Integer.valueOf(i65), "MusicData");
        int iLIZ66 = LIZ();
        int i66 = iLIZ66 + 1;
        linkedHashMap.put(C0MTS.class, new Pair(Integer.valueOf(iLIZ66), Integer.valueOf(i66)));
        Integer numValueOf131 = Integer.valueOf(iLIZ66);
        AbstractC1704780uM5<ModularNoticeReplyVH> abstractC1704780uM5129 = new AbstractC1704780uM5<ModularNoticeReplyVH>() { // from class: X.0Mea
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a3;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(134);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ModularNoticeReplyVH(itemView);
            }
        };
        abstractC1704780uM5129.LIZJ(true);
        linkedHashMap3.put(numValueOf131, abstractC1704780uM5129);
        Integer numValueOf132 = Integer.valueOf(i66);
        AbstractC1704780uM5<ModularNoticeReplyVH> abstractC1704780uM5130 = new AbstractC1704780uM5<ModularNoticeReplyVH>() { // from class: X.0Mea
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a3;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(134);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ModularNoticeReplyVH(itemView);
            }
        };
        abstractC1704780uM5130.LIZJ(false);
        linkedHashMap3.put(numValueOf132, abstractC1704780uM5130);
        linkedHashMap2.put(Integer.valueOf(iLIZ66), "ModularNoticeReplyData");
        linkedHashMap2.put(Integer.valueOf(i66), "ModularNoticeReplyData");
        int iLIZ67 = LIZ();
        int i67 = iLIZ67 + 1;
        linkedHashMap.put(C573310MTu.class, new Pair(Integer.valueOf(iLIZ67), Integer.valueOf(i67)));
        Integer numValueOf133 = Integer.valueOf(iLIZ67);
        AbstractC1704780uM5<C1730690v1s> abstractC1704780uM5131 = new AbstractC1704780uM5<C1730690v1s>() { // from class: X.0Mfs
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19fb;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9984);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1730690v1s(itemView);
            }
        };
        abstractC1704780uM5131.LIZJ(true);
        linkedHashMap3.put(numValueOf133, abstractC1704780uM5131);
        Integer numValueOf134 = Integer.valueOf(i67);
        AbstractC1704780uM5<C1730690v1s> abstractC1704780uM5132 = new AbstractC1704780uM5<C1730690v1s>() { // from class: X.0Mfs
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19fb;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9984);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1730690v1s(itemView);
            }
        };
        abstractC1704780uM5132.LIZJ(false);
        linkedHashMap3.put(numValueOf134, abstractC1704780uM5132);
        linkedHashMap2.put(Integer.valueOf(iLIZ67), "OneCardBannerData");
        linkedHashMap2.put(Integer.valueOf(i67), "OneCardBannerData");
        int iLIZ68 = LIZ();
        int i68 = iLIZ68 + 1;
        linkedHashMap.put(C0MX6.class, new Pair(Integer.valueOf(iLIZ68), Integer.valueOf(i68)));
        Integer numValueOf135 = Integer.valueOf(iLIZ68);
        AbstractC1704780uM5<C1730680v1r> abstractC1704780uM5133 = new AbstractC1704780uM5<C1730680v1r>() { // from class: X.0Mft
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1918;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(88);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1730680v1r(itemView);
            }
        };
        abstractC1704780uM5133.LIZJ(true);
        linkedHashMap3.put(numValueOf135, abstractC1704780uM5133);
        Integer numValueOf136 = Integer.valueOf(i68);
        AbstractC1704780uM5<C1730680v1r> abstractC1704780uM5134 = new AbstractC1704780uM5<C1730680v1r>() { // from class: X.0Mft
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1918;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(88);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1730680v1r(itemView);
            }
        };
        abstractC1704780uM5134.LIZJ(false);
        linkedHashMap3.put(numValueOf136, abstractC1704780uM5134);
        linkedHashMap2.put(Integer.valueOf(iLIZ68), "OneCardData");
        linkedHashMap2.put(Integer.valueOf(i68), "OneCardData");
        int iLIZ69 = LIZ();
        int i69 = iLIZ69 + 1;
        linkedHashMap.put(C0MKJ.class, new Pair(Integer.valueOf(iLIZ69), Integer.valueOf(i69)));
        Integer numValueOf137 = Integer.valueOf(iLIZ69);
        AbstractC1704780uM5<C570430MIs> abstractC1704780uM5135 = new AbstractC1704780uM5<C570430MIs>() { // from class: X.0MfN
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(20);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MKJ>(itemView) { // from class: X.0MIs
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MIt
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i70, List payloads) throws Resources.NotFoundException {
                        String subtitle;
                        long userCount;
                        String title;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i70, payloads);
                        SharePoiContent sharePoiContent = (SharePoiContent) item.LIZIZ;
                        DmtTextView dmtTextView = this.N4;
                        String subtitle2 = null;
                        if (dmtTextView != null) {
                            if (sharePoiContent != null) {
                                title = sharePoiContent.getTitle();
                            } else {
                                title = null;
                            }
                            dmtTextView.setText(title);
                        }
                        DmtTextView dmtTextView2 = this.P4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        if (sharePoiContent != null) {
                            subtitle = sharePoiContent.getSubtitle();
                        } else {
                            subtitle = null;
                        }
                        if (TextUtils.isEmpty(subtitle)) {
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f11465d);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                Object[] objArr = new Object[1];
                                if (sharePoiContent != null) {
                                    userCount = sharePoiContent.getUserCount();
                                } else {
                                    userCount = 0;
                                }
                                objArr[0] = C1HGM.LIZ(userCount);
                                String str = String.format(string, Arrays.copyOf(objArr, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView3.setText(str);
                            }
                        } else {
                            DmtTextView dmtTextView4 = this.P4;
                            if (dmtTextView4 != null) {
                                if (sharePoiContent != null) {
                                    subtitle2 = sharePoiContent.getSubtitle();
                                }
                                dmtTextView4.setText(subtitle2);
                            }
                        }
                        DmtTextView dmtTextView5 = this.Q4;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setText(R.string.__res_0x7f114659);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        c555440Ljf.LIZ.LJ = R.drawable.im_icon_poi_message_icon;
                        c555440Ljf.LIZ("cause_SharePoiSimpleViewHolder");
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                        frescoLoadParams.LJJIIZ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 310));
                        }
                        this.V1.LJIIL(this.x);
                        C1705410uN6.LIZ(new C1705400uN5(3, Z2(), this.C1, this.n4));
                    }
                };
            }
        };
        abstractC1704780uM5135.LIZJ(true);
        linkedHashMap3.put(numValueOf137, abstractC1704780uM5135);
        Integer numValueOf138 = Integer.valueOf(i69);
        AbstractC1704780uM5<C570430MIs> abstractC1704780uM5136 = new AbstractC1704780uM5<C570430MIs>() { // from class: X.0MfN
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(20);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MKJ>(itemView) { // from class: X.0MIs
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MIt
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i70, List payloads) throws Resources.NotFoundException {
                        String subtitle;
                        long userCount;
                        String title;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i70, payloads);
                        SharePoiContent sharePoiContent = (SharePoiContent) item.LIZIZ;
                        DmtTextView dmtTextView = this.N4;
                        String subtitle2 = null;
                        if (dmtTextView != null) {
                            if (sharePoiContent != null) {
                                title = sharePoiContent.getTitle();
                            } else {
                                title = null;
                            }
                            dmtTextView.setText(title);
                        }
                        DmtTextView dmtTextView2 = this.P4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setVisibility(0);
                        }
                        if (sharePoiContent != null) {
                            subtitle = sharePoiContent.getSubtitle();
                        } else {
                            subtitle = null;
                        }
                        if (TextUtils.isEmpty(subtitle)) {
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                String string = this.itemView.getContext().getResources().getString(R.string.__res_0x7f11465d);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                Object[] objArr = new Object[1];
                                if (sharePoiContent != null) {
                                    userCount = sharePoiContent.getUserCount();
                                } else {
                                    userCount = 0;
                                }
                                objArr[0] = C1HGM.LIZ(userCount);
                                String str = String.format(string, Arrays.copyOf(objArr, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                dmtTextView3.setText(str);
                            }
                        } else {
                            DmtTextView dmtTextView4 = this.P4;
                            if (dmtTextView4 != null) {
                                if (sharePoiContent != null) {
                                    subtitle2 = sharePoiContent.getSubtitle();
                                }
                                dmtTextView4.setText(subtitle2);
                            }
                        }
                        DmtTextView dmtTextView5 = this.Q4;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setText(R.string.__res_0x7f114659);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        c555440Ljf.LIZ.LJ = R.drawable.im_icon_poi_message_icon;
                        c555440Ljf.LIZ("cause_SharePoiSimpleViewHolder");
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                        frescoLoadParams.LJJIIZ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 310));
                        }
                        this.V1.LJIIL(this.x);
                        C1705410uN6.LIZ(new C1705400uN5(3, Z2(), this.C1, this.n4));
                    }
                };
            }
        };
        abstractC1704780uM5136.LIZJ(false);
        linkedHashMap3.put(numValueOf138, abstractC1704780uM5136);
        linkedHashMap2.put(Integer.valueOf(iLIZ69), "SimpleSharePoiData");
        linkedHashMap2.put(Integer.valueOf(i69), "SimpleSharePoiData");
        int iLIZ70 = LIZ();
        int i70 = iLIZ70 + 1;
        linkedHashMap.put(C0MK8.class, new Pair(Integer.valueOf(iLIZ70), Integer.valueOf(i70)));
        Integer numValueOf139 = Integer.valueOf(iLIZ70);
        AbstractC1704780uM5<C570460MIv> abstractC1704780uM5137 = new AbstractC1704780uM5<C570460MIv>() { // from class: X.0MfO
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ca;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(20);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MK8>(itemView) { // from class: X.0MIv
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;
                    public ViewGroup S4;
                    public ViewGroup T4;
                    public TextView U4;
                    public TextView V4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.S4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6j);
                        this.T4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id._3_w_res_0x7f0ac454);
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6n);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6f);
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        boolean z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.rl5) instanceof RecyclerViewGradualItemLayoutX;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    public final void o4(SharePoiContent sharePoiContent) {
                        boolean z;
                        String price;
                        Integer intOrNull;
                        int iIntValue;
                        if (sharePoiContent != null) {
                            DmtTextView dmtTextView = this.O4;
                            if (dmtTextView != null) {
                                dmtTextView.setVisibility(0);
                            }
                            boolean z2 = true;
                            String strRelease = "";
                            if (!TextUtils.isEmpty(sharePoiContent.getPoiType())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("");
                                sb.append(sharePoiContent.getPoiType());
                                strRelease = StringBuilderCache.release(sb);
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!TextUtils.isEmpty(sharePoiContent.getPrice()) && (price = sharePoiContent.getPrice()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(price)) != null && (iIntValue = intOrNull.intValue()) > 0) {
                                if (z) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(" · 人均");
                                    sb2.append(iIntValue);
                                    strRelease = StringBuilderCache.release(sb2);
                                    z2 = z;
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strRelease);
                                    sb3.append("人均");
                                    sb3.append(iIntValue);
                                    strRelease = StringBuilderCache.release(sb3);
                                }
                            } else {
                                z2 = z;
                            }
                            if (!TextUtils.isEmpty(sharePoiContent.getLocation())) {
                                if (z2) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strRelease);
                                    sb4.append(" · ");
                                    sb4.append(sharePoiContent.getLocation());
                                    strRelease = StringBuilderCache.release(sb4);
                                } else {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(strRelease);
                                    sb5.append(sharePoiContent.getLocation());
                                    strRelease = StringBuilderCache.release(sb5);
                                }
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setText(strRelease);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(baseContent, this, context, z) { // from class: X.0MIw
                            public final /* synthetic */ C570460MIv LJIIJ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                C570460MIv c570460MIv = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c570460MIv.getClass();
                                if (C0MJ0.LIZ(message2) && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                C570460MIv c570460MIv = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c570460MIv.getClass();
                                if (C0MJ0.LIZ(message2) && (!(this instanceof C570260MIb))) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                C570460MIv c570460MIv = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c570460MIv.getClass();
                                if (C0MJ0.LIZ(message2) && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, this.LJIIIZ, baseContent, z);
                                this.LJIIJ = this;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i71, List payloads) {
                        List<UrlModel> coverUrl;
                        List<UrlModel> coverUrl2;
                        String title;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i71, payloads);
                        SharePoiContent sharePoiContent = (SharePoiContent) item.LIZIZ;
                        if (!C0MJ0.LIZ(Z2())) {
                            ViewGroup viewGroup = this.S4;
                            if (viewGroup != null) {
                                viewGroup.setVisibility(0);
                            }
                            ViewGroup viewGroup2 = this.T4;
                            if (viewGroup2 != null) {
                                viewGroup2.setVisibility(8);
                            }
                            TextView textView = this.U4;
                            if (textView != null) {
                                textView.setText(C0FEA.LIZ(R.string.__res_0x7f114a62));
                            }
                            TextView textView2 = this.V4;
                            if (textView2 != null) {
                                textView2.setText(C0FEA.LIZ(R.string.__res_0x7f114a61));
                            }
                            Q3();
                        } else {
                            ViewGroup viewGroup3 = this.S4;
                            if (viewGroup3 != null) {
                                viewGroup3.setVisibility(8);
                            }
                            ViewGroup viewGroup4 = this.T4;
                            if (viewGroup4 != null) {
                                viewGroup4.setVisibility(0);
                            }
                            DmtTextView dmtTextView = this.N4;
                            UrlModel urlModel = null;
                            if (dmtTextView != null) {
                                if (sharePoiContent != null) {
                                    title = sharePoiContent.getTitle();
                                } else {
                                    title = null;
                                }
                                dmtTextView.setText(title);
                            }
                            if (sharePoiContent != null && (coverUrl = sharePoiContent.getCoverUrl()) != null && coverUrl.size() >= 1) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                                c555440Ljf.LIZ("cause_SharePoiViewHolder");
                                if (sharePoiContent != null && (coverUrl2 = sharePoiContent.getCoverUrl()) != null) {
                                    urlModel = coverUrl2.get(0);
                                }
                                c555440Ljf.LIZ.setUrlModel(urlModel);
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_default_icon);
                                frescoLoadParams.LJJIIZ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_default_icon);
                                ImFrescoHelper.loadFresco(frescoLoadParams);
                                o4(sharePoiContent);
                            } else {
                                C555440Ljf c555440Ljf2 = new C555440Ljf(this.M4);
                                c555440Ljf2.LIZ("cause_SharePoiViewHolder2");
                                FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                                frescoLoadParams2.LJ = R.drawable.im_icon_poi_message_icon;
                                frescoLoadParams2.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                                frescoLoadParams2.LJJIIZ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                                ImFrescoHelper.loadFresco(frescoLoadParams2);
                                o4(sharePoiContent);
                                RemoteImageView remoteImageView = this.P4;
                                if (remoteImageView != null) {
                                    remoteImageView.setVisibility(8);
                                }
                                RemoteImageView remoteImageView2 = this.Q4;
                                if (remoteImageView2 != null) {
                                    remoteImageView2.setVisibility(8);
                                }
                                RemoteImageView remoteImageView3 = this.R4;
                                if (remoteImageView3 != null) {
                                    remoteImageView3.setVisibility(8);
                                }
                            }
                        }
                        C1705410uN6.LIZ(new C1705400uN5(3, Z2(), this.C1, this.n4));
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 311));
                        }
                        this.V1.LJIIL(this.x);
                    }
                };
            }
        };
        abstractC1704780uM5137.LIZJ(true);
        linkedHashMap3.put(numValueOf139, abstractC1704780uM5137);
        Integer numValueOf140 = Integer.valueOf(i70);
        AbstractC1704780uM5<C570460MIv> abstractC1704780uM5138 = new AbstractC1704780uM5<C570460MIv>() { // from class: X.0MfO
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ca;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(20);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MK8>(itemView) { // from class: X.0MIv
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;
                    public ViewGroup S4;
                    public ViewGroup T4;
                    public TextView U4;
                    public TextView V4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.S4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6j);
                        this.T4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id._3_w_res_0x7f0ac454);
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6n);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6f);
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        boolean z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.rl5) instanceof RecyclerViewGradualItemLayoutX;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    public final void o4(SharePoiContent sharePoiContent) {
                        boolean z;
                        String price;
                        Integer intOrNull;
                        int iIntValue;
                        if (sharePoiContent != null) {
                            DmtTextView dmtTextView = this.O4;
                            if (dmtTextView != null) {
                                dmtTextView.setVisibility(0);
                            }
                            boolean z2 = true;
                            String strRelease = "";
                            if (!TextUtils.isEmpty(sharePoiContent.getPoiType())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("");
                                sb.append(sharePoiContent.getPoiType());
                                strRelease = StringBuilderCache.release(sb);
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!TextUtils.isEmpty(sharePoiContent.getPrice()) && (price = sharePoiContent.getPrice()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(price)) != null && (iIntValue = intOrNull.intValue()) > 0) {
                                if (z) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(" · 人均");
                                    sb2.append(iIntValue);
                                    strRelease = StringBuilderCache.release(sb2);
                                    z2 = z;
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strRelease);
                                    sb3.append("人均");
                                    sb3.append(iIntValue);
                                    strRelease = StringBuilderCache.release(sb3);
                                }
                            } else {
                                z2 = z;
                            }
                            if (!TextUtils.isEmpty(sharePoiContent.getLocation())) {
                                if (z2) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strRelease);
                                    sb4.append(" · ");
                                    sb4.append(sharePoiContent.getLocation());
                                    strRelease = StringBuilderCache.release(sb4);
                                } else {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(strRelease);
                                    sb5.append(sharePoiContent.getLocation());
                                    strRelease = StringBuilderCache.release(sb5);
                                }
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setText(strRelease);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(baseContent, this, context, z) { // from class: X.0MIw
                            public final /* synthetic */ C570460MIv LJIIJ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                if (ImRefMsgUIOptExp.LIZ()) {
                                    return true;
                                }
                                return this instanceof C0MFT;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                C570460MIv c570460MIv = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c570460MIv.getClass();
                                if (C0MJ0.LIZ(message2) && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                C570460MIv c570460MIv = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c570460MIv.getClass();
                                if (C0MJ0.LIZ(message2) && (!(this instanceof C570260MIb))) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                C570460MIv c570460MIv = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c570460MIv.getClass();
                                if (C0MJ0.LIZ(message2) && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, this.LJIIIZ, baseContent, z);
                                this.LJIIJ = this;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i71, List payloads) {
                        List<UrlModel> coverUrl;
                        List<UrlModel> coverUrl2;
                        String title;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i71, payloads);
                        SharePoiContent sharePoiContent = (SharePoiContent) item.LIZIZ;
                        if (!C0MJ0.LIZ(Z2())) {
                            ViewGroup viewGroup = this.S4;
                            if (viewGroup != null) {
                                viewGroup.setVisibility(0);
                            }
                            ViewGroup viewGroup2 = this.T4;
                            if (viewGroup2 != null) {
                                viewGroup2.setVisibility(8);
                            }
                            TextView textView = this.U4;
                            if (textView != null) {
                                textView.setText(C0FEA.LIZ(R.string.__res_0x7f114a62));
                            }
                            TextView textView2 = this.V4;
                            if (textView2 != null) {
                                textView2.setText(C0FEA.LIZ(R.string.__res_0x7f114a61));
                            }
                            Q3();
                        } else {
                            ViewGroup viewGroup3 = this.S4;
                            if (viewGroup3 != null) {
                                viewGroup3.setVisibility(8);
                            }
                            ViewGroup viewGroup4 = this.T4;
                            if (viewGroup4 != null) {
                                viewGroup4.setVisibility(0);
                            }
                            DmtTextView dmtTextView = this.N4;
                            UrlModel urlModel = null;
                            if (dmtTextView != null) {
                                if (sharePoiContent != null) {
                                    title = sharePoiContent.getTitle();
                                } else {
                                    title = null;
                                }
                                dmtTextView.setText(title);
                            }
                            if (sharePoiContent != null && (coverUrl = sharePoiContent.getCoverUrl()) != null && coverUrl.size() >= 1) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                                c555440Ljf.LIZ("cause_SharePoiViewHolder");
                                if (sharePoiContent != null && (coverUrl2 = sharePoiContent.getCoverUrl()) != null) {
                                    urlModel = coverUrl2.get(0);
                                }
                                c555440Ljf.LIZ.setUrlModel(urlModel);
                                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                                frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_default_icon);
                                frescoLoadParams.LJJIIZ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_default_icon);
                                ImFrescoHelper.loadFresco(frescoLoadParams);
                                o4(sharePoiContent);
                            } else {
                                C555440Ljf c555440Ljf2 = new C555440Ljf(this.M4);
                                c555440Ljf2.LIZ("cause_SharePoiViewHolder2");
                                FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                                frescoLoadParams2.LJ = R.drawable.im_icon_poi_message_icon;
                                frescoLoadParams2.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                                frescoLoadParams2.LJJIIZ = ResUtilKt.getDrawable(R.drawable.im_icon_poi_message_icon);
                                ImFrescoHelper.loadFresco(frescoLoadParams2);
                                o4(sharePoiContent);
                                RemoteImageView remoteImageView = this.P4;
                                if (remoteImageView != null) {
                                    remoteImageView.setVisibility(8);
                                }
                                RemoteImageView remoteImageView2 = this.Q4;
                                if (remoteImageView2 != null) {
                                    remoteImageView2.setVisibility(8);
                                }
                                RemoteImageView remoteImageView3 = this.R4;
                                if (remoteImageView3 != null) {
                                    remoteImageView3.setVisibility(8);
                                }
                            }
                        }
                        C1705410uN6.LIZ(new C1705400uN5(3, Z2(), this.C1, this.n4));
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 311));
                        }
                        this.V1.LJIIL(this.x);
                    }
                };
            }
        };
        abstractC1704780uM5138.LIZJ(false);
        linkedHashMap3.put(numValueOf140, abstractC1704780uM5138);
        linkedHashMap2.put(Integer.valueOf(iLIZ70), "SharePoiData");
        linkedHashMap2.put(Integer.valueOf(i70), "SharePoiData");
        int iLIZ71 = LIZ();
        int i71 = iLIZ71 + 1;
        linkedHashMap.put(C0MS7.class, new Pair(Integer.valueOf(iLIZ71), Integer.valueOf(i71)));
        Integer numValueOf141 = Integer.valueOf(iLIZ71);
        AbstractC1704780uM5<C0MXK> abstractC1704780uM5139 = new AbstractC1704780uM5<C0MXK>() { // from class: X.0MgB
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199e;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MXJ<C0MS7>(itemView) { // from class: X.0MXK
                    @Override // X.C0MXN
                    public final String r4() {
                        return "PunishFoldImageViewHolder";
                    }

                    @Override // X.C0MXJ, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        DuxTextView duxTextView = this.Q4;
                        if (duxTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("descTv");
                            duxTextView = null;
                        }
                        duxTextView.setText(R.string.__res_0x7f1146b9);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C0MXJ
                    public final void x4(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        T t2 = this.v2;
                        if (t2 != 0) {
                            BaseContent baseContent = (BaseContent) t2.LIZJ();
                            if (CommonExtKt.LJJJLL(t2.LIZ)) {
                                return;
                            }
                            int msgType = t2.LIZ.getMsgType();
                            if (msgType != 2) {
                                if (msgType != 12) {
                                    if (msgType != 27) {
                                        if (msgType != 108) {
                                            if (msgType != 111) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("unknown msgType ");
                                                sb.append(t2.LIZ.getMsgType());
                                                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                                return;
                                            }
                                            t4(view, String.valueOf(t2.LIZ.getMsgId()), null);
                                            return;
                                        }
                                        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent");
                                        String itemId = ((ShareCloseFriendContent) baseContent).getItemId();
                                        if (itemId != null && itemId.length() != 0) {
                                            C0MXN.s4(this, view, itemId, itemId);
                                            return;
                                        }
                                        return;
                                    }
                                    u4(view, baseContent);
                                    if (!(baseContent instanceof IThirdShareContent) || TextUtils.isEmpty(((IThirdShareContent) baseContent).getSDKClientKey())) {
                                        return;
                                    }
                                    C1724700usD.LJIIJ(t2.LIZ);
                                    return;
                                }
                                Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent");
                                t4(view, ((ShareAwemeContent) baseContent).getItemId(), null);
                                return;
                            }
                            u4(view, baseContent);
                            return;
                        }
                        throw new NullPointerException("itemData is required");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C0MXJ
                    public final void v4(C577040MdP item, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        BaseContent baseContent = (BaseContent) item.LIZJ();
                        int msgType = item.LIZ.getMsgType();
                        if (msgType != 2) {
                            if (msgType != 12) {
                                if (msgType != 27) {
                                    if (msgType != 108) {
                                        if (msgType != 111) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("unknown msgType ");
                                            sb.append(item.LIZ.getMsgType());
                                            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                            return;
                                        }
                                    }
                                }
                                Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IEncryptPictureContent");
                                o4(w4(), item, baseContent);
                                return;
                            }
                            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IPictureContent");
                            p4(w4(), item, baseContent);
                            return;
                        }
                        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent");
                        OnlyPictureContent onlyPictureContent = (OnlyPictureContent) baseContent;
                        SmartImageView smartImageViewW4 = w4();
                        UrlModel urlModelLJ = C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath());
                        if (smartImageViewW4 == null) {
                            return;
                        }
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageViewW4);
                        frescoLoadParams.setUrlModel(urlModelLJ);
                        frescoLoadParams.setCallerId("PunishFoldImageViewHolder");
                        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
                    }
                };
            }
        };
        abstractC1704780uM5139.LIZJ(true);
        linkedHashMap3.put(numValueOf141, abstractC1704780uM5139);
        Integer numValueOf142 = Integer.valueOf(i71);
        AbstractC1704780uM5<C0MXK> abstractC1704780uM5140 = new AbstractC1704780uM5<C0MXK>() { // from class: X.0MgB
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199e;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MXJ<C0MS7>(itemView) { // from class: X.0MXK
                    @Override // X.C0MXN
                    public final String r4() {
                        return "PunishFoldImageViewHolder";
                    }

                    @Override // X.C0MXJ, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        DuxTextView duxTextView = this.Q4;
                        if (duxTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("descTv");
                            duxTextView = null;
                        }
                        duxTextView.setText(R.string.__res_0x7f1146b9);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C0MXJ
                    public final void x4(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        T t2 = this.v2;
                        if (t2 != 0) {
                            BaseContent baseContent = (BaseContent) t2.LIZJ();
                            if (CommonExtKt.LJJJLL(t2.LIZ)) {
                                return;
                            }
                            int msgType = t2.LIZ.getMsgType();
                            if (msgType != 2) {
                                if (msgType != 12) {
                                    if (msgType != 27) {
                                        if (msgType != 108) {
                                            if (msgType != 111) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("unknown msgType ");
                                                sb.append(t2.LIZ.getMsgType());
                                                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                                return;
                                            }
                                            t4(view, String.valueOf(t2.LIZ.getMsgId()), null);
                                            return;
                                        }
                                        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent");
                                        String itemId = ((ShareCloseFriendContent) baseContent).getItemId();
                                        if (itemId != null && itemId.length() != 0) {
                                            C0MXN.s4(this, view, itemId, itemId);
                                            return;
                                        }
                                        return;
                                    }
                                    u4(view, baseContent);
                                    if (!(baseContent instanceof IThirdShareContent) || TextUtils.isEmpty(((IThirdShareContent) baseContent).getSDKClientKey())) {
                                        return;
                                    }
                                    C1724700usD.LJIIJ(t2.LIZ);
                                    return;
                                }
                                Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent");
                                t4(view, ((ShareAwemeContent) baseContent).getItemId(), null);
                                return;
                            }
                            u4(view, baseContent);
                            return;
                        }
                        throw new NullPointerException("itemData is required");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C0MXJ
                    public final void v4(C577040MdP item, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        BaseContent baseContent = (BaseContent) item.LIZJ();
                        int msgType = item.LIZ.getMsgType();
                        if (msgType != 2) {
                            if (msgType != 12) {
                                if (msgType != 27) {
                                    if (msgType != 108) {
                                        if (msgType != 111) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("unknown msgType ");
                                            sb.append(item.LIZ.getMsgType());
                                            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                            return;
                                        }
                                    }
                                }
                                Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IEncryptPictureContent");
                                o4(w4(), item, baseContent);
                                return;
                            }
                            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IPictureContent");
                            p4(w4(), item, baseContent);
                            return;
                        }
                        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent");
                        OnlyPictureContent onlyPictureContent = (OnlyPictureContent) baseContent;
                        SmartImageView smartImageViewW4 = w4();
                        UrlModel urlModelLJ = C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath());
                        if (smartImageViewW4 == null) {
                            return;
                        }
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageViewW4);
                        frescoLoadParams.setUrlModel(urlModelLJ);
                        frescoLoadParams.setCallerId("PunishFoldImageViewHolder");
                        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
                    }
                };
            }
        };
        abstractC1704780uM5140.LIZJ(false);
        linkedHashMap3.put(numValueOf142, abstractC1704780uM5140);
        linkedHashMap2.put(Integer.valueOf(iLIZ71), "PunishFoldImageData");
        linkedHashMap2.put(Integer.valueOf(i71), "PunishFoldImageData");
        int iLIZ72 = LIZ();
        int i72 = iLIZ72 + 1;
        linkedHashMap.put(C0MTA.class, new Pair(Integer.valueOf(iLIZ72), Integer.valueOf(i72)));
        Integer numValueOf143 = Integer.valueOf(iLIZ72);
        AbstractC1704780uM5<C0MD6> abstractC1704780uM5141 = new AbstractC1704780uM5<C0MD6>() { // from class: X.0MgC
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199f;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MD6(itemView);
            }
        };
        abstractC1704780uM5141.LIZJ(true);
        linkedHashMap3.put(numValueOf143, abstractC1704780uM5141);
        Integer numValueOf144 = Integer.valueOf(i72);
        AbstractC1704780uM5<C0MD6> abstractC1704780uM5142 = new AbstractC1704780uM5<C0MD6>() { // from class: X.0MgC
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199f;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MD6(itemView);
            }
        };
        abstractC1704780uM5142.LIZJ(false);
        linkedHashMap3.put(numValueOf144, abstractC1704780uM5142);
        linkedHashMap2.put(Integer.valueOf(iLIZ72), "PunishFoldTextData");
        linkedHashMap2.put(Integer.valueOf(i72), "PunishFoldTextData");
        int iLIZ73 = LIZ();
        int i73 = iLIZ73 + 1;
        linkedHashMap.put(C0MS8.class, new Pair(Integer.valueOf(iLIZ73), Integer.valueOf(i73)));
        Integer numValueOf145 = Integer.valueOf(iLIZ73);
        AbstractC1704780uM5<C0MXL> abstractC1704780uM5143 = new AbstractC1704780uM5<C0MXL>() { // from class: X.0MgD
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199e;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MXJ<C0MS8>(itemView) { // from class: X.0MXL
                    @Override // X.C0MXN
                    public final String r4() {
                        return "PunishFoldVideoViewHolder";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C0MXJ
                    public final void x4(View view) {
                        List<Message> listEmptyList;
                        Intrinsics.checkNotNullParameter(view, "view");
                        T t2 = this.v2;
                        if (t2 != 0) {
                            BaseContent content = (BaseContent) t2.LIZJ();
                            if (CommonExtKt.LJJJLL(Z2())) {
                                return;
                            }
                            int msgType = t2.LIZ.getMsgType();
                            if (msgType != 8) {
                                if (msgType != 30) {
                                    if (msgType != 77) {
                                        if (msgType != 108) {
                                            if (msgType != 154) {
                                                if (msgType != 116) {
                                                    if (msgType != 117) {
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("unknown msgType ");
                                                        sb.append(t2.LIZ.getMsgType());
                                                        C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                                        return;
                                                    }
                                                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent");
                                                    C1732430v4g.LJIIIZ((ShareLongVideoContent) content);
                                                    return;
                                                }
                                                t4(view, String.valueOf(t2.LIZ.getMsgId()), null);
                                                return;
                                            }
                                        } else {
                                            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent");
                                            String itemId = ((ShareCloseFriendContent) content).getItemId();
                                            if (itemId != null && itemId.length() != 0) {
                                                C0MXN.s4(this, view, itemId, itemId);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } else {
                                    if (PlatformAbility.LIZIZ.getLive().isLiveTalkRoomFloatWindowShowing()) {
                                        Context context = this.itemView.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        UIUtils.displayToast(context, R.string.__res_0x7f1143b9);
                                        return;
                                    }
                                    Intrinsics.checkNotNullParameter(content, "content");
                                    Message messageZ2 = Z2();
                                    AdapterController<Message> adapterController = this.M4;
                                    if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    AbstractC1714740uc9 abstractC1714740uc9 = this.N4;
                                    SessionInfo sessionInfo = this.n4;
                                    boolean z = this.itemView.getContext() instanceof FragmentActivity;
                                    C1732430v4g.LJIIJ(view, content, messageZ2, view, false, listEmptyList, abstractC1714740uc9, sessionInfo);
                                    return;
                                }
                            }
                            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                            ShareAwemeContent shareAwemeContent = (ShareAwemeContent) content;
                            t4(view, shareAwemeContent.getItemId(), C1732570v4u.LIZ(t2.LIZ, shareAwemeContent));
                            return;
                        }
                        throw new NullPointerException("itemData is required");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C0MXJ
                    public final void v4(C577040MdP item, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        BaseContent baseContent = (BaseContent) item.LIZJ();
                        int msgType = item.LIZ.getMsgType();
                        DuxTextView duxTextView = null;
                        if (msgType == 77) {
                            DuxTextView duxTextView2 = this.Q4;
                            if (duxTextView2 != null) {
                                duxTextView = duxTextView2;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                            }
                            duxTextView.setText(R.string.__res_0x7f1146ba);
                        } else {
                            DuxTextView duxTextView3 = this.Q4;
                            if (duxTextView3 != null) {
                                duxTextView = duxTextView3;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                            }
                            duxTextView.setText(R.string.__res_0x7f1146bb);
                            if (msgType != 8) {
                                if (msgType != 30) {
                                    if (msgType != 77 && msgType != 108) {
                                        if (msgType != 116) {
                                            if (msgType != 117) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("unknown msgType ");
                                                sb.append(msgType);
                                                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                                return;
                                            }
                                        } else {
                                            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IEncryptPictureContent");
                                            o4(w4(), item, baseContent);
                                            return;
                                        }
                                    }
                                } else {
                                    Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
                                    Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
                                    StoryVideoPreloadHelper storyVideoPreloadHelperLIZ = C0MXM.LIZ();
                                    Message message = item.LIZ;
                                    Context context = this.itemView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    storyVideoPreloadHelperLIZ.LJ(context, message, (StoryVideoContent) baseContent);
                                    o4(w4(), item, baseContent);
                                    return;
                                }
                            }
                        }
                        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IPictureContent");
                        p4(w4(), item, baseContent);
                    }
                };
            }
        };
        abstractC1704780uM5143.LIZJ(true);
        linkedHashMap3.put(numValueOf145, abstractC1704780uM5143);
        Integer numValueOf146 = Integer.valueOf(i73);
        AbstractC1704780uM5<C0MXL> abstractC1704780uM5144 = new AbstractC1704780uM5<C0MXL>() { // from class: X.0MgD
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199e;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MXJ<C0MS8>(itemView) { // from class: X.0MXL
                    @Override // X.C0MXN
                    public final String r4() {
                        return "PunishFoldVideoViewHolder";
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C0MXJ
                    public final void x4(View view) {
                        List<Message> listEmptyList;
                        Intrinsics.checkNotNullParameter(view, "view");
                        T t2 = this.v2;
                        if (t2 != 0) {
                            BaseContent content = (BaseContent) t2.LIZJ();
                            if (CommonExtKt.LJJJLL(Z2())) {
                                return;
                            }
                            int msgType = t2.LIZ.getMsgType();
                            if (msgType != 8) {
                                if (msgType != 30) {
                                    if (msgType != 77) {
                                        if (msgType != 108) {
                                            if (msgType != 154) {
                                                if (msgType != 116) {
                                                    if (msgType != 117) {
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("unknown msgType ");
                                                        sb.append(t2.LIZ.getMsgType());
                                                        C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                                        return;
                                                    }
                                                    Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent");
                                                    C1732430v4g.LJIIIZ((ShareLongVideoContent) content);
                                                    return;
                                                }
                                                t4(view, String.valueOf(t2.LIZ.getMsgId()), null);
                                                return;
                                            }
                                        } else {
                                            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent");
                                            String itemId = ((ShareCloseFriendContent) content).getItemId();
                                            if (itemId != null && itemId.length() != 0) {
                                                C0MXN.s4(this, view, itemId, itemId);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } else {
                                    if (PlatformAbility.LIZIZ.getLive().isLiveTalkRoomFloatWindowShowing()) {
                                        Context context = this.itemView.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        UIUtils.displayToast(context, R.string.__res_0x7f1143b9);
                                        return;
                                    }
                                    Intrinsics.checkNotNullParameter(content, "content");
                                    Message messageZ2 = Z2();
                                    AdapterController<Message> adapterController = this.M4;
                                    if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    AbstractC1714740uc9 abstractC1714740uc9 = this.N4;
                                    SessionInfo sessionInfo = this.n4;
                                    boolean z = this.itemView.getContext() instanceof FragmentActivity;
                                    C1732430v4g.LJIIJ(view, content, messageZ2, view, false, listEmptyList, abstractC1714740uc9, sessionInfo);
                                    return;
                                }
                            }
                            Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                            ShareAwemeContent shareAwemeContent = (ShareAwemeContent) content;
                            t4(view, shareAwemeContent.getItemId(), C1732570v4u.LIZ(t2.LIZ, shareAwemeContent));
                            return;
                        }
                        throw new NullPointerException("itemData is required");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C0MXJ
                    public final void v4(C577040MdP item, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        BaseContent baseContent = (BaseContent) item.LIZJ();
                        int msgType = item.LIZ.getMsgType();
                        DuxTextView duxTextView = null;
                        if (msgType == 77) {
                            DuxTextView duxTextView2 = this.Q4;
                            if (duxTextView2 != null) {
                                duxTextView = duxTextView2;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                            }
                            duxTextView.setText(R.string.__res_0x7f1146ba);
                        } else {
                            DuxTextView duxTextView3 = this.Q4;
                            if (duxTextView3 != null) {
                                duxTextView = duxTextView3;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("descTv");
                            }
                            duxTextView.setText(R.string.__res_0x7f1146bb);
                            if (msgType != 8) {
                                if (msgType != 30) {
                                    if (msgType != 77 && msgType != 108) {
                                        if (msgType != 116) {
                                            if (msgType != 117) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("unknown msgType ");
                                                sb.append(msgType);
                                                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
                                                return;
                                            }
                                        } else {
                                            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IEncryptPictureContent");
                                            o4(w4(), item, baseContent);
                                            return;
                                        }
                                    }
                                } else {
                                    Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent");
                                    Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
                                    StoryVideoPreloadHelper storyVideoPreloadHelperLIZ = C0MXM.LIZ();
                                    Message message = item.LIZ;
                                    Context context = this.itemView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    storyVideoPreloadHelperLIZ.LJ(context, message, (StoryVideoContent) baseContent);
                                    o4(w4(), item, baseContent);
                                    return;
                                }
                            }
                        }
                        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.media.IPictureContent");
                        p4(w4(), item, baseContent);
                    }
                };
            }
        };
        abstractC1704780uM5144.LIZJ(false);
        linkedHashMap3.put(numValueOf146, abstractC1704780uM5144);
        linkedHashMap2.put(Integer.valueOf(iLIZ73), "PunishFoldVideoData");
        linkedHashMap2.put(Integer.valueOf(i73), "PunishFoldVideoData");
        int iLIZ74 = LIZ();
        int i74 = iLIZ74 + 1;
        linkedHashMap.put(C573320MTv.class, new Pair(Integer.valueOf(iLIZ74), Integer.valueOf(i74)));
        Integer numValueOf147 = Integer.valueOf(iLIZ74);
        AbstractC1704780uM5<C573350MTy> abstractC1704780uM5145 = new AbstractC1704780uM5<C573350MTy>() { // from class: X.0MfP
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(63);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C573320MTv>(itemView) { // from class: X.0MTy
                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 312));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i75, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i75, payloads);
                        SharePoiRankContent sharePoiRankContent = (SharePoiRankContent) item.LIZIZ;
                        if (sharePoiRankContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(sharePoiRankContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.P4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setText(sharePoiRankContent.getUpdateTime());
                            }
                            DmtTextView dmtTextView4 = this.Q4;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setText(R.string.__res_0x7f11465a);
                            }
                            if (sharePoiRankContent.getCover() == null) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                                c555440Ljf.LIZ.LJ = R.color.__res_0x7f060040;
                                c555440Ljf.LIZ("cause_PoiRankViewHolder");
                                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                                return;
                            }
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.M4);
                            c555440Ljf2.LIZ.setUrlModel(sharePoiRankContent.getCover());
                            c555440Ljf2.LIZ("cause_PoiRankViewHolder2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM5145.LIZJ(true);
        linkedHashMap3.put(numValueOf147, abstractC1704780uM5145);
        Integer numValueOf148 = Integer.valueOf(i74);
        AbstractC1704780uM5<C573350MTy> abstractC1704780uM5146 = new AbstractC1704780uM5<C573350MTy>() { // from class: X.0MfP
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(63);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C573320MTv>(itemView) { // from class: X.0MTy
                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 312));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i75, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i75, payloads);
                        SharePoiRankContent sharePoiRankContent = (SharePoiRankContent) item.LIZIZ;
                        if (sharePoiRankContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(sharePoiRankContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.P4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setText(sharePoiRankContent.getUpdateTime());
                            }
                            DmtTextView dmtTextView4 = this.Q4;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setText(R.string.__res_0x7f11465a);
                            }
                            if (sharePoiRankContent.getCover() == null) {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                                c555440Ljf.LIZ.LJ = R.color.__res_0x7f060040;
                                c555440Ljf.LIZ("cause_PoiRankViewHolder");
                                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                                return;
                            }
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.M4);
                            c555440Ljf2.LIZ.setUrlModel(sharePoiRankContent.getCover());
                            c555440Ljf2.LIZ("cause_PoiRankViewHolder2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM5146.LIZJ(false);
        linkedHashMap3.put(numValueOf148, abstractC1704780uM5146);
        linkedHashMap2.put(Integer.valueOf(iLIZ74), "PoiRankData");
        linkedHashMap2.put(Integer.valueOf(i74), "PoiRankData");
        int iLIZ75 = LIZ();
        int i75 = iLIZ75 + 1;
        linkedHashMap.put(C0MKH.class, new Pair(Integer.valueOf(iLIZ75), Integer.valueOf(i75)));
        Integer numValueOf149 = Integer.valueOf(iLIZ75);
        AbstractC1704780uM5<C570410MIq> abstractC1704780uM5147 = new AbstractC1704780uM5<C570410MIq>() { // from class: X.0MfQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                if (!C1731250v2m.LIZIZ(18) && !C1731250v2m.LIZIZ(23)) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570410MIq(itemView);
            }
        };
        abstractC1704780uM5147.LIZJ(true);
        linkedHashMap3.put(numValueOf149, abstractC1704780uM5147);
        Integer numValueOf150 = Integer.valueOf(i75);
        AbstractC1704780uM5<C570410MIq> abstractC1704780uM5148 = new AbstractC1704780uM5<C570410MIq>() { // from class: X.0MfQ
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                if (!C1731250v2m.LIZIZ(18) && !C1731250v2m.LIZIZ(23)) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570410MIq(itemView);
            }
        };
        abstractC1704780uM5148.LIZJ(false);
        linkedHashMap3.put(numValueOf150, abstractC1704780uM5148);
        linkedHashMap2.put(Integer.valueOf(iLIZ75), "RankListData");
        linkedHashMap2.put(Integer.valueOf(i75), "RankListData");
        int iLIZ76 = LIZ();
        int i76 = iLIZ76 + 1;
        linkedHashMap.put(C0MTT.class, new Pair(Integer.valueOf(iLIZ76), Integer.valueOf(i76)));
        Integer numValueOf151 = Integer.valueOf(iLIZ76);
        AbstractC1704780uM5<C0MUH> abstractC1704780uM5149 = new AbstractC1704780uM5<C0MUH>() { // from class: X.0Meb
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9985);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTT>(itemView) { // from class: X.0MUH
                    public AvatarImageView M4;
                    public InterceptTouchConstraintLayout N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean R2(boolean z) {
                        return z;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void B3() {
                        IMUser singleChatFromUser;
                        super.B3();
                        SessionInfo sessionInfo = this.n4;
                        String uid = null;
                        if ((sessionInfo instanceof SingleSessionInfo) && sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                            uid = singleChatFromUser.getUid();
                        }
                        HashMap map = new HashMap();
                        map.put("author_id", uid);
                        C1866710yZG.LJFF("show_chat_create_group_notice", map);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.M4 = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar);
                        this.N4 = (InterceptTouchConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uvg);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.PromptCreateFansGroupViewHolder$setOnClickListener$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, PromptCreateFansGroupViewHolder$setOnClickListener$1.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(PromptCreateFansGroupViewHolder$setOnClickListener$1 promptCreateFansGroupViewHolder$setOnClickListener$1, View view) {
                                    String secUid;
                                    String conversationId;
                                    String uid;
                                    IMUser singleChatFromUser;
                                    SingleSessionInfo singleSessionInfo;
                                    IMUser fromUser;
                                    SessionInfo sessionInfo = promptCreateFansGroupViewHolder$setOnClickListener$1.a.n4;
                                    String simpleName = null;
                                    if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
                                        secUid = fromUser.getSecUid();
                                    } else {
                                        secUid = null;
                                    }
                                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                                    SessionInfo sessionInfo2 = promptCreateFansGroupViewHolder$setOnClickListener$1.a.n4;
                                    if (sessionInfo2 != null) {
                                        conversationId = sessionInfo2.getConversationId();
                                    } else {
                                        conversationId = null;
                                    }
                                    Keva keva = c1754050vdYLJ.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("key_prompt_create_group_has_click");
                                    sb.append(conversationId);
                                    keva.storeBoolean(StringBuilderCache.release(sb), true);
                                    SessionInfo sessionInfo3 = promptCreateFansGroupViewHolder$setOnClickListener$1.a.n4;
                                    if ((sessionInfo3 instanceof SingleSessionInfo) && sessionInfo3 != null && (singleChatFromUser = sessionInfo3.getSingleChatFromUser()) != null) {
                                        uid = singleChatFromUser.getUid();
                                    } else {
                                        uid = null;
                                    }
                                    HashMap map = new HashMap();
                                    map.put("author_id", uid);
                                    C1866710yZG.LJFF("click_chat_create_group_notice", map);
                                    CommonCreatorFansGroupApi.LIZ.getClass();
                                    Single.fromObservable(CommonCreatorFansGroupApi.Companion.LIZIZ.getValue().promptCreateGroup(secUid, Integer.valueOf(PromptSource.PRIVATE_CHAT.getSource()))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(promptCreateFansGroupViewHolder$setOnClickListener$1.a, 385), 46), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(promptCreateFansGroupViewHolder$setOnClickListener$1.a, 386), 46));
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(System.currentTimeMillis());
                                            sb2.append(",2,");
                                            sb2.append(promptCreateFansGroupViewHolder$setOnClickListener$1.toString());
                                            sb2.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb2.append(simpleName);
                                            sb2.append(',');
                                            sb2.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sayhello.PromptCreateFansGroupViewHolder$setOnClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_sayhello_PromptCreateFansGroupViewHolder$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchConstraintLayout interceptTouchConstraintLayout = this.N4;
                        if (interceptTouchConstraintLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchConstraintLayout.setIntercept(z);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i77, List payloads) {
                        IMUser singleChatFromUser;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i77, payloads);
                        AvatarImageView avatarImageView = this.M4;
                        SessionInfo sessionInfo = this.n4;
                        UrlModel avatarThumb = null;
                        if ((sessionInfo instanceof SingleSessionInfo) && sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                            avatarThumb = singleChatFromUser.getAvatarThumb();
                        }
                        ImFrescoHelper.LIZ(avatarImageView, avatarThumb, "PromptCreateFansGroupViewHolder");
                        DmtTextView dmtTextView = this.P4;
                        if (dmtTextView != null) {
                            dmtTextView.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f11714e));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f11714c));
                        }
                    }
                };
            }
        };
        abstractC1704780uM5149.LIZJ(true);
        linkedHashMap3.put(numValueOf151, abstractC1704780uM5149);
        Integer numValueOf152 = Integer.valueOf(i76);
        AbstractC1704780uM5<C0MUH> abstractC1704780uM5150 = new AbstractC1704780uM5<C0MUH>() { // from class: X.0Meb
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199c;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9985);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MTT>(itemView) { // from class: X.0MUH
                    public AvatarImageView M4;
                    public InterceptTouchConstraintLayout N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean K2() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean R2(boolean z) {
                        return z;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void B3() {
                        IMUser singleChatFromUser;
                        super.B3();
                        SessionInfo sessionInfo = this.n4;
                        String uid = null;
                        if ((sessionInfo instanceof SingleSessionInfo) && sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                            uid = singleChatFromUser.getUid();
                        }
                        HashMap map = new HashMap();
                        map.put("author_id", uid);
                        C1866710yZG.LJFF("show_chat_create_group_notice", map);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.M4 = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar);
                        this.N4 = (InterceptTouchConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uvg);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.PromptCreateFansGroupViewHolder$setOnClickListener$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, PromptCreateFansGroupViewHolder$setOnClickListener$1.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(PromptCreateFansGroupViewHolder$setOnClickListener$1 promptCreateFansGroupViewHolder$setOnClickListener$1, View view) {
                                    String secUid;
                                    String conversationId;
                                    String uid;
                                    IMUser singleChatFromUser;
                                    SingleSessionInfo singleSessionInfo;
                                    IMUser fromUser;
                                    SessionInfo sessionInfo = promptCreateFansGroupViewHolder$setOnClickListener$1.a.n4;
                                    String simpleName = null;
                                    if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
                                        secUid = fromUser.getSecUid();
                                    } else {
                                        secUid = null;
                                    }
                                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                                    SessionInfo sessionInfo2 = promptCreateFansGroupViewHolder$setOnClickListener$1.a.n4;
                                    if (sessionInfo2 != null) {
                                        conversationId = sessionInfo2.getConversationId();
                                    } else {
                                        conversationId = null;
                                    }
                                    Keva keva = c1754050vdYLJ.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("key_prompt_create_group_has_click");
                                    sb.append(conversationId);
                                    keva.storeBoolean(StringBuilderCache.release(sb), true);
                                    SessionInfo sessionInfo3 = promptCreateFansGroupViewHolder$setOnClickListener$1.a.n4;
                                    if ((sessionInfo3 instanceof SingleSessionInfo) && sessionInfo3 != null && (singleChatFromUser = sessionInfo3.getSingleChatFromUser()) != null) {
                                        uid = singleChatFromUser.getUid();
                                    } else {
                                        uid = null;
                                    }
                                    HashMap map = new HashMap();
                                    map.put("author_id", uid);
                                    C1866710yZG.LJFF("click_chat_create_group_notice", map);
                                    CommonCreatorFansGroupApi.LIZ.getClass();
                                    Single.fromObservable(CommonCreatorFansGroupApi.Companion.LIZIZ.getValue().promptCreateGroup(secUid, Integer.valueOf(PromptSource.PRIVATE_CHAT.getSource()))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(promptCreateFansGroupViewHolder$setOnClickListener$1.a, 385), 46), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(promptCreateFansGroupViewHolder$setOnClickListener$1.a, 386), 46));
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(System.currentTimeMillis());
                                            sb2.append(",2,");
                                            sb2.append(promptCreateFansGroupViewHolder$setOnClickListener$1.toString());
                                            sb2.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb2.append(simpleName);
                                            sb2.append(',');
                                            sb2.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb2.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sayhello.PromptCreateFansGroupViewHolder$setOnClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_sayhello_PromptCreateFansGroupViewHolder$setOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchConstraintLayout interceptTouchConstraintLayout = this.N4;
                        if (interceptTouchConstraintLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchConstraintLayout.setIntercept(z);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i77, List payloads) {
                        IMUser singleChatFromUser;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i77, payloads);
                        AvatarImageView avatarImageView = this.M4;
                        SessionInfo sessionInfo = this.n4;
                        UrlModel avatarThumb = null;
                        if ((sessionInfo instanceof SingleSessionInfo) && sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
                            avatarThumb = singleChatFromUser.getAvatarThumb();
                        }
                        ImFrescoHelper.LIZ(avatarImageView, avatarThumb, "PromptCreateFansGroupViewHolder");
                        DmtTextView dmtTextView = this.P4;
                        if (dmtTextView != null) {
                            dmtTextView.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f11714e));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f11714c));
                        }
                    }
                };
            }
        };
        abstractC1704780uM5150.LIZJ(false);
        linkedHashMap3.put(numValueOf152, abstractC1704780uM5150);
        linkedHashMap2.put(Integer.valueOf(iLIZ76), "PromptCreateFansGroupData");
        linkedHashMap2.put(Integer.valueOf(i76), "PromptCreateFansGroupData");
        int iLIZ77 = LIZ();
        int i77 = iLIZ77 + 1;
        linkedHashMap.put(C0MP3.class, new Pair(Integer.valueOf(iLIZ77), Integer.valueOf(i77)));
        Integer numValueOf153 = Integer.valueOf(iLIZ77);
        AbstractC1704780uM5<C575760MbL> abstractC1704780uM5151 = new AbstractC1704780uM5<C575760MbL>() { // from class: X.0Mec
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a8;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(15);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C575760MbL(itemView);
            }
        };
        abstractC1704780uM5151.LIZJ(true);
        linkedHashMap3.put(numValueOf153, abstractC1704780uM5151);
        Integer numValueOf154 = Integer.valueOf(i77);
        AbstractC1704780uM5<C575760MbL> abstractC1704780uM5152 = new AbstractC1704780uM5<C575760MbL>() { // from class: X.0Mec
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a8;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(15);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C575760MbL(itemView);
            }
        };
        abstractC1704780uM5152.LIZJ(false);
        linkedHashMap3.put(numValueOf154, abstractC1704780uM5152);
        linkedHashMap2.put(Integer.valueOf(iLIZ77), "SayHelloData");
        linkedHashMap2.put(Integer.valueOf(i77), "SayHelloData");
        int iLIZ78 = LIZ();
        int i78 = iLIZ78 + 1;
        linkedHashMap.put(C570910MKo.class, new Pair(Integer.valueOf(iLIZ78), Integer.valueOf(i78)));
        Integer numValueOf155 = Integer.valueOf(iLIZ78);
        AbstractC1704780uM5<C0MFD> abstractC1704780uM5153 = new AbstractC1704780uM5<C0MFD>() { // from class: X.0MeB
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ab;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(BuildConfig.VERSION_CODE);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C570910MKo>(itemView) { // from class: X.0MFD
                    public ImageView M4;
                    public SmartAvatarBorderView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        this.M4 = (ImageView) H2(R.id.iv_close);
                        this.O4 = (DmtTextView) H2(R.id.tv_title);
                        H2(R.id._2dq_res_0x7f0ab89f);
                        this.P4 = (DmtTextView) H2(R.id.tv_hint);
                        SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) H2(R.id.kda);
                        this.N4 = smartAvatarBorderView;
                        if (smartAvatarBorderView != null) {
                            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060ee1);
                        }
                        SmartAvatarBorderView smartAvatarBorderView2 = this.N4;
                        if (smartAvatarBorderView2 != null) {
                            smartAvatarBorderView2.setBorderWidth(5);
                        }
                        SmartAvatarBorderView smartAvatarBorderView3 = this.N4;
                        if (smartAvatarBorderView3 != null && (hierarchy = smartAvatarBorderView3.getHierarchy()) != null) {
                            hierarchy.setOverlayImage(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_bg_msg_exp1_card_fans_group_invite_paw_circle));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i79, List payloads) {
                        C570910MKo item = (C570910MKo) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i79, payloads);
                        ImFrescoHelper.LIZ(this.N4, C0FQE.LIZIZ().getAvatarThumb(), "SetManagerViewHolder");
                        ImageView imageView = this.M4;
                        if (imageView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS26S0200000_13(this, item, 1));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: X.04oa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1253304oa.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1253304oa viewOnClickListenerC1253304oa, View view) {
                                String simpleName;
                                viewOnClickListenerC1253304oa.getClass();
                                C1726060uuP.LIZIZ("aweme://lynxview/?channel=im_commerce_reactlynx&bundle=react_page_fans_manage/template.js&dynamic=1&hide_nav_bar=1&should_full_screen=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_reactlynx%2Freact_page_fans_manage%2Ftemplate.js", "jump_open_live_page_empty");
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1253304oa.toString());
                                        sb.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.setmanager.SetManagerViewHolder$bindCommon$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_setmanager_SetManagerViewHolder$bindCommon$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                        DmtTextView dmtTextView = this.O4;
                        if (dmtTextView != null) {
                            dmtTextView.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f1149b0));
                        }
                        DmtTextView dmtTextView2 = this.P4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f1149af));
                        }
                    }
                };
            }
        };
        abstractC1704780uM5153.LIZJ(true);
        linkedHashMap3.put(numValueOf155, abstractC1704780uM5153);
        Integer numValueOf156 = Integer.valueOf(i78);
        AbstractC1704780uM5<C0MFD> abstractC1704780uM5154 = new AbstractC1704780uM5<C0MFD>() { // from class: X.0MeB
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ab;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(BuildConfig.VERSION_CODE);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C570910MKo>(itemView) { // from class: X.0MFD
                    public ImageView M4;
                    public SmartAvatarBorderView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        this.M4 = (ImageView) H2(R.id.iv_close);
                        this.O4 = (DmtTextView) H2(R.id.tv_title);
                        H2(R.id._2dq_res_0x7f0ab89f);
                        this.P4 = (DmtTextView) H2(R.id.tv_hint);
                        SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) H2(R.id.kda);
                        this.N4 = smartAvatarBorderView;
                        if (smartAvatarBorderView != null) {
                            smartAvatarBorderView.setBorderColor(R.color.__res_0x7f060ee1);
                        }
                        SmartAvatarBorderView smartAvatarBorderView2 = this.N4;
                        if (smartAvatarBorderView2 != null) {
                            smartAvatarBorderView2.setBorderWidth(5);
                        }
                        SmartAvatarBorderView smartAvatarBorderView3 = this.N4;
                        if (smartAvatarBorderView3 != null && (hierarchy = smartAvatarBorderView3.getHierarchy()) != null) {
                            hierarchy.setOverlayImage(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_bg_msg_exp1_card_fans_group_invite_paw_circle));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i79, List payloads) {
                        C570910MKo item = (C570910MKo) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i79, payloads);
                        ImFrescoHelper.LIZ(this.N4, C0FQE.LIZIZ().getAvatarThumb(), "SetManagerViewHolder");
                        ImageView imageView = this.M4;
                        if (imageView != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS26S0200000_13(this, item, 1));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: X.04oa
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC1253304oa.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC1253304oa viewOnClickListenerC1253304oa, View view) {
                                String simpleName;
                                viewOnClickListenerC1253304oa.getClass();
                                C1726060uuP.LIZIZ("aweme://lynxview/?channel=im_commerce_reactlynx&bundle=react_page_fans_manage/template.js&dynamic=1&hide_nav_bar=1&should_full_screen=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Ffe%2Fdouyin%2Fim%2Fim_commerce_reactlynx%2Freact_page_fans_manage%2Ftemplate.js", "jump_open_live_page_empty");
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC1253304oa.toString());
                                        sb.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.setmanager.SetManagerViewHolder$bindCommon$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_setmanager_SetManagerViewHolder$bindCommon$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                        DmtTextView dmtTextView = this.O4;
                        if (dmtTextView != null) {
                            dmtTextView.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f1149b0));
                        }
                        DmtTextView dmtTextView2 = this.P4;
                        if (dmtTextView2 != null) {
                            dmtTextView2.setText(this.itemView.getContext().getResources().getString(R.string.__res_0x7f1149af));
                        }
                    }
                };
            }
        };
        abstractC1704780uM5154.LIZJ(false);
        linkedHashMap3.put(numValueOf156, abstractC1704780uM5154);
        linkedHashMap2.put(Integer.valueOf(iLIZ78), "SetManagerData");
        linkedHashMap2.put(Integer.valueOf(i78), "SetManagerData");
        int iLIZ79 = LIZ();
        int i79 = iLIZ79 + 1;
        linkedHashMap.put(C0MKD.class, new Pair(Integer.valueOf(iLIZ79), Integer.valueOf(i79)));
        Integer numValueOf157 = Integer.valueOf(iLIZ79);
        AbstractC1704780uM5<C0MFW> abstractC1704780uM5155 = new AbstractC1704780uM5<C0MFW>() { // from class: X.0Med
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1993;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(2);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MFW(itemView);
            }
        };
        abstractC1704780uM5155.LIZJ(true);
        linkedHashMap3.put(numValueOf157, abstractC1704780uM5155);
        Integer numValueOf158 = Integer.valueOf(i79);
        AbstractC1704780uM5<C0MFW> abstractC1704780uM5156 = new AbstractC1704780uM5<C0MFW>() { // from class: X.0Med
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1993;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(2);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MFW(itemView);
            }
        };
        abstractC1704780uM5156.LIZJ(false);
        linkedHashMap3.put(numValueOf158, abstractC1704780uM5156);
        linkedHashMap2.put(Integer.valueOf(iLIZ79), "OnlyPictureData");
        linkedHashMap2.put(Integer.valueOf(i79), "OnlyPictureData");
        int iLIZ80 = LIZ();
        int i80 = iLIZ80 + 1;
        linkedHashMap.put(C0MYF.class, new Pair(Integer.valueOf(iLIZ80), Integer.valueOf(i80)));
        Integer numValueOf159 = Integer.valueOf(iLIZ80);
        AbstractC1704780uM5<C1732540v4r> abstractC1704780uM5157 = new AbstractC1704780uM5<C1732540v4r>() { // from class: X.0v51
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ce;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Context context = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1732660v53 c1732660v53 = new C1732660v53(context);
                c1732660v53.LIZ.setAutoPlay(false);
                return new C1732540v4r(itemView, c1732660v53.LIZ);
            }
        };
        abstractC1704780uM5157.LIZJ(true);
        linkedHashMap3.put(numValueOf159, abstractC1704780uM5157);
        Integer numValueOf160 = Integer.valueOf(i80);
        AbstractC1704780uM5<C1732540v4r> abstractC1704780uM5158 = new AbstractC1704780uM5<C1732540v4r>() { // from class: X.0v51
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ce;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Context context = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1732660v53 c1732660v53 = new C1732660v53(context);
                c1732660v53.LIZ.setAutoPlay(false);
                return new C1732540v4r(itemView, c1732660v53.LIZ);
            }
        };
        abstractC1704780uM5158.LIZJ(false);
        linkedHashMap3.put(numValueOf160, abstractC1704780uM5158);
        linkedHashMap2.put(Integer.valueOf(iLIZ80), "ShareAwemeData");
        linkedHashMap2.put(Integer.valueOf(i80), "ShareAwemeData");
        int iLIZ81 = LIZ();
        int i81 = iLIZ81 + 1;
        linkedHashMap.put(C573260MTp.class, new Pair(Integer.valueOf(iLIZ81), Integer.valueOf(i81)));
        Integer numValueOf161 = Integer.valueOf(iLIZ81);
        AbstractC1704780uM5<C573290MTs> abstractC1704780uM5159 = new AbstractC1704780uM5<C573290MTs>() { // from class: X.0Meh
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(112);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C573260MTp>(itemView) { // from class: X.0MTs
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i82, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i82, payloads);
                        ShareEmojiResourceContent shareEmojiResourceContent = (ShareEmojiResourceContent) item.LIZIZ;
                        if (shareEmojiResourceContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareEmojiResourceContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.P4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setText(shareEmojiResourceContent.getDesc());
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                            c555440Ljf.LIZ.LIZLLL = shareEmojiResourceContent.getCoverUrl();
                            c555440Ljf.LIZ("cause_ShareEmojiResourceViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZLLL(new ACListenerS26S0200000_13(this, shareEmojiResourceContent, 41));
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM5159.LIZJ(true);
        linkedHashMap3.put(numValueOf161, abstractC1704780uM5159);
        Integer numValueOf162 = Integer.valueOf(i81);
        AbstractC1704780uM5<C573290MTs> abstractC1704780uM5160 = new AbstractC1704780uM5<C573290MTs>() { // from class: X.0Meh
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(112);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C573260MTp>(itemView) { // from class: X.0MTs
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i82, List payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i82, payloads);
                        ShareEmojiResourceContent shareEmojiResourceContent = (ShareEmojiResourceContent) item.LIZIZ;
                        if (shareEmojiResourceContent != null) {
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareEmojiResourceContent.getTitle());
                            }
                            DmtTextView dmtTextView2 = this.P4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setVisibility(0);
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setText(shareEmojiResourceContent.getDesc());
                            }
                            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                            c555440Ljf.LIZ.LIZLLL = shareEmojiResourceContent.getCoverUrl();
                            c555440Ljf.LIZ("cause_ShareEmojiResourceViewHolder");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZLLL(new ACListenerS26S0200000_13(this, shareEmojiResourceContent, 41));
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM5160.LIZJ(false);
        linkedHashMap3.put(numValueOf162, abstractC1704780uM5160);
        linkedHashMap2.put(Integer.valueOf(iLIZ81), "ShareEmojiResourceData");
        linkedHashMap2.put(Integer.valueOf(i81), "ShareEmojiResourceData");
        int iLIZ82 = LIZ();
        int i82 = iLIZ82 + 1;
        linkedHashMap.put(C0MU7.class, new Pair(Integer.valueOf(iLIZ82), Integer.valueOf(i82)));
        Integer numValueOf163 = Integer.valueOf(iLIZ82);
        AbstractC1704780uM5<C580140MiP> abstractC1704780uM5161 = new AbstractC1704780uM5<C580140MiP>() { // from class: X.0Mfu
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19bb;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(117);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MU7>(itemView) { // from class: X.0MiP
                    public final RemoteImageView M4;
                    public final DuxTextView N4;
                    public final DuxTextView O4;
                    public final DuxTextView P4;
                    public final DuxTextView Q4;
                    public final DuxTextView R4;
                    public C1732510v4o S4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                        C1732510v4o c1732510v4o = new C1732510v4o();
                        this.S4 = c1732510v4o;
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            View itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                            C1732510v4o.LJ(c1732510v4o, itemView2, contentViewContainer);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareLongVideoContent shareLongVideoContent;
                        String logPb;
                        String awemeId;
                        String groupSource;
                        String string;
                        String albumId;
                        String episodeId;
                        Integer payType;
                        super.onAttachedToWindow();
                        BaseContent baseContent = this.C1;
                        String string2 = null;
                        if (baseContent instanceof ShareLongVideoContent) {
                            shareLongVideoContent = (ShareLongVideoContent) baseContent;
                        } else {
                            shareLongVideoContent = null;
                        }
                        Pair[] pairArr = new Pair[10];
                        pairArr[0] = TuplesKt.to("enter_from", "chat");
                        pairArr[1] = TuplesKt.to("previous_page", "chat");
                        pairArr[2] = TuplesKt.to("show_type", "base");
                        if (shareLongVideoContent != null) {
                            logPb = shareLongVideoContent.getLogPb();
                        } else {
                            logPb = null;
                        }
                        pairArr[3] = TuplesKt.to("log_pb", logPb);
                        if (shareLongVideoContent != null) {
                            awemeId = shareLongVideoContent.getAwemeId();
                        } else {
                            awemeId = null;
                        }
                        pairArr[4] = TuplesKt.to("group_id", awemeId);
                        if (shareLongVideoContent != null) {
                            groupSource = shareLongVideoContent.getGroupSource();
                        } else {
                            groupSource = null;
                        }
                        pairArr[5] = TuplesKt.to("group_source", groupSource);
                        if (shareLongVideoContent != null) {
                            string = Long.valueOf(shareLongVideoContent.getEpisodeType()).toString();
                        } else {
                            string = null;
                        }
                        pairArr[6] = TuplesKt.to("episode_type", string);
                        if (shareLongVideoContent != null) {
                            albumId = shareLongVideoContent.getAlbumId();
                        } else {
                            albumId = null;
                        }
                        pairArr[7] = TuplesKt.to("album_id", albumId);
                        if (shareLongVideoContent != null) {
                            episodeId = shareLongVideoContent.getEpisodeId();
                        } else {
                            episodeId = null;
                        }
                        pairArr[8] = TuplesKt.to("episode_id", episodeId);
                        if (shareLongVideoContent != null && (payType = shareLongVideoContent.getPayType()) != null) {
                            string2 = payType.toString();
                        }
                        pairArr[9] = TuplesKt.to("payment_type", string2);
                        C1866710yZG.LJFF("video_lv_show", MapsKt__MapsKt.mapOf(pairArr));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._19s_res_0x7f0ab75f);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3fo_res_0x7f0abf3c);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.P4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_score);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.Q4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._14u_res_0x7f0ab699);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                        this.R4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(message, baseContent, C1732790v5G.LJIIIIZZ(message), this.itemView.getContext(), this.u2) { // from class: X.0Mi3
                            public final /* synthetic */ boolean LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return this.LJIIIZ;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return this.LJIIIZ;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                if (this.LJIIIZ && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                if (this.LJIIIZ && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            {
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:101:0x01fd  */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff  */
                    /* JADX WARN: Removed duplicated region for block: B:92:0x01d9  */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x01e3  */
                    /* JADX WARN: Removed duplicated region for block: B:98:0x01f3  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r13, int r14, java.util.List r15) throws android.content.res.Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 612
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C580140MiP.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5161.LIZJ(true);
        linkedHashMap3.put(numValueOf163, abstractC1704780uM5161);
        Integer numValueOf164 = Integer.valueOf(i82);
        AbstractC1704780uM5<C580140MiP> abstractC1704780uM5162 = new AbstractC1704780uM5<C580140MiP>() { // from class: X.0Mfu
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19bb;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(117);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MU7>(itemView) { // from class: X.0MiP
                    public final RemoteImageView M4;
                    public final DuxTextView N4;
                    public final DuxTextView O4;
                    public final DuxTextView P4;
                    public final DuxTextView Q4;
                    public final DuxTextView R4;
                    public C1732510v4o S4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.V1.LJIIL(this.x);
                        C1732510v4o c1732510v4o = new C1732510v4o();
                        this.S4 = c1732510v4o;
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            View itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                            C1732510v4o.LJ(c1732510v4o, itemView2, contentViewContainer);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareLongVideoContent shareLongVideoContent;
                        String logPb;
                        String awemeId;
                        String groupSource;
                        String string;
                        String albumId;
                        String episodeId;
                        Integer payType;
                        super.onAttachedToWindow();
                        BaseContent baseContent = this.C1;
                        String string2 = null;
                        if (baseContent instanceof ShareLongVideoContent) {
                            shareLongVideoContent = (ShareLongVideoContent) baseContent;
                        } else {
                            shareLongVideoContent = null;
                        }
                        Pair[] pairArr = new Pair[10];
                        pairArr[0] = TuplesKt.to("enter_from", "chat");
                        pairArr[1] = TuplesKt.to("previous_page", "chat");
                        pairArr[2] = TuplesKt.to("show_type", "base");
                        if (shareLongVideoContent != null) {
                            logPb = shareLongVideoContent.getLogPb();
                        } else {
                            logPb = null;
                        }
                        pairArr[3] = TuplesKt.to("log_pb", logPb);
                        if (shareLongVideoContent != null) {
                            awemeId = shareLongVideoContent.getAwemeId();
                        } else {
                            awemeId = null;
                        }
                        pairArr[4] = TuplesKt.to("group_id", awemeId);
                        if (shareLongVideoContent != null) {
                            groupSource = shareLongVideoContent.getGroupSource();
                        } else {
                            groupSource = null;
                        }
                        pairArr[5] = TuplesKt.to("group_source", groupSource);
                        if (shareLongVideoContent != null) {
                            string = Long.valueOf(shareLongVideoContent.getEpisodeType()).toString();
                        } else {
                            string = null;
                        }
                        pairArr[6] = TuplesKt.to("episode_type", string);
                        if (shareLongVideoContent != null) {
                            albumId = shareLongVideoContent.getAlbumId();
                        } else {
                            albumId = null;
                        }
                        pairArr[7] = TuplesKt.to("album_id", albumId);
                        if (shareLongVideoContent != null) {
                            episodeId = shareLongVideoContent.getEpisodeId();
                        } else {
                            episodeId = null;
                        }
                        pairArr[8] = TuplesKt.to("episode_id", episodeId);
                        if (shareLongVideoContent != null && (payType = shareLongVideoContent.getPayType()) != null) {
                            string2 = payType.toString();
                        }
                        pairArr[9] = TuplesKt.to("payment_type", string2);
                        C1866710yZG.LJFF("video_lv_show", MapsKt__MapsKt.mapOf(pairArr));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.M4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._19s_res_0x7f0ab75f);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.N4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.O4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3fo_res_0x7f0abf3c);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.P4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_score);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.Q4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._14u_res_0x7f0ab699);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                        this.R4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(message, baseContent, C1732790v5G.LJIIIIZZ(message), this.itemView.getContext(), this.u2) { // from class: X.0Mi3
                            public final /* synthetic */ boolean LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return this.LJIIIZ;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return this.LJIIIZ;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                if (this.LJIIIZ && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                if (this.LJIIIZ && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            {
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) throws Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 612
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C580140MiP.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5162.LIZJ(false);
        linkedHashMap3.put(numValueOf164, abstractC1704780uM5162);
        linkedHashMap2.put(Integer.valueOf(iLIZ82), "ShareLongVideoData");
        linkedHashMap2.put(Integer.valueOf(i82), "ShareLongVideoData");
        int iLIZ83 = LIZ();
        int i83 = iLIZ83 + 1;
        linkedHashMap.put(C573610MUy.class, new Pair(Integer.valueOf(iLIZ83), Integer.valueOf(i83)));
        Integer numValueOf165 = Integer.valueOf(iLIZ83);
        AbstractC1704780uM5<ShareMergeViewHolder> abstractC1704780uM5163 = new AbstractC1704780uM5<ShareMergeViewHolder>() { // from class: X.0Mee
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19bd;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(136);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareMergeViewHolder(itemView);
            }
        };
        abstractC1704780uM5163.LIZJ(true);
        linkedHashMap3.put(numValueOf165, abstractC1704780uM5163);
        Integer numValueOf166 = Integer.valueOf(i83);
        AbstractC1704780uM5<ShareMergeViewHolder> abstractC1704780uM5164 = new AbstractC1704780uM5<ShareMergeViewHolder>() { // from class: X.0Mee
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19bd;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(136);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareMergeViewHolder(itemView);
            }
        };
        abstractC1704780uM5164.LIZJ(false);
        linkedHashMap3.put(numValueOf166, abstractC1704780uM5164);
        linkedHashMap2.put(Integer.valueOf(iLIZ83), "ShareMergeData");
        linkedHashMap2.put(Integer.valueOf(i83), "ShareMergeData");
        int iLIZ84 = LIZ();
        int i84 = iLIZ84 + 1;
        linkedHashMap.put(C0MYG.class, new Pair(Integer.valueOf(iLIZ84), Integer.valueOf(i84)));
        Integer numValueOf167 = Integer.valueOf(iLIZ84);
        AbstractC1704780uM5<SharePhotoViewHolder> abstractC1704780uM5165 = new AbstractC1704780uM5<SharePhotoViewHolder>() { // from class: X.0Mfv
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new SharePhotoViewHolder(itemView, new ALambdaS865S0100000_34(itemView, 537));
            }
        };
        abstractC1704780uM5165.LIZJ(true);
        linkedHashMap3.put(numValueOf167, abstractC1704780uM5165);
        Integer numValueOf168 = Integer.valueOf(i84);
        AbstractC1704780uM5<SharePhotoViewHolder> abstractC1704780uM5166 = new AbstractC1704780uM5<SharePhotoViewHolder>() { // from class: X.0Mfv
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new SharePhotoViewHolder(itemView, new ALambdaS865S0100000_34(itemView, 537));
            }
        };
        abstractC1704780uM5166.LIZJ(false);
        linkedHashMap3.put(numValueOf168, abstractC1704780uM5166);
        linkedHashMap2.put(Integer.valueOf(iLIZ84), "SharePhotoData");
        linkedHashMap2.put(Integer.valueOf(i84), "SharePhotoData");
        int iLIZ85 = LIZ();
        int i85 = iLIZ85 + 1;
        linkedHashMap.put(C0MKE.class, new Pair(Integer.valueOf(iLIZ85), Integer.valueOf(i85)));
        Integer numValueOf169 = Integer.valueOf(iLIZ85);
        AbstractC1704780uM5<C0MFU> abstractC1704780uM5167 = new AbstractC1704780uM5<C0MFU>() { // from class: X.0Mef
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19cc;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(12);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MFU(itemView);
            }
        };
        abstractC1704780uM5167.LIZJ(true);
        linkedHashMap3.put(numValueOf169, abstractC1704780uM5167);
        Integer numValueOf170 = Integer.valueOf(i85);
        AbstractC1704780uM5<C0MFU> abstractC1704780uM5168 = new AbstractC1704780uM5<C0MFU>() { // from class: X.0Mef
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19cc;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(12);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MFU(itemView);
            }
        };
        abstractC1704780uM5168.LIZJ(false);
        linkedHashMap3.put(numValueOf170, abstractC1704780uM5168);
        linkedHashMap2.put(Integer.valueOf(iLIZ85), "SharePictureData");
        linkedHashMap2.put(Integer.valueOf(i85), "SharePictureData");
        int iLIZ86 = LIZ();
        int i86 = iLIZ86 + 1;
        linkedHashMap.put(C571350MMg.class, new Pair(Integer.valueOf(iLIZ86), Integer.valueOf(i86)));
        Integer numValueOf171 = Integer.valueOf(iLIZ86);
        AbstractC1704780uM5<C0MMW> abstractC1704780uM5169 = new AbstractC1704780uM5<C0MMW>() { // from class: X.0Mfw
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MMW(itemView);
            }
        };
        abstractC1704780uM5169.LIZJ(true);
        linkedHashMap3.put(numValueOf171, abstractC1704780uM5169);
        Integer numValueOf172 = Integer.valueOf(i86);
        AbstractC1704780uM5<C0MMW> abstractC1704780uM5170 = new AbstractC1704780uM5<C0MMW>() { // from class: X.0Mfw
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MMW(itemView);
            }
        };
        abstractC1704780uM5170.LIZJ(false);
        linkedHashMap3.put(numValueOf172, abstractC1704780uM5170);
        linkedHashMap2.put(Integer.valueOf(iLIZ86), "SimpleUserData");
        linkedHashMap2.put(Integer.valueOf(i86), "SimpleUserData");
        int iLIZ87 = LIZ();
        int i87 = iLIZ87 + 1;
        linkedHashMap.put(C571340MMf.class, new Pair(Integer.valueOf(iLIZ87), Integer.valueOf(i87)));
        Integer numValueOf173 = Integer.valueOf(iLIZ87);
        AbstractC1704780uM5<C571300MMb> abstractC1704780uM5171 = new AbstractC1704780uM5<C571300MMb>() { // from class: X.0Meg
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19bf;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(25);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571300MMb(itemView);
            }
        };
        abstractC1704780uM5171.LIZJ(true);
        linkedHashMap3.put(numValueOf173, abstractC1704780uM5171);
        Integer numValueOf174 = Integer.valueOf(i87);
        AbstractC1704780uM5<C571300MMb> abstractC1704780uM5172 = new AbstractC1704780uM5<C571300MMb>() { // from class: X.0Meg
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19bf;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(25);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571300MMb(itemView);
            }
        };
        abstractC1704780uM5172.LIZJ(false);
        linkedHashMap3.put(numValueOf174, abstractC1704780uM5172);
        linkedHashMap2.put(Integer.valueOf(iLIZ87), "UserData");
        linkedHashMap2.put(Integer.valueOf(i87), "UserData");
        int iLIZ88 = LIZ();
        int i88 = iLIZ88 + 1;
        linkedHashMap.put(C574340MXt.class, new Pair(Integer.valueOf(iLIZ88), Integer.valueOf(i88)));
        Integer numValueOf175 = Integer.valueOf(iLIZ88);
        AbstractC1704780uM5<C574380MXx> abstractC1704780uM5173 = new AbstractC1704780uM5<C574380MXx>() { // from class: X.0Meu
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(72);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574380MXx(itemView);
            }
        };
        abstractC1704780uM5173.LIZJ(true);
        linkedHashMap3.put(numValueOf175, abstractC1704780uM5173);
        Integer numValueOf176 = Integer.valueOf(i88);
        AbstractC1704780uM5<C574380MXx> abstractC1704780uM5174 = new AbstractC1704780uM5<C574380MXx>() { // from class: X.0Meu
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(72);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574380MXx(itemView);
            }
        };
        abstractC1704780uM5174.LIZJ(false);
        linkedHashMap3.put(numValueOf176, abstractC1704780uM5174);
        linkedHashMap2.put(Integer.valueOf(iLIZ88), "SimpleStickerData");
        linkedHashMap2.put(Integer.valueOf(i88), "SimpleStickerData");
        int iLIZ89 = LIZ();
        int i89 = iLIZ89 + 1;
        linkedHashMap.put(C574330MXs.class, new Pair(Integer.valueOf(iLIZ89), Integer.valueOf(i89)));
        Integer numValueOf177 = Integer.valueOf(iLIZ89);
        AbstractC1704780uM5<C574290MXo> abstractC1704780uM5175 = new AbstractC1704780uM5<C574290MXo>() { // from class: X.0Mev
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(72);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574290MXo(itemView);
            }
        };
        abstractC1704780uM5175.LIZJ(true);
        linkedHashMap3.put(numValueOf177, abstractC1704780uM5175);
        Integer numValueOf178 = Integer.valueOf(i89);
        AbstractC1704780uM5<C574290MXo> abstractC1704780uM5176 = new AbstractC1704780uM5<C574290MXo>() { // from class: X.0Mev
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(72);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574290MXo(itemView);
            }
        };
        abstractC1704780uM5176.LIZJ(false);
        linkedHashMap3.put(numValueOf178, abstractC1704780uM5176);
        linkedHashMap2.put(Integer.valueOf(iLIZ89), "StickerData");
        linkedHashMap2.put(Integer.valueOf(i89), "StickerData");
        int iLIZ90 = LIZ();
        int i90 = iLIZ90 + 1;
        linkedHashMap.put(C0MKM.class, new Pair(Integer.valueOf(iLIZ90), Integer.valueOf(i90)));
        Integer numValueOf179 = Integer.valueOf(iLIZ90);
        AbstractC1704780uM5<C575300Mab> abstractC1704780uM5177 = new AbstractC1704780uM5<C575300Mab>() { // from class: X.0Mfx
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1994;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C575300Mab(itemView);
            }
        };
        abstractC1704780uM5177.LIZJ(true);
        linkedHashMap3.put(numValueOf179, abstractC1704780uM5177);
        Integer numValueOf180 = Integer.valueOf(i90);
        AbstractC1704780uM5<C575300Mab> abstractC1704780uM5178 = new AbstractC1704780uM5<C575300Mab>() { // from class: X.0Mfx
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1994;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C575300Mab(itemView);
            }
        };
        abstractC1704780uM5178.LIZJ(false);
        linkedHashMap3.put(numValueOf180, abstractC1704780uM5178);
        linkedHashMap2.put(Integer.valueOf(iLIZ90), "StoryPictureData");
        linkedHashMap2.put(Integer.valueOf(i90), "StoryPictureData");
        int iLIZ91 = LIZ();
        int i91 = iLIZ91 + 1;
        linkedHashMap.put(C574650MYy.class, new Pair(Integer.valueOf(iLIZ91), Integer.valueOf(i91)));
        Integer numValueOf181 = Integer.valueOf(iLIZ91);
        AbstractC1704780uM5<StoryVideoViewHolder> abstractC1704780uM5179 = new AbstractC1704780uM5<StoryVideoViewHolder>() { // from class: X.0Mfy
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19dc;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StoryVideoViewHolder(itemView);
            }
        };
        abstractC1704780uM5179.LIZJ(true);
        linkedHashMap3.put(numValueOf181, abstractC1704780uM5179);
        Integer numValueOf182 = Integer.valueOf(i91);
        AbstractC1704780uM5<StoryVideoViewHolder> abstractC1704780uM5180 = new AbstractC1704780uM5<StoryVideoViewHolder>() { // from class: X.0Mfy
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19dc;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StoryVideoViewHolder(itemView);
            }
        };
        abstractC1704780uM5180.LIZJ(false);
        linkedHashMap3.put(numValueOf182, abstractC1704780uM5180);
        linkedHashMap2.put(Integer.valueOf(iLIZ91), "StoryVideoData");
        linkedHashMap2.put(Integer.valueOf(i91), "StoryVideoData");
        int iLIZ92 = LIZ();
        int i92 = iLIZ92 + 1;
        linkedHashMap.put(C0MS4.class, new Pair(Integer.valueOf(iLIZ92), Integer.valueOf(i92)));
        Integer numValueOf183 = Integer.valueOf(iLIZ92);
        AbstractC1704780uM5<C0MSX> abstractC1704780uM5181 = new AbstractC1704780uM5<C0MSX>() { // from class: X.0Mei
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1944;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(111);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MSX(itemView);
            }
        };
        abstractC1704780uM5181.LIZJ(true);
        linkedHashMap3.put(numValueOf183, abstractC1704780uM5181);
        Integer numValueOf184 = Integer.valueOf(i92);
        AbstractC1704780uM5<C0MSX> abstractC1704780uM5182 = new AbstractC1704780uM5<C0MSX>() { // from class: X.0Mei
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1944;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(111);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MSX(itemView);
            }
        };
        abstractC1704780uM5182.LIZJ(false);
        linkedHashMap3.put(numValueOf184, abstractC1704780uM5182);
        linkedHashMap2.put(Integer.valueOf(iLIZ92), "StoryChangePictureData");
        linkedHashMap2.put(Integer.valueOf(i92), "StoryChangePictureData");
        int iLIZ93 = LIZ();
        int i93 = iLIZ93 + 1;
        linkedHashMap.put(C0MS5.class, new Pair(Integer.valueOf(iLIZ93), Integer.valueOf(i93)));
        Integer numValueOf185 = Integer.valueOf(iLIZ93);
        AbstractC1704780uM5<StoryGroupPFPViewHolder> abstractC1704780uM5183 = new AbstractC1704780uM5<StoryGroupPFPViewHolder>() { // from class: X.0Mej
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(111);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StoryGroupPFPViewHolder(itemView);
            }
        };
        abstractC1704780uM5183.LIZJ(true);
        linkedHashMap3.put(numValueOf185, abstractC1704780uM5183);
        Integer numValueOf186 = Integer.valueOf(i93);
        AbstractC1704780uM5<StoryGroupPFPViewHolder> abstractC1704780uM5184 = new AbstractC1704780uM5<StoryGroupPFPViewHolder>() { // from class: X.0Mej
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(111);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StoryGroupPFPViewHolder(itemView);
            }
        };
        abstractC1704780uM5184.LIZJ(false);
        linkedHashMap3.put(numValueOf186, abstractC1704780uM5184);
        linkedHashMap2.put(Integer.valueOf(iLIZ93), "StoryGroupPFPData");
        linkedHashMap2.put(Integer.valueOf(i93), "StoryGroupPFPData");
        int iLIZ94 = LIZ();
        int i94 = iLIZ94 + 1;
        linkedHashMap.put(C572990MSo.class, new Pair(Integer.valueOf(iLIZ94), Integer.valueOf(i94)));
        Integer numValueOf187 = Integer.valueOf(iLIZ94);
        AbstractC1704780uM5<C0MSI> abstractC1704780uM5185 = new AbstractC1704780uM5<C0MSI>() { // from class: X.0Mek
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1944;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(116);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MSI(itemView);
            }
        };
        abstractC1704780uM5185.LIZJ(true);
        linkedHashMap3.put(numValueOf187, abstractC1704780uM5185);
        Integer numValueOf188 = Integer.valueOf(i94);
        AbstractC1704780uM5<C0MSI> abstractC1704780uM5186 = new AbstractC1704780uM5<C0MSI>() { // from class: X.0Mek
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1944;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(116);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MSI(itemView);
            }
        };
        abstractC1704780uM5186.LIZJ(false);
        linkedHashMap3.put(numValueOf188, abstractC1704780uM5186);
        linkedHashMap2.put(Integer.valueOf(iLIZ94), "StoryChangeVideoData");
        linkedHashMap2.put(Integer.valueOf(i94), "StoryChangeVideoData");
        int iLIZ95 = LIZ();
        int i95 = iLIZ95 + 1;
        linkedHashMap.put(C573000MSp.class, new Pair(Integer.valueOf(iLIZ95), Integer.valueOf(i95)));
        Integer numValueOf189 = Integer.valueOf(iLIZ95);
        AbstractC1704780uM5<StoryGroupPFPVideoViewHolder> abstractC1704780uM5187 = new AbstractC1704780uM5<StoryGroupPFPVideoViewHolder>() { // from class: X.0Mel
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(116);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StoryGroupPFPVideoViewHolder(itemView);
            }
        };
        abstractC1704780uM5187.LIZJ(true);
        linkedHashMap3.put(numValueOf189, abstractC1704780uM5187);
        Integer numValueOf190 = Integer.valueOf(i95);
        AbstractC1704780uM5<StoryGroupPFPVideoViewHolder> abstractC1704780uM5188 = new AbstractC1704780uM5<StoryGroupPFPVideoViewHolder>() { // from class: X.0Mel
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d199b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(116);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new StoryGroupPFPVideoViewHolder(itemView);
            }
        };
        abstractC1704780uM5188.LIZJ(false);
        linkedHashMap3.put(numValueOf190, abstractC1704780uM5188);
        linkedHashMap2.put(Integer.valueOf(iLIZ95), "StoryGroupPFPVideoData");
        linkedHashMap2.put(Integer.valueOf(i95), "StoryGroupPFPVideoData");
        int iLIZ96 = LIZ();
        int i96 = iLIZ96 + 1;
        linkedHashMap.put(C0MTW.class, new Pair(Integer.valueOf(iLIZ96), Integer.valueOf(i96)));
        Integer numValueOf191 = Integer.valueOf(iLIZ96);
        AbstractC1704780uM5<C0MYB> abstractC1704780uM5189 = new AbstractC1704780uM5<C0MYB>() { // from class: X.0Mew
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(81);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MYB(itemView);
            }
        };
        abstractC1704780uM5189.LIZJ(true);
        linkedHashMap3.put(numValueOf191, abstractC1704780uM5189);
        Integer numValueOf192 = Integer.valueOf(i96);
        AbstractC1704780uM5<C0MYB> abstractC1704780uM5190 = new AbstractC1704780uM5<C0MYB>() { // from class: X.0Mew
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(81);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MYB(itemView);
            }
        };
        abstractC1704780uM5190.LIZJ(false);
        linkedHashMap3.put(numValueOf192, abstractC1704780uM5190);
        linkedHashMap2.put(Integer.valueOf(iLIZ96), "SubscribeData");
        linkedHashMap2.put(Integer.valueOf(i96), "SubscribeData");
        int iLIZ97 = LIZ();
        int i97 = iLIZ97 + 1;
        linkedHashMap.put(C581360MkN.class, new Pair(Integer.valueOf(iLIZ97), Integer.valueOf(i97)));
        Integer numValueOf193 = Integer.valueOf(iLIZ97);
        AbstractC1704780uM5<C581760Ml1> abstractC1704780uM5191 = new AbstractC1704780uM5<C581760Ml1>() { // from class: X.0Mfz
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d198f;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C581760Ml1(itemView);
            }
        };
        abstractC1704780uM5191.LIZJ(true);
        linkedHashMap3.put(numValueOf193, abstractC1704780uM5191);
        Integer numValueOf194 = Integer.valueOf(i97);
        AbstractC1704780uM5<C581760Ml1> abstractC1704780uM5192 = new AbstractC1704780uM5<C581760Ml1>() { // from class: X.0Mfz
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d198f;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(1);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C581760Ml1(itemView);
            }
        };
        abstractC1704780uM5192.LIZJ(false);
        linkedHashMap3.put(numValueOf194, abstractC1704780uM5192);
        linkedHashMap2.put(Integer.valueOf(iLIZ97), "NewSystemData");
        linkedHashMap2.put(Integer.valueOf(i97), "NewSystemData");
        int iLIZ98 = LIZ();
        int i98 = iLIZ98 + 1;
        linkedHashMap.put(C573360MTz.class, new Pair(Integer.valueOf(iLIZ98), Integer.valueOf(i98)));
        Integer numValueOf195 = Integer.valueOf(iLIZ98);
        AbstractC1704780uM5<RecallViewHolder> abstractC1704780uM5193 = new AbstractC1704780uM5<RecallViewHolder>() { // from class: X.0Mg0
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new RecallViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 429));
            }
        };
        abstractC1704780uM5193.LIZJ(true);
        linkedHashMap3.put(numValueOf195, abstractC1704780uM5193);
        Integer numValueOf196 = Integer.valueOf(i98);
        AbstractC1704780uM5<RecallViewHolder> abstractC1704780uM5194 = new AbstractC1704780uM5<RecallViewHolder>() { // from class: X.0Mg0
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new RecallViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 429));
            }
        };
        abstractC1704780uM5194.LIZJ(false);
        linkedHashMap3.put(numValueOf196, abstractC1704780uM5194);
        linkedHashMap2.put(Integer.valueOf(iLIZ98), "RecallData");
        linkedHashMap2.put(Integer.valueOf(i98), "RecallData");
        int iLIZ99 = LIZ();
        int i99 = iLIZ99 + 1;
        linkedHashMap.put(C0MU0.class, new Pair(Integer.valueOf(iLIZ99), Integer.valueOf(i99)));
        Integer numValueOf197 = Integer.valueOf(iLIZ99);
        AbstractC1704780uM5<SystemViewHolder> abstractC1704780uM5195 = new AbstractC1704780uM5<SystemViewHolder>() { // from class: X.0MgJ
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new SystemViewHolder(itemView);
            }
        };
        abstractC1704780uM5195.LIZJ(true);
        linkedHashMap3.put(numValueOf197, abstractC1704780uM5195);
        Integer numValueOf198 = Integer.valueOf(i99);
        AbstractC1704780uM5<SystemViewHolder> abstractC1704780uM5196 = new AbstractC1704780uM5<SystemViewHolder>() { // from class: X.0MgJ
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new SystemViewHolder(itemView);
            }
        };
        abstractC1704780uM5196.LIZJ(false);
        linkedHashMap3.put(numValueOf198, abstractC1704780uM5196);
        linkedHashMap2.put(Integer.valueOf(iLIZ99), "SystemData");
        linkedHashMap2.put(Integer.valueOf(i99), "SystemData");
        int iLIZ100 = LIZ();
        int i100 = iLIZ100 + 1;
        linkedHashMap.put(C0MT7.class, new Pair(Integer.valueOf(iLIZ100), Integer.valueOf(i100)));
        Integer numValueOf199 = Integer.valueOf(iLIZ100);
        AbstractC1704780uM5<TextBigEmojiAnimationViewHolder> abstractC1704780uM5197 = new AbstractC1704780uM5<TextBigEmojiAnimationViewHolder>() { // from class: X.0MgL
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e4;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextBigEmojiAnimationViewHolder(itemView);
            }
        };
        abstractC1704780uM5197.LIZJ(true);
        linkedHashMap3.put(numValueOf199, abstractC1704780uM5197);
        Integer numValueOf200 = Integer.valueOf(i100);
        AbstractC1704780uM5<TextBigEmojiAnimationViewHolder> abstractC1704780uM5198 = new AbstractC1704780uM5<TextBigEmojiAnimationViewHolder>() { // from class: X.0MgL
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e4;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextBigEmojiAnimationViewHolder(itemView);
            }
        };
        abstractC1704780uM5198.LIZJ(false);
        linkedHashMap3.put(numValueOf200, abstractC1704780uM5198);
        linkedHashMap2.put(Integer.valueOf(iLIZ100), "AnimationSmallEmojiOnlyData");
        linkedHashMap2.put(Integer.valueOf(i100), "AnimationSmallEmojiOnlyData");
        int iLIZ101 = LIZ();
        int i101 = iLIZ101 + 1;
        linkedHashMap.put(C0MT8.class, new Pair(Integer.valueOf(iLIZ101), Integer.valueOf(i101)));
        Integer numValueOf201 = Integer.valueOf(iLIZ101);
        AbstractC1704780uM5<C0MLK> abstractC1704780uM5199 = new AbstractC1704780uM5<C0MLK>() { // from class: X.0Mem
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e6;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MLK(itemView);
            }
        };
        abstractC1704780uM5199.LIZJ(true);
        linkedHashMap3.put(numValueOf201, abstractC1704780uM5199);
        Integer numValueOf202 = Integer.valueOf(i101);
        AbstractC1704780uM5<C0MLK> abstractC1704780uM5200 = new AbstractC1704780uM5<C0MLK>() { // from class: X.0Mem
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e6;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MLK(itemView);
            }
        };
        abstractC1704780uM5200.LIZJ(false);
        linkedHashMap3.put(numValueOf202, abstractC1704780uM5200);
        linkedHashMap2.put(Integer.valueOf(iLIZ101), "BigEmojiOnlyData");
        linkedHashMap2.put(Integer.valueOf(i101), "BigEmojiOnlyData");
        int iLIZ102 = LIZ();
        int i102 = iLIZ102 + 1;
        linkedHashMap.put(C573630MVa.class, new Pair(Integer.valueOf(iLIZ102), Integer.valueOf(i102)));
        Integer numValueOf203 = Integer.valueOf(iLIZ102);
        AbstractC1704780uM5<TextOnlyForRefViewHolder> abstractC1704780uM5201 = new AbstractC1704780uM5<TextOnlyForRefViewHolder>() { // from class: X.0Mg1
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyForRefViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 433));
            }
        };
        abstractC1704780uM5201.LIZJ(true);
        linkedHashMap3.put(numValueOf203, abstractC1704780uM5201);
        Integer numValueOf204 = Integer.valueOf(i102);
        AbstractC1704780uM5<TextOnlyForRefViewHolder> abstractC1704780uM5202 = new AbstractC1704780uM5<TextOnlyForRefViewHolder>() { // from class: X.0Mg1
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyForRefViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 433));
            }
        };
        abstractC1704780uM5202.LIZJ(false);
        linkedHashMap3.put(numValueOf204, abstractC1704780uM5202);
        linkedHashMap2.put(Integer.valueOf(iLIZ102), "TextOnlyForRefData");
        linkedHashMap2.put(Integer.valueOf(i102), "TextOnlyForRefData");
        int iLIZ103 = LIZ();
        int i103 = iLIZ103 + 1;
        linkedHashMap.put(C573750MVm.class, new Pair(Integer.valueOf(iLIZ103), Integer.valueOf(i103)));
        Integer numValueOf205 = Integer.valueOf(iLIZ103);
        AbstractC1704780uM5<TextOnlyViewHolder> abstractC1704780uM5203 = new AbstractC1704780uM5<TextOnlyViewHolder>() { // from class: X.0MfX
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView);
            }
        };
        abstractC1704780uM5203.LIZJ(true);
        linkedHashMap3.put(numValueOf205, abstractC1704780uM5203);
        Integer numValueOf206 = Integer.valueOf(i103);
        AbstractC1704780uM5<TextOnlyViewHolder> abstractC1704780uM5204 = new AbstractC1704780uM5<TextOnlyViewHolder>() { // from class: X.0MfX
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return true;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView);
            }
        };
        abstractC1704780uM5204.LIZJ(false);
        linkedHashMap3.put(numValueOf206, abstractC1704780uM5204);
        linkedHashMap2.put(Integer.valueOf(iLIZ103), "TextOnlyData");
        linkedHashMap2.put(Integer.valueOf(i103), "TextOnlyData");
        int iLIZ104 = LIZ();
        int i104 = iLIZ104 + 1;
        linkedHashMap.put(C571140MLl.class, new Pair(Integer.valueOf(iLIZ104), Integer.valueOf(i104)));
        Integer numValueOf207 = Integer.valueOf(iLIZ104);
        AbstractC1704780uM5<TextWelcomeViewHolder> abstractC1704780uM5205 = new AbstractC1704780uM5<TextWelcomeViewHolder>() { // from class: X.0Men
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1cff;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextWelcomeViewHolder(itemView);
            }
        };
        abstractC1704780uM5205.LIZJ(true);
        linkedHashMap3.put(numValueOf207, abstractC1704780uM5205);
        Integer numValueOf208 = Integer.valueOf(i104);
        AbstractC1704780uM5<TextWelcomeViewHolder> abstractC1704780uM5206 = new AbstractC1704780uM5<TextWelcomeViewHolder>() { // from class: X.0Men
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1cff;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextWelcomeViewHolder(itemView);
            }
        };
        abstractC1704780uM5206.LIZJ(false);
        linkedHashMap3.put(numValueOf208, abstractC1704780uM5206);
        linkedHashMap2.put(Integer.valueOf(iLIZ104), "TextWelcomeData");
        linkedHashMap2.put(Integer.valueOf(i104), "TextWelcomeData");
        int iLIZ105 = LIZ();
        int i105 = iLIZ105 + 1;
        linkedHashMap.put(C0MT9.class, new Pair(Integer.valueOf(iLIZ105), Integer.valueOf(i105)));
        Integer numValueOf209 = Integer.valueOf(iLIZ105);
        AbstractC1704780uM5<C571790MNy> abstractC1704780uM5207 = new AbstractC1704780uM5<C571790MNy>() { // from class: X.0Mg7
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e7;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0MNy
                    public final C572130MPg T4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        super.onAttachedToWindow();
                        EventBusWrapper.register(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        EventBusWrapper.unregister(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return !C539450Kyy.LIZJ(Z2());
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C1702090uHk O2() {
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null) {
                            sessionInfo.isGroupChat();
                        }
                        return new C0MO0();
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void X3(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        this.p2 = false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.T4 = (C572130MPg) InjectionViewModelKt.LIZJ(this, "text_once_view_manager");
                    }

                    @Subscribe(threadMode = ThreadMode.MAIN)
                    public final void onMessageRecalled(C571780MNx event) {
                        C572130MPg c572130MPg;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event.LIZ.getMsgId() == Z2().getMsgId() && (c572130MPg = this.T4) != null) {
                            c572130MPg.d.add(Long.valueOf(event.LIZ.getMsgId()));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
                    public final void q4(C573750MVm item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        TextContent textContent = (TextContent) item.LIZIZ;
                        if (textContent == null || textContent.getText() == null) {
                            return;
                        }
                        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                        Integer numLJI = ChatBubbleHelper.LJI(item.LIZ);
                        TextOnceViewHelper.LJII(Z2(), this.O4, this.T4, textContent, numLJI, this.p2, this.u2);
                        if (numLJI != null) {
                            IMMsgTextView iMMsgTextView = this.O4;
                            if (iMMsgTextView != null) {
                                iMMsgTextView.setTextColor(numLJI.intValue());
                            }
                            View view = this.y;
                            if (view != null) {
                                view.setBackgroundResource(0);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void k4(int i106) {
                        TextContent textContent;
                        View view;
                        super.k4(i106);
                        View view2 = this.y;
                        if (view2 != null) {
                            view2.setBackgroundResource(0);
                        }
                        Message messageZ2 = Z2();
                        BaseContent baseContent = this.C1;
                        if ((baseContent instanceof TextContent) && (textContent = (TextContent) baseContent) != null) {
                            C576290McC c576290McC = this.T1;
                            if (c576290McC != null && c576290McC.LIZIZ() && (view = this.z) != null) {
                                view.setBackgroundResource(0);
                            }
                            C576290McC c576290McC2 = this.T1;
                            if (c576290McC2 != null) {
                                Boolean bool = Boolean.TRUE;
                                AbstractC576280McB abstractC576280McB = c576290McC2.LJII;
                                if (abstractC576280McB != null) {
                                    abstractC576280McB.LJIILLIIL(bool);
                                }
                            }
                            TextOnceViewHelper.LJII(messageZ2, this.O4, this.T4, textContent, Integer.valueOf(i106), false, messageZ2.isSelf());
                            IMMsgTextView iMMsgTextView = this.O4;
                            if (iMMsgTextView != null) {
                                iMMsgTextView.setTextColor(i106);
                            }
                            IMMsgTextView iMMsgTextView2 = this.O4;
                            if (iMMsgTextView2 != null) {
                                iMMsgTextView2.LJ(0, 0, 0, 0);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void U3(View view) {
                        View view2;
                        TextContent textContent;
                        Intrinsics.checkNotNullParameter(view, "view");
                        view.setPadding(0, 0, 0, 0);
                        IMMsgTextView iMMsgTextView = this.O4;
                        if (iMMsgTextView != null) {
                            float f = 16;
                            float f2 = 8;
                            iMMsgTextView.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        C576290McC c576290McC = this.T1;
                        if (c576290McC != null) {
                            Boolean bool = Boolean.FALSE;
                            AbstractC576280McB abstractC576280McB = c576290McC.LJII;
                            if (abstractC576280McB != null) {
                                abstractC576280McB.LJIILLIIL(bool);
                            }
                        }
                        BaseContent baseContent = this.C1;
                        if ((baseContent instanceof TextContent) && (textContent = (TextContent) baseContent) != null) {
                            TextOnceViewHelper.LJII(Z2(), this.O4, this.T4, textContent, null, false, Z2().isSelf());
                        }
                        i4(Z2());
                        C576290McC c576290McC2 = this.T1;
                        if ((c576290McC2 != null && c576290McC2.LIZIZ()) || (view2 = this.P4) == null) {
                            return;
                        }
                        view2.setPadding(0, 0, 0, 0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void V3(boolean r8) {
                        /*
                            r7 = this;
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMBubbleOnceTextLengthFix.LIZ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            r6 = 0
                            r4 = 1
                            if (r0 != r4) goto Lef
                            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r3 = r7.O4
                            if (r3 == 0) goto L93
                            android.view.View r0 = r7.itemView
                            android.content.Context r2 = r0.getContext()
                            java.lang.String r5 = "getContext(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
                            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.class
                            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
                            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
                            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic) r1
                            if (r1 == 0) goto Le3
                            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.n4
                            if (r0 == 0) goto Ldd
                            boolean r0 = r0.isInPadMode()
                            if (r0 != r4) goto Ldd
                            int r2 = r1.LJIJI()
                        L39:
                            com.bytedance.im.core.model.Message r0 = r7.Z2()
                            if (r0 == 0) goto Lda
                            boolean r1 = r0.isSelf()
                            com.bytedance.keva.Keva r0 = X.C1748120vTz.LIZ
                            android.util.LruCache<java.lang.Long, X.0vU1> r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ
                            com.bytedance.im.core.model.Message r0 = r7.Z2()
                            java.lang.String r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LJII(r0)
                            if (r0 != 0) goto L53
                            java.lang.String r0 = ""
                        L53:
                            android.graphics.Rect r0 = X.C1748120vTz.LIZ(r0, r1)
                            if (r0 == 0) goto Lda
                            int r4 = r0.left
                            int r0 = r0.right
                        L5d:
                            int r4 = r4 + r0
                            X.0McC r0 = r7.T1
                            if (r0 == 0) goto L69
                            boolean r0 = r0.LIZIZ()
                            if (r0 != 0) goto L69
                            r6 = 1
                        L69:
                            r0 = r6 ^ 1
                            r1 = 500(0x1f4, float:7.0E-43)
                            if (r8 != 0) goto L94
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
                            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
                            android.view.View r0 = r7.itemView
                            android.content.Context r1 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                            r0 = 136(0x88, float:1.9E-43)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
                            int r2 = r2 - r0
                        L90:
                            r3.setMaxWidthPx(r2)
                        L93:
                            return
                        L94:
                            if (r0 != 0) goto Lb9
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
                            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
                            android.view.View r0 = r7.itemView
                            android.content.Context r1 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                            r0 = 182(0xb6, float:2.55E-43)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
                        Lb6:
                            int r2 = r2 - r0
                            int r2 = r2 - r4
                            goto L90
                        Lb9:
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
                            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
                            android.view.View r0 = r7.itemView
                            android.content.Context r1 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                            r0 = 172(0xac, float:2.41E-43)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
                            goto Lb6
                        Lda:
                            r4 = 0
                            r0 = 0
                            goto L5d
                        Ldd:
                            int r2 = r1.LJIIZILJ()
                            goto L39
                        Le3:
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            int r2 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
                            goto L39
                        Lef:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571790MNy.V3(boolean):void");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MNz
                            public final /* synthetic */ Message LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                if (super.LJIL() && !C539450Kyy.LIZJ(this.LJIIIZ)) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = message;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i106, List list) {
                        o4((C573750MVm) splitDataEx, i106, list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
                    public final void o4(C573750MVm item, int i106, List<Object> payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.o4(item, i106, payloads);
                        if (C539450Kyy.LIZJ(Z2())) {
                            Set<String> set = C559610LqO.LIZ;
                            C559610LqO.LIZJ(Z2());
                        }
                    }
                };
            }
        };
        abstractC1704780uM5207.LIZJ(true);
        linkedHashMap3.put(numValueOf209, abstractC1704780uM5207);
        Integer numValueOf210 = Integer.valueOf(i105);
        AbstractC1704780uM5<C571790MNy> abstractC1704780uM5208 = new AbstractC1704780uM5<C571790MNy>() { // from class: X.0Mg7
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e7;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0MNy
                    public final C572130MPg T4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        super.onAttachedToWindow();
                        EventBusWrapper.register(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onDetachedFromWindow() {
                        super.onDetachedFromWindow();
                        EventBusWrapper.unregister(this);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return !C539450Kyy.LIZJ(Z2());
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final C1702090uHk O2() {
                        SessionInfo sessionInfo = this.n4;
                        if (sessionInfo != null) {
                            sessionInfo.isGroupChat();
                        }
                        return new C0MO0();
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void X3(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        this.p2 = false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        this.T4 = (C572130MPg) InjectionViewModelKt.LIZJ(this, "text_once_view_manager");
                    }

                    @Subscribe(threadMode = ThreadMode.MAIN)
                    public final void onMessageRecalled(C571780MNx event) {
                        C572130MPg c572130MPg;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event.LIZ.getMsgId() == Z2().getMsgId() && (c572130MPg = this.T4) != null) {
                            c572130MPg.d.add(Long.valueOf(event.LIZ.getMsgId()));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
                    public final void q4(C573750MVm item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        TextContent textContent = (TextContent) item.LIZIZ;
                        if (textContent == null || textContent.getText() == null) {
                            return;
                        }
                        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                        Integer numLJI = ChatBubbleHelper.LJI(item.LIZ);
                        TextOnceViewHelper.LJII(Z2(), this.O4, this.T4, textContent, numLJI, this.p2, this.u2);
                        if (numLJI != null) {
                            IMMsgTextView iMMsgTextView = this.O4;
                            if (iMMsgTextView != null) {
                                iMMsgTextView.setTextColor(numLJI.intValue());
                            }
                            View view = this.y;
                            if (view != null) {
                                view.setBackgroundResource(0);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void k4(int i106) {
                        TextContent textContent;
                        View view;
                        super.k4(i106);
                        View view2 = this.y;
                        if (view2 != null) {
                            view2.setBackgroundResource(0);
                        }
                        Message messageZ2 = Z2();
                        BaseContent baseContent = this.C1;
                        if ((baseContent instanceof TextContent) && (textContent = (TextContent) baseContent) != null) {
                            C576290McC c576290McC = this.T1;
                            if (c576290McC != null && c576290McC.LIZIZ() && (view = this.z) != null) {
                                view.setBackgroundResource(0);
                            }
                            C576290McC c576290McC2 = this.T1;
                            if (c576290McC2 != null) {
                                Boolean bool = Boolean.TRUE;
                                AbstractC576280McB abstractC576280McB = c576290McC2.LJII;
                                if (abstractC576280McB != null) {
                                    abstractC576280McB.LJIILLIIL(bool);
                                }
                            }
                            TextOnceViewHelper.LJII(messageZ2, this.O4, this.T4, textContent, Integer.valueOf(i106), false, messageZ2.isSelf());
                            IMMsgTextView iMMsgTextView = this.O4;
                            if (iMMsgTextView != null) {
                                iMMsgTextView.setTextColor(i106);
                            }
                            IMMsgTextView iMMsgTextView2 = this.O4;
                            if (iMMsgTextView2 != null) {
                                iMMsgTextView2.LJ(0, 0, 0, 0);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void U3(View view) {
                        View view2;
                        TextContent textContent;
                        Intrinsics.checkNotNullParameter(view, "view");
                        view.setPadding(0, 0, 0, 0);
                        IMMsgTextView iMMsgTextView = this.O4;
                        if (iMMsgTextView != null) {
                            float f = 16;
                            float f2 = 8;
                            iMMsgTextView.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        C576290McC c576290McC = this.T1;
                        if (c576290McC != null) {
                            Boolean bool = Boolean.FALSE;
                            AbstractC576280McB abstractC576280McB = c576290McC.LJII;
                            if (abstractC576280McB != null) {
                                abstractC576280McB.LJIILLIIL(bool);
                            }
                        }
                        BaseContent baseContent = this.C1;
                        if ((baseContent instanceof TextContent) && (textContent = (TextContent) baseContent) != null) {
                            TextOnceViewHelper.LJII(Z2(), this.O4, this.T4, textContent, null, false, Z2().isSelf());
                        }
                        i4(Z2());
                        C576290McC c576290McC2 = this.T1;
                        if ((c576290McC2 != null && c576290McC2.LIZIZ()) || (view2 = this.P4) == null) {
                            return;
                        }
                        view2.setPadding(0, 0, 0, 0);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void V3(boolean v) {
                        /*
                            this = this;
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMBubbleOnceTextLengthFix.LIZ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            r6 = 0
                            r4 = 1
                            if (r0 != r4) goto Lef
                            com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView r3 = r7.O4
                            if (r3 == 0) goto L93
                            android.view.View r0 = r7.itemView
                            android.content.Context r2 = r0.getContext()
                            java.lang.String r5 = "getContext(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
                            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.class
                            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
                            java.lang.Object r1 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
                            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic r1 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic) r1
                            if (r1 == 0) goto Le3
                            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r7.n4
                            if (r0 == 0) goto Ldd
                            boolean r0 = r0.isInPadMode()
                            if (r0 != r4) goto Ldd
                            int r2 = r1.LJIJI()
                        L39:
                            com.bytedance.im.core.model.Message r0 = r7.Z2()
                            if (r0 == 0) goto Lda
                            boolean r1 = r0.isSelf()
                            com.bytedance.keva.Keva r0 = X.C1748120vTz.LIZ
                            android.util.LruCache<java.lang.Long, X.0vU1> r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ
                            com.bytedance.im.core.model.Message r0 = r7.Z2()
                            java.lang.String r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LJII(r0)
                            if (r0 != 0) goto L53
                            java.lang.String r0 = ""
                        L53:
                            android.graphics.Rect r0 = X.C1748120vTz.LIZ(r0, r1)
                            if (r0 == 0) goto Lda
                            int r4 = r0.left
                            int r0 = r0.right
                        L5d:
                            int r4 = r4 + r0
                            X.0McC r0 = r7.T1
                            if (r0 == 0) goto L69
                            boolean r0 = r0.LIZIZ()
                            if (r0 != 0) goto L69
                            r6 = 1
                        L69:
                            r0 = r6 ^ 1
                            r1 = 500(0x1f4, float:7.0E-43)
                            if (r8 != 0) goto L94
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
                            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
                            android.view.View r0 = r7.itemView
                            android.content.Context r1 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                            r0 = 136(0x88, float:1.9E-43)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
                            int r2 = r2 - r0
                        L90:
                            r3.setMaxWidthPx(r2)
                        L93:
                            return
                        L94:
                            if (r0 != 0) goto Lb9
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
                            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
                            android.view.View r0 = r7.itemView
                            android.content.Context r1 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                            r0 = 182(0xb6, float:2.55E-43)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
                        Lb6:
                            int r2 = r2 - r0
                            int r2 = r2 - r4
                            goto L90
                        Lb9:
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r0, r1)
                            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
                            android.view.View r0 = r7.itemView
                            android.content.Context r1 = r0.getContext()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
                            r0 = 172(0xac, float:2.41E-43)
                            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r1, r0)
                            goto Lb6
                        Lda:
                            r4 = 0
                            r0 = 0
                            goto L5d
                        Ldd:
                            int r2 = r1.LJIIZILJ()
                            goto L39
                        Le3:
                            android.view.View r0 = r7.itemView
                            android.content.Context r0 = r0.getContext()
                            int r2 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
                            goto L39
                        Lef:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C571790MNy.V3(boolean):void");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MNz
                            public final /* synthetic */ Message LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return true;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                if (super.LJIL() && !C539450Kyy.LIZJ(this.LJIIIZ)) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = message;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i106, List list) {
                        o4((C573750MVm) splitDataEx, i106, list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
                    public final void o4(C573750MVm item, int i106, List<Object> payloads) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.o4(item, i106, payloads);
                        if (C539450Kyy.LIZJ(Z2())) {
                            Set<String> set = C559610LqO.LIZ;
                            C559610LqO.LIZJ(Z2());
                        }
                    }
                };
            }
        };
        abstractC1704780uM5208.LIZJ(false);
        linkedHashMap3.put(numValueOf210, abstractC1704780uM5208);
        linkedHashMap2.put(Integer.valueOf(iLIZ105), "TextOnceViewData");
        linkedHashMap2.put(Integer.valueOf(i105), "TextOnceViewData");
        int iLIZ106 = LIZ();
        int i106 = iLIZ106 + 1;
        linkedHashMap.put(C573740MVl.class, new Pair(Integer.valueOf(iLIZ106), Integer.valueOf(i106)));
        Integer numValueOf211 = Integer.valueOf(iLIZ106);
        AbstractC1704780uM5<TextWebLinkCardViewHolder> abstractC1704780uM5209 = new AbstractC1704780uM5<TextWebLinkCardViewHolder>() { // from class: X.0v5U
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                if (ImUrlParseToVideoExp.LIZ()) {
                    return R.layout.__res_0x7f0d19c6;
                }
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextWebLinkCardViewHolder(itemView);
            }
        };
        abstractC1704780uM5209.LIZJ(true);
        linkedHashMap3.put(numValueOf211, abstractC1704780uM5209);
        Integer numValueOf212 = Integer.valueOf(i106);
        AbstractC1704780uM5<TextWebLinkCardViewHolder> abstractC1704780uM5210 = new AbstractC1704780uM5<TextWebLinkCardViewHolder>() { // from class: X.0v5U
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(7);
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                if (ImUrlParseToVideoExp.LIZ()) {
                    return R.layout.__res_0x7f0d19c6;
                }
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextWebLinkCardViewHolder(itemView);
            }
        };
        abstractC1704780uM5210.LIZJ(false);
        linkedHashMap3.put(numValueOf212, abstractC1704780uM5210);
        linkedHashMap2.put(Integer.valueOf(iLIZ106), "TextWebLinkCardData");
        linkedHashMap2.put(Integer.valueOf(i106), "TextWebLinkCardData");
        int iLIZ107 = LIZ();
        int i107 = iLIZ107 + 1;
        linkedHashMap.put(C0MUY.class, new Pair(Integer.valueOf(iLIZ107), Integer.valueOf(i107)));
        Integer numValueOf213 = Integer.valueOf(iLIZ107);
        AbstractC1704780uM5<C0MM8> abstractC1704780uM5211 = new AbstractC1704780uM5<C0MM8>() { // from class: X.0Mez
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(182);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MUY>(itemView) { // from class: X.0MM8
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.jev);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.P4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f082824);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS40S0200000_28(this, contentViewContainer, 30));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            Context context = dmtTextView.getContext();
                            Intrinsics.checkNotNull(context);
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            Context context2 = dmtTextView2.getContext();
                            Intrinsics.checkNotNull(context2);
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i108, List payloads) throws Resources.NotFoundException, NumberFormatException {
                        String string;
                        long j;
                        UrlModel coverThumb;
                        ShareTrendsContent shareTrendsContent;
                        String userCount;
                        String userCount2;
                        String trendsName;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i108, payloads);
                        DmtTextView dmtTextView = this.N4;
                        DmtTextView dmtTextView2 = null;
                        if (dmtTextView != null) {
                            ShareTrendsContent shareTrendsContent2 = (ShareTrendsContent) item.LIZIZ;
                            if (shareTrendsContent2 != null) {
                                trendsName = shareTrendsContent2.getTrendsName();
                            } else {
                                trendsName = null;
                            }
                            dmtTextView.setText(trendsName);
                        }
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setVisibility(0);
                        }
                        ShareTrendsContent shareTrendsContent3 = (ShareTrendsContent) item.LIZIZ;
                        if (shareTrendsContent3 != null && (userCount2 = shareTrendsContent3.getUserCount()) != null) {
                            string = StringsKt__StringsKt.trim((CharSequence) userCount2).toString();
                        } else {
                            string = null;
                        }
                        if (string != null && string.length() != 0 && (shareTrendsContent = (ShareTrendsContent) item.LIZIZ) != null && (userCount = shareTrendsContent.getUserCount()) != null) {
                            j = Long.parseLong(userCount);
                        } else {
                            j = 1;
                        }
                        DmtTextView dmtTextView4 = this.O4;
                        if (dmtTextView4 != null) {
                            String string2 = this.itemView.getContext().getResources().getString(R.string.__res_0x7f114c41);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            String str = String.format(string2, Arrays.copyOf(new Object[]{C1HGM.LIZ(j)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView4.setText(str);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        ShareTrendsContent shareTrendsContent4 = (ShareTrendsContent) item.LIZIZ;
                        if (shareTrendsContent4 != null) {
                            coverThumb = shareTrendsContent4.getCoverThumb();
                        } else {
                            coverThumb = null;
                        }
                        c555440Ljf.LIZ.setUrlModel(coverThumb);
                        c555440Ljf.LIZ("cause_ShareTrendsViewHolder");
                        Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt);
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJJIIZ = drawable;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        DmtTextView dmtTextView5 = this.P4;
                        if (dmtTextView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
                            dmtTextView5 = null;
                        }
                        dmtTextView5.setVisibility(0);
                        DmtTextView dmtTextView6 = this.P4;
                        if (dmtTextView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
                        } else {
                            dmtTextView2 = dmtTextView6;
                        }
                        dmtTextView2.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c40));
                    }
                };
            }
        };
        abstractC1704780uM5211.LIZJ(true);
        linkedHashMap3.put(numValueOf213, abstractC1704780uM5211);
        Integer numValueOf214 = Integer.valueOf(i107);
        AbstractC1704780uM5<C0MM8> abstractC1704780uM5212 = new AbstractC1704780uM5<C0MM8>() { // from class: X.0Mez
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c9;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(182);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C0MUY>(itemView) { // from class: X.0MM8
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        GenericDraweeHierarchy hierarchy;
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.jev);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.P4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        RemoteImageView remoteImageView = this.M4;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f082824);
                        }
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS40S0200000_28(this, contentViewContainer, 30));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        DmtTextView dmtTextView = this.N4;
                        if (dmtTextView != null) {
                            Context context = dmtTextView.getContext();
                            Intrinsics.checkNotNull(context);
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
                        }
                        DmtTextView dmtTextView2 = this.O4;
                        if (dmtTextView2 != null) {
                            Context context2 = dmtTextView2.getContext();
                            Intrinsics.checkNotNull(context2);
                            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i108, List payloads) throws Resources.NotFoundException, NumberFormatException {
                        String string;
                        long j;
                        UrlModel coverThumb;
                        ShareTrendsContent shareTrendsContent;
                        String userCount;
                        String userCount2;
                        String trendsName;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i108, payloads);
                        DmtTextView dmtTextView = this.N4;
                        DmtTextView dmtTextView2 = null;
                        if (dmtTextView != null) {
                            ShareTrendsContent shareTrendsContent2 = (ShareTrendsContent) item.LIZIZ;
                            if (shareTrendsContent2 != null) {
                                trendsName = shareTrendsContent2.getTrendsName();
                            } else {
                                trendsName = null;
                            }
                            dmtTextView.setText(trendsName);
                        }
                        DmtTextView dmtTextView3 = this.O4;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setVisibility(0);
                        }
                        ShareTrendsContent shareTrendsContent3 = (ShareTrendsContent) item.LIZIZ;
                        if (shareTrendsContent3 != null && (userCount2 = shareTrendsContent3.getUserCount()) != null) {
                            string = StringsKt__StringsKt.trim((CharSequence) userCount2).toString();
                        } else {
                            string = null;
                        }
                        if (string != null && string.length() != 0 && (shareTrendsContent = (ShareTrendsContent) item.LIZIZ) != null && (userCount = shareTrendsContent.getUserCount()) != null) {
                            j = Long.parseLong(userCount);
                        } else {
                            j = 1;
                        }
                        DmtTextView dmtTextView4 = this.O4;
                        if (dmtTextView4 != null) {
                            String string2 = this.itemView.getContext().getResources().getString(R.string.__res_0x7f114c41);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            String str = String.format(string2, Arrays.copyOf(new Object[]{C1HGM.LIZ(j)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView4.setText(str);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        ShareTrendsContent shareTrendsContent4 = (ShareTrendsContent) item.LIZIZ;
                        if (shareTrendsContent4 != null) {
                            coverThumb = shareTrendsContent4.getCoverThumb();
                        } else {
                            coverThumb = null;
                        }
                        c555440Ljf.LIZ.setUrlModel(coverThumb);
                        c555440Ljf.LIZ("cause_ShareTrendsViewHolder");
                        Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_share_challenge_default_opt);
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJJIIZ = drawable;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        DmtTextView dmtTextView5 = this.P4;
                        if (dmtTextView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
                            dmtTextView5 = null;
                        }
                        dmtTextView5.setVisibility(0);
                        DmtTextView dmtTextView6 = this.P4;
                        if (dmtTextView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
                        } else {
                            dmtTextView2 = dmtTextView6;
                        }
                        dmtTextView2.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c40));
                    }
                };
            }
        };
        abstractC1704780uM5212.LIZJ(false);
        linkedHashMap3.put(numValueOf214, abstractC1704780uM5212);
        linkedHashMap2.put(Integer.valueOf(iLIZ107), "TrendsData");
        linkedHashMap2.put(Integer.valueOf(i107), "TrendsData");
        int iLIZ108 = LIZ();
        int i108 = iLIZ108 + 1;
        linkedHashMap.put(C570860MKj.class, new Pair(Integer.valueOf(iLIZ108), Integer.valueOf(i108)));
        Integer numValueOf215 = Integer.valueOf(iLIZ108);
        AbstractC1704780uM5<C0MII> abstractC1704780uM5213 = new AbstractC1704780uM5<C0MII>() { // from class: X.0Meo
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f1;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(14);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C570860MKj>(itemView) { // from class: X.0MII
                    public RemoteImageView M4;
                    public InterceptTouchFrameLayout N4;
                    public TextView O4;
                    public TextView P4;
                    public View Q4;
                    public CircleOptions R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fca);
                        this.N4 = (InterceptTouchFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
                        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
                        this.P4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d_0_res_0x7f0a2066);
                        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fde);
                        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07063f));
                        this.R4 = builderNewBuilder.build();
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 159));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchFrameLayout interceptTouchFrameLayout = this.N4;
                        if (interceptTouchFrameLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchFrameLayout.setIntercept(z);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        TextView textView = this.O4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                        TextView textView2 = this.P4;
                        if (textView2 != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MIJ
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i109, List payloads) {
                        UrlModel urlModel;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i109, payloads);
                        VideoUpdateTipsContent videoUpdateTipsContent = (VideoUpdateTipsContent) item.LIZIZ;
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        if (videoUpdateTipsContent != null) {
                            urlModel = videoUpdateTipsContent.cover;
                        } else {
                            urlModel = null;
                        }
                        c555440Ljf.LIZ.setUrlModel(urlModel);
                        c555440Ljf.LIZ.LJJ = this.R4;
                        c555440Ljf.LIZ("cause_VideoUpdateTipsViewHolder");
                        if (videoUpdateTipsContent != null) {
                            ImFrescoHelper.LJJIJIIJI(c555440Ljf.LIZ);
                            String str = videoUpdateTipsContent.title;
                            if (str == null) {
                                str = "";
                            }
                            if (TextUtils.isEmpty(str)) {
                                TextView textView = this.O4;
                                if (textView != null) {
                                    textView.setText(C1740710vI2.LIZJ().getText(R.string.__res_0x7f113c8d));
                                }
                            } else {
                                TextView textView2 = this.O4;
                                if (textView2 != null) {
                                    textView2.setText(str);
                                }
                            }
                            View view = this.Q4;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM5213.LIZJ(true);
        linkedHashMap3.put(numValueOf215, abstractC1704780uM5213);
        Integer numValueOf216 = Integer.valueOf(i108);
        AbstractC1704780uM5<C0MII> abstractC1704780uM5214 = new AbstractC1704780uM5<C0MII>() { // from class: X.0Meo
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f1;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(14);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C570860MKj>(itemView) { // from class: X.0MII
                    public RemoteImageView M4;
                    public InterceptTouchFrameLayout N4;
                    public TextView O4;
                    public TextView P4;
                    public View Q4;
                    public CircleOptions R4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fca);
                        this.N4 = (InterceptTouchFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
                        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
                        this.P4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d_0_res_0x7f0a2066);
                        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fde);
                        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07063f));
                        this.R4 = builderNewBuilder.build();
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 159));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void L3(ChatRoomState chatRoomState) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                        super.L3(chatRoomState);
                        InterceptTouchFrameLayout interceptTouchFrameLayout = this.N4;
                        if (interceptTouchFrameLayout != null) {
                            if (chatRoomState != ChatRoomState.NORMAL) {
                                z = true;
                            } else {
                                z = false;
                            }
                            interceptTouchFrameLayout.setIntercept(z);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                        }
                        TextView textView = this.O4;
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), c0mysLIZ.LJIIJJI));
                        }
                        TextView textView2 = this.P4;
                        if (textView2 != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), c0mysLIZ.LJIIL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MIJ
                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx item, int i109, List payloads) {
                        UrlModel urlModel;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i109, payloads);
                        VideoUpdateTipsContent videoUpdateTipsContent = (VideoUpdateTipsContent) item.LIZIZ;
                        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                        if (videoUpdateTipsContent != null) {
                            urlModel = videoUpdateTipsContent.cover;
                        } else {
                            urlModel = null;
                        }
                        c555440Ljf.LIZ.setUrlModel(urlModel);
                        c555440Ljf.LIZ.LJJ = this.R4;
                        c555440Ljf.LIZ("cause_VideoUpdateTipsViewHolder");
                        if (videoUpdateTipsContent != null) {
                            ImFrescoHelper.LJJIJIIJI(c555440Ljf.LIZ);
                            String str = videoUpdateTipsContent.title;
                            if (str == null) {
                                str = "";
                            }
                            if (TextUtils.isEmpty(str)) {
                                TextView textView = this.O4;
                                if (textView != null) {
                                    textView.setText(C1740710vI2.LIZJ().getText(R.string.__res_0x7f113c8d));
                                }
                            } else {
                                TextView textView2 = this.O4;
                                if (textView2 != null) {
                                    textView2.setText(str);
                                }
                            }
                            View view = this.Q4;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM5214.LIZJ(false);
        linkedHashMap3.put(numValueOf216, abstractC1704780uM5214);
        linkedHashMap2.put(Integer.valueOf(iLIZ108), "VideoUpdateTipsData");
        linkedHashMap2.put(Integer.valueOf(i108), "VideoUpdateTipsData");
        int iLIZ109 = LIZ();
        int i109 = iLIZ109 + 1;
        linkedHashMap.put(C573420MUf.class, new Pair(Integer.valueOf(iLIZ109), Integer.valueOf(i109)));
        Integer numValueOf217 = Integer.valueOf(iLIZ109);
        AbstractC1704780uM5<UrgeMergedViewHolder> abstractC1704780uM5215 = new AbstractC1704780uM5<UrgeMergedViewHolder>() { // from class: X.0Mg2
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1a5e;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(85);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new UrgeMergedViewHolder(itemView);
            }
        };
        abstractC1704780uM5215.LIZJ(true);
        linkedHashMap3.put(numValueOf217, abstractC1704780uM5215);
        Integer numValueOf218 = Integer.valueOf(i109);
        AbstractC1704780uM5<UrgeMergedViewHolder> abstractC1704780uM5216 = new AbstractC1704780uM5<UrgeMergedViewHolder>() { // from class: X.0Mg2
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1a5e;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(85);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new UrgeMergedViewHolder(itemView);
            }
        };
        abstractC1704780uM5216.LIZJ(false);
        linkedHashMap3.put(numValueOf218, abstractC1704780uM5216);
        linkedHashMap2.put(Integer.valueOf(iLIZ109), "UrgeMergedData");
        linkedHashMap2.put(Integer.valueOf(i109), "UrgeMergedData");
        int iLIZ110 = LIZ();
        int i110 = iLIZ110 + 1;
        linkedHashMap.put(C0MUU.class, new Pair(Integer.valueOf(iLIZ110), Integer.valueOf(i110)));
        Integer numValueOf219 = Integer.valueOf(iLIZ110);
        C1704610uLo c1704610uLo = new C1704610uLo();
        c1704610uLo.LIZJ(true);
        linkedHashMap3.put(numValueOf219, c1704610uLo);
        Integer numValueOf220 = Integer.valueOf(i110);
        C1704610uLo c1704610uLo2 = new C1704610uLo();
        c1704610uLo2.LIZJ(false);
        linkedHashMap3.put(numValueOf220, c1704610uLo2);
        linkedHashMap2.put(Integer.valueOf(iLIZ110), "VoiceData");
        linkedHashMap2.put(Integer.valueOf(i110), "VoiceData");
        int iLIZ111 = LIZ();
        int i111 = iLIZ111 + 1;
        linkedHashMap.put(C0MUX.class, new Pair(Integer.valueOf(iLIZ111), Integer.valueOf(i111)));
        Integer numValueOf221 = Integer.valueOf(iLIZ111);
        C1704630uLq c1704630uLq = new C1704630uLq();
        c1704630uLq.LIZJ(true);
        linkedHashMap3.put(numValueOf221, c1704630uLq);
        Integer numValueOf222 = Integer.valueOf(i111);
        C1704630uLq c1704630uLq2 = new C1704630uLq();
        c1704630uLq2.LIZJ(false);
        linkedHashMap3.put(numValueOf222, c1704630uLq2);
        linkedHashMap2.put(Integer.valueOf(iLIZ111), "VoiceNewData");
        linkedHashMap2.put(Integer.valueOf(i111), "VoiceNewData");
        int iLIZ112 = LIZ();
        int i112 = iLIZ112 + 1;
        linkedHashMap.put(C0MUV.class, new Pair(Integer.valueOf(iLIZ112), Integer.valueOf(i112)));
        Integer numValueOf223 = Integer.valueOf(iLIZ112);
        C1704640uLr c1704640uLr = new C1704640uLr();
        c1704640uLr.LIZJ(true);
        linkedHashMap3.put(numValueOf223, c1704640uLr);
        Integer numValueOf224 = Integer.valueOf(i112);
        C1704640uLr c1704640uLr2 = new C1704640uLr();
        c1704640uLr2.LIZJ(false);
        linkedHashMap3.put(numValueOf224, c1704640uLr2);
        linkedHashMap2.put(Integer.valueOf(iLIZ112), "VoiceNew1Data");
        linkedHashMap2.put(Integer.valueOf(i112), "VoiceNew1Data");
        int iLIZ113 = LIZ();
        int i113 = iLIZ113 + 1;
        linkedHashMap.put(C0MUW.class, new Pair(Integer.valueOf(iLIZ113), Integer.valueOf(i113)));
        Integer numValueOf225 = Integer.valueOf(iLIZ113);
        C1704620uLp c1704620uLp = new C1704620uLp();
        c1704620uLp.LIZJ(true);
        linkedHashMap3.put(numValueOf225, c1704620uLp);
        Integer numValueOf226 = Integer.valueOf(i113);
        C1704620uLp c1704620uLp2 = new C1704620uLp();
        c1704620uLp2.LIZJ(false);
        linkedHashMap3.put(numValueOf226, c1704620uLp2);
        linkedHashMap2.put(Integer.valueOf(iLIZ113), "VoiceNew2Data");
        linkedHashMap2.put(Integer.valueOf(i113), "VoiceNew2Data");
        int iLIZ114 = LIZ();
        int i114 = iLIZ114 + 1;
        linkedHashMap.put(C0MY0.class, new Pair(Integer.valueOf(iLIZ114), Integer.valueOf(i114)));
        Integer numValueOf227 = Integer.valueOf(iLIZ114);
        AbstractC1704780uM5<C0MY3> abstractC1704780uM5217 = new AbstractC1704780uM5<C0MY3>() { // from class: X.0Me7
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(76);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MY3(itemView);
            }
        };
        abstractC1704780uM5217.LIZJ(true);
        linkedHashMap3.put(numValueOf227, abstractC1704780uM5217);
        Integer numValueOf228 = Integer.valueOf(i114);
        AbstractC1704780uM5<C0MY3> abstractC1704780uM5218 = new AbstractC1704780uM5<C0MY3>() { // from class: X.0Me7
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(76);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MY3(itemView);
            }
        };
        abstractC1704780uM5218.LIZJ(false);
        linkedHashMap3.put(numValueOf228, abstractC1704780uM5218);
        linkedHashMap2.put(Integer.valueOf(iLIZ114), "VsLiveData");
        linkedHashMap2.put(Integer.valueOf(i114), "VsLiveData");
        int iLIZ115 = LIZ();
        int i115 = iLIZ115 + 1;
        linkedHashMap.put(C570990MKw.class, new Pair(Integer.valueOf(iLIZ115), Integer.valueOf(i115)));
        Integer numValueOf229 = Integer.valueOf(iLIZ115);
        AbstractC1704780uM5<C569470MFa> abstractC1704780uM5219 = new AbstractC1704780uM5<C569470MFa>() { // from class: X.0Mf2
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ca;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571020MKz>(itemView) { // from class: X.0MFa
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;
                    public ViewGroup S4;
                    public ViewGroup T4;
                    public TextView U4;
                    public TextView V4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        this.S4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6j);
                        this.T4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id._3_w_res_0x7f0ac454);
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6n);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6f);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 281));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.u2).LJIIJ);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(baseContent, this, this.itemView.getContext(), this.u2) { // from class: X.0MFQ
                            public final /* synthetic */ C569470MFa LJIIJ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                C569470MFa c569470MFa = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c569470MFa.getClass();
                                if (C562960Lvn.LIZ(message2) && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                C569470MFa c569470MFa = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c569470MFa.getClass();
                                if (C562960Lvn.LIZ(message2) && (!(this instanceof C570260MIb))) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                C569470MFa c569470MFa = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c569470MFa.getClass();
                                if (C562960Lvn.LIZ(message2) && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, this.LJIIIZ, baseContent, z);
                                this.LJIIJ = this;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
                    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x00f8  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x0117  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r13, int r14, java.util.List r15) {
                        /*
                            Method dump skipped, instructions count: 282
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C569470MFa.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5219.LIZJ(true);
        linkedHashMap3.put(numValueOf229, abstractC1704780uM5219);
        Integer numValueOf230 = Integer.valueOf(i115);
        AbstractC1704780uM5<C569470MFa> abstractC1704780uM5220 = new AbstractC1704780uM5<C569470MFa>() { // from class: X.0Mf2
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19ca;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571020MKz>(itemView) { // from class: X.0MFa
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public RemoteImageView P4;
                    public RemoteImageView Q4;
                    public RemoteImageView R4;
                    public ViewGroup S4;
                    public ViewGroup T4;
                    public TextView U4;
                    public TextView V4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li0);
                        this.Q4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li1);
                        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.li2);
                        this.S4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6j);
                        this.T4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id._3_w_res_0x7f0ac454);
                        this.U4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6n);
                        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6f);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 281));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.u2).LJIIJ);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(baseContent, this, this.itemView.getContext(), this.u2) { // from class: X.0MFQ
                            public final /* synthetic */ C569470MFa LJIIJ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJFF() {
                                C569470MFa c569470MFa = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c569470MFa.getClass();
                                if (C562960Lvn.LIZ(message2) && super.LJFF()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                C569470MFa c569470MFa = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c569470MFa.getClass();
                                if (C562960Lvn.LIZ(message2) && (!(this instanceof C570260MIb))) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                C569470MFa c569470MFa = this.LJIIJ;
                                Message message2 = this.LJIIIZ;
                                c569470MFa.getClass();
                                if (C562960Lvn.LIZ(message2) && super.LJIL()) {
                                    return true;
                                }
                                return false;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, this.LJIIIZ, baseContent, z);
                                this.LJIIJ = this;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 282
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C569470MFa.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5220.LIZJ(false);
        linkedHashMap3.put(numValueOf230, abstractC1704780uM5220);
        linkedHashMap2.put(Integer.valueOf(iLIZ115), "ShareGoodNewStyleImageData");
        linkedHashMap2.put(Integer.valueOf(i115), "ShareGoodNewStyleImageData");
        int iLIZ116 = LIZ();
        int i116 = iLIZ116 + 1;
        linkedHashMap.put(C571000MKx.class, new Pair(Integer.valueOf(iLIZ116), Integer.valueOf(i116)));
        Integer numValueOf231 = Integer.valueOf(iLIZ116);
        AbstractC1704780uM5<C569530MFg> abstractC1704780uM5221 = new AbstractC1704780uM5<C569530MFg>() { // from class: X.0Mf3
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571020MKz>(itemView) { // from class: X.0MFg
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;
                    public View Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.content_layout);
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.zub);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.c5w);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.lco);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 282));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    public final int o4(String str) {
                        if (str.length() == 0) {
                            return -1;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(str);
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIL));
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIILIIL));
                            }
                            View view = this.Q4;
                            if (view != null) {
                                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIILJJIL));
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0MFL
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                ShareWebContent shareWebContent;
                                BaseContent baseContent2 = this.LJIIIZ;
                                Boolean boolValueOf = null;
                                if ((baseContent2 instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent2) != null) {
                                    boolValueOf = Boolean.valueOf(shareWebContent.getDisableForward());
                                }
                                return !C0G0D.LIZLLL(boolValueOf);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x0145  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r7, int r8, java.util.List r9) throws android.content.res.Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 336
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C569530MFg.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5221.LIZJ(true);
        linkedHashMap3.put(numValueOf231, abstractC1704780uM5221);
        Integer numValueOf232 = Integer.valueOf(i116);
        AbstractC1704780uM5<C569530MFg> abstractC1704780uM5222 = new AbstractC1704780uM5<C569530MFg>() { // from class: X.0Mf3
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571020MKz>(itemView) { // from class: X.0MFg
                    public RemoteImageView M4;
                    public DmtTextView N4;
                    public DmtTextView O4;
                    public DmtTextView P4;
                    public View Q4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.content_layout);
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.icon_iv);
                        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vz6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.zub);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.fw7);
                        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.vj3);
                        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.c5w);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.lco);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 282));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    public final int o4(String str) {
                        if (str.length() == 0) {
                            return -1;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('#');
                        sb.append(str);
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
                        if (c0mysLIZ != null) {
                            ContentViewContainer contentViewContainer = this.x;
                            if (contentViewContainer != null) {
                                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
                            }
                            DmtTextView dmtTextView = this.N4;
                            if (dmtTextView != null) {
                                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI));
                            }
                            DmtTextView dmtTextView2 = this.O4;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIL));
                            }
                            DmtTextView dmtTextView3 = this.P4;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIILIIL));
                            }
                            View view = this.Q4;
                            if (view != null) {
                                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIILJJIL));
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0MFL
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                ShareWebContent shareWebContent;
                                BaseContent baseContent2 = this.LJIIIZ;
                                Boolean boolValueOf = null;
                                if ((baseContent2 instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent2) != null) {
                                    boolValueOf = Boolean.valueOf(shareWebContent.getDisableForward());
                                }
                                return !C0G0D.LIZLLL(boolValueOf);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) throws Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 336
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C569530MFg.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5222.LIZJ(false);
        linkedHashMap3.put(numValueOf232, abstractC1704780uM5222);
        linkedHashMap2.put(Integer.valueOf(iLIZ116), "ShareWebActivityGoodData");
        linkedHashMap2.put(Integer.valueOf(i116), "ShareWebActivityGoodData");
        int iLIZ117 = LIZ();
        int i117 = iLIZ117 + 1;
        linkedHashMap.put(C0MNC.class, new Pair(Integer.valueOf(iLIZ117), Integer.valueOf(i117)));
        Integer numValueOf233 = Integer.valueOf(iLIZ117);
        AbstractC1704780uM5<C0MNA> abstractC1704780uM5223 = new AbstractC1704780uM5<C0MNA>() { // from class: X.0Mf4
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d3;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(60);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MNC>(itemView) { // from class: X.0MNA
                    public RemoteImageView U4;
                    public DmtTextView V4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.i);
                        this.V4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a1l);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 283));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Context context;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        DmtTextView dmtTextView = this.V4;
                        if (dmtTextView != null) {
                            DmtTextView dmtTextView2 = this.N4;
                            if (dmtTextView2 == null || (context = dmtTextView2.getContext()) == null) {
                                context = this.itemView.getContext();
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(this.g2).LJIIL));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r14, int r15, java.util.List r16) {
                        /*
                            Method dump skipped, instructions count: 325
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0MNA.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5223.LIZJ(true);
        linkedHashMap3.put(numValueOf233, abstractC1704780uM5223);
        Integer numValueOf234 = Integer.valueOf(i117);
        AbstractC1704780uM5<C0MNA> abstractC1704780uM5224 = new AbstractC1704780uM5<C0MNA>() { // from class: X.0Mf4
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d3;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(60);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C0MNC>(itemView) { // from class: X.0MNA
                    public RemoteImageView U4;
                    public DmtTextView V4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean H3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        this.U4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.i);
                        this.V4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a1l);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 283));
                        }
                        this.V1.LJIIL(this.x);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        Context context;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        DmtTextView dmtTextView = this.V4;
                        if (dmtTextView != null) {
                            DmtTextView dmtTextView2 = this.N4;
                            if (dmtTextView2 == null || (context = dmtTextView2.getContext()) == null) {
                                context = this.itemView.getContext();
                            }
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(this.g2).LJIIL));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) {
                        /*
                            Method dump skipped, instructions count: 325
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0MNA.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5224.LIZJ(false);
        linkedHashMap3.put(numValueOf234, abstractC1704780uM5224);
        linkedHashMap2.put(Integer.valueOf(iLIZ117), "ShareWebFromThirdData");
        linkedHashMap2.put(Integer.valueOf(i117), "ShareWebFromThirdData");
        int iLIZ118 = LIZ();
        int i118 = iLIZ118 + 1;
        linkedHashMap.put(C571010MKy.class, new Pair(Integer.valueOf(iLIZ118), Integer.valueOf(i118)));
        Integer numValueOf235 = Integer.valueOf(iLIZ118);
        AbstractC1704780uM5<C0MFI> abstractC1704780uM5225 = new AbstractC1704780uM5<C0MFI>() { // from class: X.0Mf5
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571020MKz>(itemView) { // from class: X.0MFI
                    public RemoteImageView M4;
                    public RemoteImageView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l7r);
                        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l7s);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6__res_0x7f0a520c);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 284));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFJ
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                ShareWebContent shareWebContent;
                                BaseContent baseContent2 = this.LJIIIZ;
                                Boolean boolValueOf = null;
                                if ((baseContent2 instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent2) != null) {
                                    boolValueOf = Boolean.valueOf(shareWebContent.getDisableForward());
                                }
                                return !C0G0D.LIZLLL(boolValueOf);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i119, List payloads) {
                        C1746200vQt c1746200vQt;
                        C577040MdP item = (C577040MdP) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i119, payloads);
                        ShareWebContent shareWebContent = (ShareWebContent) item.LIZIZ;
                        if (shareWebContent != null) {
                            DmtTextView dmtTextView = this.O4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareWebContent.getActivityText());
                            }
                            List<C1746200vQt> listLJIIJJI = item.LJIIJJI();
                            if (listLJIIJJI != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, null, null, false);
                            } else {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                                c555440Ljf.LIZ.LIZLLL = shareWebContent.getBigPicUrl();
                                c555440Ljf.LIZ("cause_ShareWebInviteViewHolder");
                                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            }
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.N4);
                            c555440Ljf2.LIZ.LIZLLL = shareWebContent.getSmallIconUrl();
                            c555440Ljf2.LIZ("cause_ShareWebInviteViewHolder2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM5225.LIZJ(true);
        linkedHashMap3.put(numValueOf235, abstractC1704780uM5225);
        Integer numValueOf236 = Integer.valueOf(i118);
        AbstractC1704780uM5<C0MFI> abstractC1704780uM5226 = new AbstractC1704780uM5<C0MFI>() { // from class: X.0Mf5
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d193b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BasicViewHolder<C571020MKz>(itemView) { // from class: X.0MFI
                    public RemoteImageView M4;
                    public RemoteImageView N4;
                    public DmtTextView O4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View itemView2 = this.y;
                        if (itemView2 == null) {
                            itemView2 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        }
                        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l7r);
                        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l7s);
                        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.l6__res_0x7f0a520c);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 284));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        final Context context = this.itemView.getContext();
                        final boolean z = this.u2;
                        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MFJ
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIILIIL() {
                                return false;
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                ShareWebContent shareWebContent;
                                BaseContent baseContent2 = this.LJIIIZ;
                                Boolean boolValueOf = null;
                                if ((baseContent2 instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent2) != null) {
                                    boolValueOf = Boolean.valueOf(shareWebContent.getDisableForward());
                                }
                                return !C0G0D.LIZLLL(boolValueOf);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx splitDataEx, int i119, List payloads) {
                        C1746200vQt c1746200vQt;
                        C577040MdP item = (C577040MdP) splitDataEx;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.r2(item, i119, payloads);
                        ShareWebContent shareWebContent = (ShareWebContent) item.LIZIZ;
                        if (shareWebContent != null) {
                            DmtTextView dmtTextView = this.O4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(shareWebContent.getActivityText());
                            }
                            List<C1746200vQt> listLJIIJJI = item.LJIIJJI();
                            if (listLJIIJJI != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                                ImFrescoHelper.LJIIIZ(c1746200vQt, this.M4, null, null, null, false);
                            } else {
                                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                                c555440Ljf.LIZ.LIZLLL = shareWebContent.getBigPicUrl();
                                c555440Ljf.LIZ("cause_ShareWebInviteViewHolder");
                                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            }
                            C555440Ljf c555440Ljf2 = new C555440Ljf(this.N4);
                            c555440Ljf2.LIZ.LIZLLL = shareWebContent.getSmallIconUrl();
                            c555440Ljf2.LIZ("cause_ShareWebInviteViewHolder2");
                            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                        }
                    }
                };
            }
        };
        abstractC1704780uM5226.LIZJ(false);
        linkedHashMap3.put(numValueOf236, abstractC1704780uM5226);
        linkedHashMap2.put(Integer.valueOf(iLIZ118), "ShareWebInviteData");
        linkedHashMap2.put(Integer.valueOf(i118), "ShareWebInviteData");
        int iLIZ119 = LIZ();
        int i119 = iLIZ119 + 1;
        linkedHashMap.put(C571020MKz.class, new Pair(Integer.valueOf(iLIZ119), Integer.valueOf(i119)));
        Integer numValueOf237 = Integer.valueOf(iLIZ119);
        AbstractC1704780uM5<C0MLD> abstractC1704780uM5227 = new AbstractC1704780uM5<C0MLD>() { // from class: X.0Mf6
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C571020MKz>(itemView) { // from class: X.0MLD
                    public View U4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View view = this.y;
                        if (view == null) {
                            view = this.itemView;
                        }
                        this.U4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.acl);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 285));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareWebContent shareWebContent;
                        String str;
                        ShareWebContent shareWebContent2;
                        super.onAttachedToWindow();
                        T t2 = this.v2;
                        if (t2 != 0 && (shareWebContent2 = (ShareWebContent) t2.LIZIZ) != null) {
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            InterfaceC1849290y7A shopping = platformAbility.getShopping();
                            String ecomShareTrackParams = shareWebContent2.getEcomShareTrackParams();
                            platformAbility.getShopping().LJJIIZI();
                            int conversationType = Z2().getConversationType();
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "web", conversationId);
                        }
                        BaseContent baseContent = this.C1;
                        Message message = null;
                        if ((baseContent instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent) != null) {
                            if (shareWebContent.getAweType() != 0 && !TextUtils.isEmpty(shareWebContent.getMsgTrack())) {
                                String conversationId2 = Z2().getConversationId();
                                if (x3(Z2())) {
                                    str = "group";
                                } else {
                                    str = "private";
                                }
                                C1724700usD.LJIIZILJ(conversationId2, str, this.u2, shareWebContent);
                            }
                            if (shareWebContent.getAweType() == 2610) {
                                View view = this.itemView;
                                SessionInfo sessionInfo = this.n4;
                                T t3 = this.v2;
                                if (t3 != 0) {
                                    message = t3.LIZ;
                                }
                                C1725510utW.LIZ("im_dou_gift_card_show", "a1128.b17614.c3828", view, sessionInfo, message);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    public final int o4(String str) {
                        boolean z;
                        if (str != null && str.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                        if (z) {
                            return -1;
                        }
                        try {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(str);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.web.sha39", "gcolfstr", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e, false, true, 4);
                            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0ML2
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                ShareWebContent shareWebContent;
                                BaseContent baseContent2 = this.LJIIIZ;
                                Boolean boolValueOf = null;
                                if ((baseContent2 instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent2) != null) {
                                    boolValueOf = Boolean.valueOf(shareWebContent.getDisableForward());
                                }
                                return !C0G0D.LIZLLL(boolValueOf);
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                ShareWebContent shareWebContent;
                                if (!super.LJIL()) {
                                    BaseContent baseContent2 = this.LJIIIZ;
                                    if (!(baseContent2 instanceof ShareWebContent) || (shareWebContent = (ShareWebContent) baseContent2) == null || !shareWebContent.isDisableRecall()) {
                                        return false;
                                    }
                                }
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:107:0x023b  */
                    /* JADX WARN: Removed duplicated region for block: B:112:0x0247  */
                    /* JADX WARN: Removed duplicated region for block: B:115:0x024f  */
                    /* JADX WARN: Removed duplicated region for block: B:118:0x0255  */
                    /* JADX WARN: Removed duplicated region for block: B:138:0x032f  */
                    /* JADX WARN: Removed duplicated region for block: B:139:0x0333  */
                    /* JADX WARN: Removed duplicated region for block: B:140:0x0349  */
                    /* JADX WARN: Removed duplicated region for block: B:141:0x034c  */
                    /* JADX WARN: Removed duplicated region for block: B:142:0x034f  */
                    /* JADX WARN: Removed duplicated region for block: B:147:0x0361  */
                    /* JADX WARN: Removed duplicated region for block: B:168:0x03ea  */
                    /* JADX WARN: Removed duplicated region for block: B:185:0x04a4  */
                    /* JADX WARN: Removed duplicated region for block: B:235:0x03f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r24, int r25, java.util.List r26) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 1359
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0MLD.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5227.LIZJ(true);
        linkedHashMap3.put(numValueOf237, abstractC1704780uM5227);
        Integer numValueOf238 = Integer.valueOf(i119);
        AbstractC1704780uM5<C0MLD> abstractC1704780uM5228 = new AbstractC1704780uM5<C0MLD>() { // from class: X.0Mf6
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c7;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(26);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C570420MIr<C571020MKz>(itemView) { // from class: X.0MLD
                    public View U4;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final boolean v3() {
                        return true;
                    }

                    @Override // X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View view = this.y;
                        if (view == null) {
                            view = this.itemView;
                        }
                        this.U4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.acl);
                        this.V1.LJIIL(this.x);
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 285));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
                    public final void onAttachedToWindow() {
                        ShareWebContent shareWebContent;
                        String str;
                        ShareWebContent shareWebContent2;
                        super.onAttachedToWindow();
                        T t2 = this.v2;
                        if (t2 != 0 && (shareWebContent2 = (ShareWebContent) t2.LIZIZ) != null) {
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            InterfaceC1849290y7A shopping = platformAbility.getShopping();
                            String ecomShareTrackParams = shareWebContent2.getEcomShareTrackParams();
                            platformAbility.getShopping().LJJIIZI();
                            int conversationType = Z2().getConversationType();
                            String conversationId = Z2().getConversationId();
                            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "web", conversationId);
                        }
                        BaseContent baseContent = this.C1;
                        Message message = null;
                        if ((baseContent instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent) != null) {
                            if (shareWebContent.getAweType() != 0 && !TextUtils.isEmpty(shareWebContent.getMsgTrack())) {
                                String conversationId2 = Z2().getConversationId();
                                if (x3(Z2())) {
                                    str = "group";
                                } else {
                                    str = "private";
                                }
                                C1724700usD.LJIIZILJ(conversationId2, str, this.u2, shareWebContent);
                            }
                            if (shareWebContent.getAweType() == 2610) {
                                View view = this.itemView;
                                SessionInfo sessionInfo = this.n4;
                                T t3 = this.v2;
                                if (t3 != 0) {
                                    message = t3.LIZ;
                                }
                                C1725510utW.LIZ("im_dou_gift_card_show", "a1128.b17614.c3828", view, sessionInfo, message);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    public final int o4(String str) {
                        boolean z;
                        if (str != null && str.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                        if (z) {
                            return -1;
                        }
                        try {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(str);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
                            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.web.sha39", "gcolfstr", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e, false, true, 4);
                            return iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        return new C575070MaE(this.itemView.getContext(), message, baseContent, this.u2) { // from class: X.0ML2
                            public final /* synthetic */ BaseContent LJIIIZ;

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIIL() {
                                ShareWebContent shareWebContent;
                                BaseContent baseContent2 = this.LJIIIZ;
                                Boolean boolValueOf = null;
                                if ((baseContent2 instanceof ShareWebContent) && (shareWebContent = (ShareWebContent) baseContent2) != null) {
                                    boolValueOf = Boolean.valueOf(shareWebContent.getDisableForward());
                                }
                                return !C0G0D.LIZLLL(boolValueOf);
                            }

                            @Override // X.C575070MaE, X.InterfaceC1709500uTh
                            public final boolean LJIL() {
                                ShareWebContent shareWebContent;
                                if (!super.LJIL()) {
                                    BaseContent baseContent2 = this.LJIIIZ;
                                    if (!(baseContent2 instanceof ShareWebContent) || (shareWebContent = (ShareWebContent) baseContent2) == null || !shareWebContent.isDisableRecall()) {
                                        return false;
                                    }
                                }
                                return true;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context, message, baseContent, z);
                                this.LJIIIZ = baseContent;
                                Intrinsics.checkNotNull(context);
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void r2(SplitDataEx v, int v2, List v3) throws JSONException, Resources.NotFoundException {
                        /*
                            Method dump skipped, instructions count: 1359
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0MLD.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
                    }
                };
            }
        };
        abstractC1704780uM5228.LIZJ(false);
        linkedHashMap3.put(numValueOf238, abstractC1704780uM5228);
        linkedHashMap2.put(Integer.valueOf(iLIZ119), "ShareWebData");
        linkedHashMap2.put(Integer.valueOf(i119), "ShareWebData");
        int iLIZ120 = LIZ();
        int i120 = iLIZ120 + 1;
        linkedHashMap.put(C0MTZ.class, new Pair(Integer.valueOf(iLIZ120), Integer.valueOf(i120)));
        Integer numValueOf239 = Integer.valueOf(iLIZ120);
        AbstractC1704780uM5<C574030MWo> abstractC1704780uM5229 = new AbstractC1704780uM5<C574030MWo>() { // from class: X.0Mf8
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1cfc;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9990);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574030MWo(itemView);
            }
        };
        abstractC1704780uM5229.LIZJ(true);
        linkedHashMap3.put(numValueOf239, abstractC1704780uM5229);
        Integer numValueOf240 = Integer.valueOf(i120);
        AbstractC1704780uM5<C574030MWo> abstractC1704780uM5230 = new AbstractC1704780uM5<C574030MWo>() { // from class: X.0Mf8
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1cfc;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(9990);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C574030MWo(itemView);
            }
        };
        abstractC1704780uM5230.LIZJ(false);
        linkedHashMap3.put(numValueOf240, abstractC1704780uM5230);
        linkedHashMap2.put(Integer.valueOf(iLIZ120), "WelcomeWordsCardData");
        linkedHashMap2.put(Integer.valueOf(i120), "WelcomeWordsCardData");
        int iLIZ121 = LIZ();
        int i121 = iLIZ121 + 1;
        linkedHashMap.put(C573150MTe.class, new Pair(Integer.valueOf(iLIZ121), Integer.valueOf(i121)));
        Integer numValueOf241 = Integer.valueOf(iLIZ121);
        AbstractC1704780uM5<C571940MOn> abstractC1704780uM5231 = new AbstractC1704780uM5<C571940MOn>() { // from class: X.0Mg4
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19db;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571940MOn(itemView) { // from class: X.0MOo
                    public DmtTextView T4;
                    public LinearLayout U4;
                    public LinearLayout V4;
                    public View W4;
                    public final C1722340uoP X4;

                    @Override // X.C571940MOn, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3bd_res_0x7f0abe91);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.T4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3bc_res_0x7f0abe90);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.U4 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.V4 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_q_res_0x7f0ac44e);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.W4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        LinearLayout linearLayout = this.U4;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvStoryReplyContainer");
                            linearLayout = null;
                        }
                        this.X4 = new C1722340uoP(this.S4, itemView, linearLayout);
                    }

                    @Override // X.C571940MOn, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        int i122;
                        int i123;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        LinearLayout linearLayout = this.V4;
                        DmtTextView dmtTextView = null;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("msgBubbleBgContainer");
                            linearLayout = null;
                        }
                        linearLayout.setBackgroundResource(c0mysLIZ.LIZ);
                        if (this.u2) {
                            LinearLayout linearLayout2 = this.U4;
                            if (linearLayout2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStoryReplyContainer");
                                linearLayout2 = null;
                            }
                            linearLayout2.setBackground(this.X4);
                        } else {
                            LinearLayout linearLayout3 = this.U4;
                            if (linearLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStoryReplyContainer");
                                linearLayout3 = null;
                            }
                            linearLayout3.setBackgroundResource(c0mysLIZ.LIZ);
                        }
                        DmtTextView dmtTextView2 = this.N4;
                        Context context = dmtTextView2.getContext();
                        if (msg.isRecalled()) {
                            i122 = c0mysLIZ.LJFF;
                        } else {
                            i122 = c0mysLIZ.LIZLLL;
                        }
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i122));
                        DmtTextView dmtTextView3 = this.T4;
                        if (dmtTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                        } else {
                            dmtTextView = dmtTextView3;
                        }
                        Context context2 = this.N4.getContext();
                        if (msg.isRecalled()) {
                            i123 = c0mysLIZ.LJFF;
                        } else {
                            i123 = c0mysLIZ.LIZLLL;
                        }
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i123));
                    }

                    @Override // X.C571940MOn, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i122, List list) {
                        o4((C573150MTe) splitDataEx, i122, list);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C571940MOn
                    public final void o4(C573150MTe item, int i122, List<Object> payloads) {
                        LinearLayout linearLayout;
                        LinearLayout linearLayout2;
                        int i123;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.o4(item, i122, payloads);
                        StoryReplyContent storyReplyContent = (StoryReplyContent) item.LIZIZ;
                        LinearLayout linearLayout3 = null;
                        if (storyReplyContent != null) {
                            if (!TextUtils.isEmpty(storyReplyContent.getStoryReplyText())) {
                                DmtTextView dmtTextView = this.T4;
                                if (dmtTextView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                                    dmtTextView = null;
                                }
                                dmtTextView.setText(storyReplyContent.getStoryReplyText());
                                DmtTextView dmtTextView2 = this.T4;
                                if (dmtTextView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                                    dmtTextView2 = null;
                                }
                                dmtTextView2.setVisibility(4);
                            } else {
                                DmtTextView dmtTextView3 = this.T4;
                                if (dmtTextView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                                    dmtTextView3 = null;
                                }
                                dmtTextView3.setVisibility(8);
                            }
                            C1702090uHk.LIZLLL(l3(), Z2());
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_q_res_0x7f0ac44e);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_r_res_0x7f0ac44f);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qr9);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qr__res_0x7f0a6f34);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof LinearLayout) {
                            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        } else {
                            linearLayout = null;
                        }
                        int i124 = 8388613;
                        if (linearLayout != null) {
                            if (this.g2) {
                                i123 = 8388613;
                            } else {
                                i123 = 8388611;
                            }
                            linearLayout.setGravity(i123);
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof LinearLayout) && (linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
                            if (!this.g2) {
                                i124 = 8388611;
                            }
                            linearLayout2.setGravity(i124);
                        }
                        if (this.g2) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                            }
                        } else {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            }
                        }
                        LinearLayout linearLayout4 = this.V4;
                        if (linearLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("msgBubbleBgContainer");
                        } else {
                            linearLayout3 = linearLayout4;
                        }
                        linearLayout3.setVisibility(8);
                    }
                };
            }
        };
        abstractC1704780uM5231.LIZJ(true);
        linkedHashMap3.put(numValueOf241, abstractC1704780uM5231);
        Integer numValueOf242 = Integer.valueOf(i121);
        AbstractC1704780uM5<C571940MOn> abstractC1704780uM5232 = new AbstractC1704780uM5<C571940MOn>() { // from class: X.0Mg4
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19db;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C571940MOn(itemView) { // from class: X.0MOo
                    public DmtTextView T4;
                    public LinearLayout U4;
                    public LinearLayout V4;
                    public View W4;
                    public final C1722340uoP X4;

                    @Override // X.C571940MOn, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void s3() {
                        super.s3();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3bd_res_0x7f0abe91);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.T4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3bc_res_0x7f0abe90);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.U4 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.V4 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_q_res_0x7f0ac44e);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.W4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        LinearLayout linearLayout = this.U4;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvStoryReplyContainer");
                            linearLayout = null;
                        }
                        this.X4 = new C1722340uoP(this.S4, itemView, linearLayout);
                    }

                    @Override // X.C571940MOn, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final void i4(Message msg) {
                        int i122;
                        int i123;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.i4(msg);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
                        LinearLayout linearLayout = this.V4;
                        DmtTextView dmtTextView = null;
                        if (linearLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("msgBubbleBgContainer");
                            linearLayout = null;
                        }
                        linearLayout.setBackgroundResource(c0mysLIZ.LIZ);
                        if (this.u2) {
                            LinearLayout linearLayout2 = this.U4;
                            if (linearLayout2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStoryReplyContainer");
                                linearLayout2 = null;
                            }
                            linearLayout2.setBackground(this.X4);
                        } else {
                            LinearLayout linearLayout3 = this.U4;
                            if (linearLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvStoryReplyContainer");
                                linearLayout3 = null;
                            }
                            linearLayout3.setBackgroundResource(c0mysLIZ.LIZ);
                        }
                        DmtTextView dmtTextView2 = this.N4;
                        Context context = dmtTextView2.getContext();
                        if (msg.isRecalled()) {
                            i122 = c0mysLIZ.LJFF;
                        } else {
                            i122 = c0mysLIZ.LIZLLL;
                        }
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i122));
                        DmtTextView dmtTextView3 = this.T4;
                        if (dmtTextView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                        } else {
                            dmtTextView = dmtTextView3;
                        }
                        Context context2 = this.N4.getContext();
                        if (msg.isRecalled()) {
                            i123 = c0mysLIZ.LJFF;
                        } else {
                            i123 = c0mysLIZ.LIZLLL;
                        }
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i123));
                    }

                    @Override // X.C571940MOn, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
                    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i122, List list) {
                        o4((C573150MTe) splitDataEx, i122, list);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C571940MOn
                    public final void o4(C573150MTe item, int i122, List<Object> payloads) {
                        LinearLayout linearLayout;
                        LinearLayout linearLayout2;
                        int i123;
                        Intrinsics.checkNotNullParameter(item, "item");
                        Intrinsics.checkNotNullParameter(payloads, "payloads");
                        super.o4(item, i122, payloads);
                        StoryReplyContent storyReplyContent = (StoryReplyContent) item.LIZIZ;
                        LinearLayout linearLayout3 = null;
                        if (storyReplyContent != null) {
                            if (!TextUtils.isEmpty(storyReplyContent.getStoryReplyText())) {
                                DmtTextView dmtTextView = this.T4;
                                if (dmtTextView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                                    dmtTextView = null;
                                }
                                dmtTextView.setText(storyReplyContent.getStoryReplyText());
                                DmtTextView dmtTextView2 = this.T4;
                                if (dmtTextView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                                    dmtTextView2 = null;
                                }
                                dmtTextView2.setVisibility(4);
                            } else {
                                DmtTextView dmtTextView3 = this.T4;
                                if (dmtTextView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mStoryReplyStatusText");
                                    dmtTextView3 = null;
                                }
                                dmtTextView3.setVisibility(8);
                            }
                            C1702090uHk.LIZLLL(l3(), Z2());
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_q_res_0x7f0ac44e);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_r_res_0x7f0ac44f);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qr9);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qr__res_0x7f0a6f34);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof LinearLayout) {
                            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        } else {
                            linearLayout = null;
                        }
                        int i124 = 8388613;
                        if (linearLayout != null) {
                            if (this.g2) {
                                i123 = 8388613;
                            } else {
                                i123 = 8388611;
                            }
                            linearLayout.setGravity(i123);
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof LinearLayout) && (linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4) != null) {
                            if (!this.g2) {
                                i124 = 8388611;
                            }
                            linearLayout2.setGravity(i124);
                        }
                        if (this.g2) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                            }
                        } else {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            }
                        }
                        LinearLayout linearLayout4 = this.V4;
                        if (linearLayout4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("msgBubbleBgContainer");
                        } else {
                            linearLayout3 = linearLayout4;
                        }
                        linearLayout3.setVisibility(8);
                    }
                };
            }
        };
        abstractC1704780uM5232.LIZJ(false);
        linkedHashMap3.put(numValueOf242, abstractC1704780uM5232);
        linkedHashMap2.put(Integer.valueOf(iLIZ121), "FriendStoryReplyData");
        linkedHashMap2.put(Integer.valueOf(i121), "FriendStoryReplyData");
        int iLIZ122 = LIZ();
        int i122 = iLIZ122 + 1;
        linkedHashMap.put(C573130MTc.class, new Pair(Integer.valueOf(iLIZ122), Integer.valueOf(i122)));
        Integer numValueOf243 = Integer.valueOf(iLIZ122);
        AbstractC1704780uM5<C569550MFi> abstractC1704780uM5233 = new AbstractC1704780uM5<C569550MFi>() { // from class: X.0Mep
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(35);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedEnvelopeHolder<C573130MTc>(itemView) { // from class: X.0MFi
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5233.LIZJ(true);
        linkedHashMap3.put(numValueOf243, abstractC1704780uM5233);
        Integer numValueOf244 = Integer.valueOf(i122);
        AbstractC1704780uM5<C569550MFi> abstractC1704780uM5234 = new AbstractC1704780uM5<C569550MFi>() { // from class: X.0Mep
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(35);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedEnvelopeHolder<C573130MTc>(itemView) { // from class: X.0MFi
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5234.LIZJ(false);
        linkedHashMap3.put(numValueOf244, abstractC1704780uM5234);
        linkedHashMap2.put(Integer.valueOf(iLIZ122), "CommonRedEnvelopeData");
        linkedHashMap2.put(Integer.valueOf(i122), "CommonRedEnvelopeData");
        int iLIZ123 = LIZ();
        int i123 = iLIZ123 + 1;
        linkedHashMap.put(C573160MTf.class, new Pair(Integer.valueOf(iLIZ123), Integer.valueOf(i123)));
        Integer numValueOf245 = Integer.valueOf(iLIZ123);
        AbstractC1704780uM5<C569560MFj> abstractC1704780uM5235 = new AbstractC1704780uM5<C569560MFj>() { // from class: X.0Mes
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(38);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedEnvelopeHolder<C573160MTf>(itemView) { // from class: X.0MFj
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5235.LIZJ(true);
        linkedHashMap3.put(numValueOf245, abstractC1704780uM5235);
        Integer numValueOf246 = Integer.valueOf(i123);
        AbstractC1704780uM5<C569560MFj> abstractC1704780uM5236 = new AbstractC1704780uM5<C569560MFj>() { // from class: X.0Mes
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(38);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedEnvelopeHolder<C573160MTf>(itemView) { // from class: X.0MFj
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5236.LIZJ(false);
        linkedHashMap3.put(numValueOf246, abstractC1704780uM5236);
        linkedHashMap2.put(Integer.valueOf(iLIZ123), "VideoNewYearRedEnvelopeData");
        linkedHashMap2.put(Integer.valueOf(i123), "VideoNewYearRedEnvelopeData");
        int iLIZ124 = LIZ();
        int i124 = iLIZ124 + 1;
        linkedHashMap.put(C573140MTd.class, new Pair(Integer.valueOf(iLIZ124), Integer.valueOf(i124)));
        Integer numValueOf247 = Integer.valueOf(iLIZ124);
        AbstractC1704780uM5<C569570MFk> abstractC1704780uM5237 = new AbstractC1704780uM5<C569570MFk>() { // from class: X.0Mer
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(36);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedEnvelopeHolder<C573140MTd>(itemView) { // from class: X.0MFk
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5237.LIZJ(true);
        linkedHashMap3.put(numValueOf247, abstractC1704780uM5237);
        Integer numValueOf248 = Integer.valueOf(i124);
        AbstractC1704780uM5<C569570MFk> abstractC1704780uM5238 = new AbstractC1704780uM5<C569570MFk>() { // from class: X.0Mer
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(36);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedEnvelopeHolder<C573140MTd>(itemView) { // from class: X.0MFk
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5238.LIZJ(false);
        linkedHashMap3.put(numValueOf248, abstractC1704780uM5238);
        linkedHashMap2.put(Integer.valueOf(iLIZ124), "VideoRedEnvelopeData");
        linkedHashMap2.put(Integer.valueOf(i124), "VideoRedEnvelopeData");
        int iLIZ125 = LIZ();
        int i125 = iLIZ125 + 1;
        linkedHashMap.put(C574610MYu.class, new Pair(Integer.valueOf(iLIZ125), Integer.valueOf(i125)));
        Integer numValueOf249 = Integer.valueOf(iLIZ125);
        AbstractC1704780uM5<XPlanCardViewHolder> abstractC1704780uM5239 = new AbstractC1704780uM5<XPlanCardViewHolder>() { // from class: X.0Met
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(LivePhotoEditExperiments.DEFAULT);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new XPlanCardViewHolder(itemView);
            }
        };
        abstractC1704780uM5239.LIZJ(true);
        linkedHashMap3.put(numValueOf249, abstractC1704780uM5239);
        Integer numValueOf250 = Integer.valueOf(i125);
        AbstractC1704780uM5<XPlanCardViewHolder> abstractC1704780uM5240 = new AbstractC1704780uM5<XPlanCardViewHolder>() { // from class: X.0Met
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19c4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(LivePhotoEditExperiments.DEFAULT);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new XPlanCardViewHolder(itemView);
            }
        };
        abstractC1704780uM5240.LIZJ(false);
        linkedHashMap3.put(numValueOf250, abstractC1704780uM5240);
        linkedHashMap2.put(Integer.valueOf(iLIZ125), "XPlanCardData");
        linkedHashMap2.put(Integer.valueOf(i125), "XPlanCardData");
        int iLIZ126 = LIZ();
        int i126 = iLIZ126 + 1;
        linkedHashMap.put(C573640MVb.class, new Pair(Integer.valueOf(iLIZ126), Integer.valueOf(i126)));
        Integer numValueOf251 = Integer.valueOf(iLIZ126);
        AbstractC1704780uM5<C581630Mko> abstractC1704780uM5241 = new AbstractC1704780uM5<C581630Mko>() { // from class: X.0Mg6
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(503);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C581630Mko(itemView);
            }
        };
        abstractC1704780uM5241.LIZJ(true);
        linkedHashMap3.put(numValueOf251, abstractC1704780uM5241);
        Integer numValueOf252 = Integer.valueOf(i126);
        AbstractC1704780uM5<C581630Mko> abstractC1704780uM5242 = new AbstractC1704780uM5<C581630Mko>() { // from class: X.0Mg6
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f4;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(503);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C581630Mko(itemView);
            }
        };
        abstractC1704780uM5242.LIZJ(false);
        linkedHashMap3.put(numValueOf252, abstractC1704780uM5242);
        linkedHashMap2.put(Integer.valueOf(iLIZ126), "XPlanHandData");
        linkedHashMap2.put(Integer.valueOf(i126), "XPlanHandData");
        int iLIZ127 = LIZ();
        int i127 = iLIZ127 + 1;
        linkedHashMap.put(C0MU1.class, new Pair(Integer.valueOf(iLIZ127), Integer.valueOf(i127)));
        Integer numValueOf253 = Integer.valueOf(iLIZ127);
        AbstractC1704780uM5<XPlanOeRecallViewHolder> abstractC1704780uM5243 = new AbstractC1704780uM5<XPlanOeRecallViewHolder>() { // from class: X.0Mg3
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new XPlanOeRecallViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 436));
            }
        };
        abstractC1704780uM5243.LIZJ(true);
        linkedHashMap3.put(numValueOf253, abstractC1704780uM5243);
        Integer numValueOf254 = Integer.valueOf(i127);
        AbstractC1704780uM5<XPlanOeRecallViewHolder> abstractC1704780uM5244 = new AbstractC1704780uM5<XPlanOeRecallViewHolder>() { // from class: X.0Mg3
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new XPlanOeRecallViewHolder(itemView, new ALambdaS844S0100000_13(itemView, 436));
            }
        };
        abstractC1704780uM5244.LIZJ(false);
        linkedHashMap3.put(numValueOf254, abstractC1704780uM5244);
        linkedHashMap2.put(Integer.valueOf(iLIZ127), "XPlanOeRecallData");
        linkedHashMap2.put(Integer.valueOf(i127), "XPlanOeRecallData");
        int iLIZ128 = LIZ();
        int i128 = iLIZ128 + 1;
        linkedHashMap.put(C574600MYt.class, new Pair(Integer.valueOf(iLIZ128), Integer.valueOf(i128)));
        Integer numValueOf255 = Integer.valueOf(iLIZ128);
        AbstractC1704780uM5<C0MGN> abstractC1704780uM5245 = new AbstractC1704780uM5<C0MGN>() { // from class: X.0Meq
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19fa;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(509);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MGN(itemView);
            }
        };
        abstractC1704780uM5245.LIZJ(true);
        linkedHashMap3.put(numValueOf255, abstractC1704780uM5245);
        Integer numValueOf256 = Integer.valueOf(i128);
        AbstractC1704780uM5<C0MGN> abstractC1704780uM5246 = new AbstractC1704780uM5<C0MGN>() { // from class: X.0Meq
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19fa;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(509);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C0MGN(itemView);
            }
        };
        abstractC1704780uM5246.LIZJ(false);
        linkedHashMap3.put(numValueOf256, abstractC1704780uM5246);
        linkedHashMap2.put(Integer.valueOf(iLIZ128), "XPlanOeData");
        linkedHashMap2.put(Integer.valueOf(i128), "XPlanOeData");
        ServiceManager.get();
        Set<IViewTypeCollect> setCom_ss_android_ugc_aweme_split_mv_lib_IViewTypeCollect = MonsterSingleTon.com_ss_android_ugc_aweme_split_mv_lib_IViewTypeCollect(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_split_mv_lib_IViewTypeCollect, "getServices(...)");
        for (IViewTypeCollect iViewTypeCollect : setCom_ss_android_ugc_aweme_split_mv_lib_IViewTypeCollect) {
            LIZ.putAll(iViewTypeCollect.LIZ());
            LIZIZ.putAll(iViewTypeCollect.LIZIZ());
            LIZJ.putAll(iViewTypeCollect.LIZJ());
        }
    }

    public static int LIZ() {
        int i = C795202wt.LIZ + 2;
        C795202wt.LIZ = i;
        return i;
    }
}
