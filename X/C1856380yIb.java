package X;

import Y.ACListenerS6S0300000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatTaskSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0yIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856380yIb extends AbstractC1856390yIc {
    public final View LJIIIIZZ;
    public final InterfaceC2215908fS LJIIIZ;
    public Boolean LJIIJ;
    public C1856410yIe LJIIJJI;
    public final RunnableC2216008fT LJIIL;

    @Override // X.AbstractC1856390yIc, X.C1D9E
    public final void LIZ() {
        TimonTransmit.android_view_View_removeCallbacks(this.LJIIIIZZ, this.LJIIL);
    }

    @Override // X.C1D9E
    public final Map<String, String> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C098S.LIZIZ(this.LJIIJ)) {
            linkedHashMap.put("is_online", ProfileManager.VERSION);
        }
        linkedHashMap.put("button_style", "share_to_top1");
        Map mapLIZIZ = C1856400yId.LIZIZ(this.LJIIJJI);
        if (mapLIZIZ != null) {
            linkedHashMap.putAll(mapLIZIZ);
        }
        return linkedHashMap;
    }

    @Override // X.C1D9E
    public final void initView() {
        View viewInflate;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.x55);
        if (C08XK.LIZIZ()) {
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d17ed);
                viewInflate = viewStub.inflate();
            }
            viewInflate = null;
        } else if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        this.LJFF = viewInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.08fT] */
    public C1856380yIb(View mLayout, InterfaceC2215908fS btnAbility) {
        super(mLayout, btnAbility);
        Intrinsics.checkNotNullParameter(mLayout, "mLayout");
        Intrinsics.checkNotNullParameter(btnAbility, "btnAbility");
        this.LJIIIIZZ = mLayout;
        this.LJIIIZ = btnAbility;
        this.LJIIL = new Runnable() { // from class: X.08fT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.a.LJFF;
                if (view != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(FunctoolsKt.LIZJ(8));
                    view.setBackground(gradientDrawable);
                    ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(C579310Mh4.LIZIZ(R.color.__res_0x7f060078)), Integer.valueOf(C579310Mh4.LIZIZ(R.color.__res_0x7f060156)));
                    valueAnimatorOfObject.setDuration(300L);
                    valueAnimatorOfObject.addUpdateListener(new AUListenerS192S0100000_4(gradientDrawable, 204));
                    valueAnimatorOfObject.start();
                }
            }
        };
    }

    @Override // X.AbstractC1856390yIc, X.C1D9E
    public final void LIZJ(VideoItemParams videoItemParams, List data) {
        Aweme aweme;
        Aweme aweme2;
        ImageView imageView;
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZJ(videoItemParams, data);
        FastShareTarget fastShareTarget = (FastShareTarget) CollectionsKt___CollectionsKt.getOrNull(data, 0);
        if (fastShareTarget == null) {
            return;
        }
        IMContact iMContact = fastShareTarget.LIZ;
        this.LJIIJJI = C1856400yId.LIZ(data);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.tv_name);
        if (textView != null) {
            textView.setVisibility(0);
            String strLJIIL = C1729700v0H.LJIIL(iMContact);
            if (!IMFeedShareGuideBarExperiment.LIZIZ().LJI()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('@');
                sb.append(strLJIIL);
                strLJIIL = StringBuilderCache.release(sb);
                textView.setMaxEms(8);
            }
            textView.setText(strLJIIL);
        }
        AvatarImageView avatarImageView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.mll);
        if (avatarImageView != null) {
            if (IMFeedShareGuideBarExperiment.LIZIZ().LJI()) {
                avatarImageView.setVisibility(0);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.avatar_container);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                LIZLLL(iMContact, avatarImageView);
                if (IMFeedShareGuideBarExperiment.LIZIZ().LJFF()) {
                    Intrinsics.checkNotNullParameter(iMContact, "<this>");
                    if ((!(iMContact instanceof IMConversation) || (iMConversation = (IMConversation) iMContact) == null || IMEnum.ConversationType.GROUP_CHAT != iMConversation.getConversationType()) && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.ntz)) != null) {
                        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
                        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLIZIZ = C396430FZm.LIZ().LIZIZ(imageView, UserActiveFetchScene.SHARE_PULL, videoItemParams.feedItemFragment);
                        if (activeStatusViewHolderHolderLIZIZ != null) {
                            activeStatusViewHolderHolderLIZIZ.LIZ(iMContact, new InterfaceC781030Ude() { // from class: X.0yIf
                                @Override // X.InterfaceC781030Ude
                                public final void LIZ(Pair<Boolean, String> pair) {
                                    this.LIZ.LJIIJ = pair.getFirst();
                                }
                            });
                        }
                    }
                }
            } else {
                avatarImageView.setVisibility(8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.avatar_container);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
            }
        }
        C1744080vNT.LIZJ(this.LJIIIIZZ, C1748520vUd.LIZLLL(iMContact));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIIZZ, new ACListenerS6S0300000_4(videoItemParams, this, fastShareTarget, 83));
        if (IMFeedShareGuideBarExperiment.LIZIZ().LIZIZ()) {
            TimonTransmit.android_view_View_postDelayed(this.LJIIIIZZ, this.LJIIL, PageSessionHandleDelay.DEFAULT);
        }
        if (IncentiveChatEntranceSetting.LIZIZ()) {
            Boolean boolLIZIZ = fastShareTarget.LIZIZ();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                if (Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LIZJ(), bool)) {
                    View view = this.LJFF;
                    if (view != null) {
                        view.setBackgroundResource(R.drawable.im_bg_feed_share_guide_bottom_bar_single_incentive);
                    }
                    ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.x3h);
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                } else {
                    View view2 = this.LJFF;
                    if (view2 != null) {
                        view2.setBackgroundResource(R.drawable.im_bg_feed_share_guide_bottom_bar_single);
                    }
                    ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.x3h);
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                }
            } else {
                View view3 = this.LJFF;
                if (view3 != null) {
                    view3.setBackgroundResource(R.drawable.im_bg_feed_share_guide_bottom_bar_single);
                }
                ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.x3h);
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
            }
        }
        if (IncentiveChatTaskSetting.LIZ() && Intrinsics.areEqual(fastShareTarget.LIZIZ(), Boolean.TRUE) && C1855070yGU.LIZIZ.LJ().LJII(fastShareTarget.LIZ) && (((aweme = videoItemParams.getAweme()) != null && aweme.getIncentiveItemType() == 1) || ((aweme2 = videoItemParams.getAweme()) != null && aweme2.getIncentiveItemType() == 0))) {
            C1349430l6w c1349430l6w = C1349430l6w.LIZ;
            Aweme aweme3 = videoItemParams.getAweme();
            c1349430l6w.getClass();
            if (C1349430l6w.LIZ(aweme3)) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.x3h);
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(0);
                    AppImageUri appImageUriLIZ = fastShareTarget.LIZ();
                    if (appImageUriLIZ == null) {
                        appImageUriLIZ = AppImageUri.parse(R.drawable.im_ic_incentive_red_packet_active_share_pannel);
                    }
                    simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    ImFrescoHelper.LJJIIZ(simpleDraweeView, appImageUriLIZ, "BaseFeedImShareGuidePresenter");
                    return;
                }
                return;
            }
        }
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIIZZ, R.id.x3h);
        if (simpleDraweeView2 == null) {
            return;
        }
        simpleDraweeView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        simpleDraweeView2.setActualImageResource(R.drawable.im_ic_top_share_feed_icon);
    }
}
