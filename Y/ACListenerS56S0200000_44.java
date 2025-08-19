package Y;

import X.AbstractC21421318lc;
import X.C0XNL;
import X.C0YUB;
import X.C146D;
import X.C1553830qQc;
import X.C1554350qRS;
import X.C1673220tXB;
import X.C1673720tXz;
import X.C1673830tYA;
import X.C1678560tfn;
import X.C19592211eH;
import X.C196H;
import X.C196I;
import X.C196Y;
import X.C19I4;
import X.C19I5;
import X.C19I8;
import X.C19IA;
import X.C19IJ;
import X.C19IM;
import X.C19U2;
import X.C19UQ;
import X.C21394218hF;
import X.C21400218iD;
import X.C21493618xH;
import X.C21494318xO;
import X.C21503518ys;
import X.C21505818zF;
import X.C21568619Mj;
import X.C21569919Mw;
import X.C21587819Tt;
import X.C21588019Tv;
import X.C21588119Tw;
import X.C21615119bm;
import X.C564400Ly7;
import X.C835860Wjt;
import X.C877410YNk;
import X.C877950YPm;
import X.C930390aD4;
import X.C951690alQ;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1659530tB6;
import X.InterfaceC21569119Mo;
import X.InterfaceC2209508eQ;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.mannor.component.nativebutton.MannorNativeButtonView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.IBottomSheetWebPageService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.detail_page_panel.impl.DetailPagePanelFragmentV2;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.playable.MaskModel;
import com.ss.android.ugc.aweme.feed.model.playable.RewardInfoModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView;
import com.ss.android.ugc.aweme.playable.feed.settings.FeedPlayableTransformBarClickSwitch;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableDownloadBarView;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableTransformBarView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sandbox.activity.BaseScanAuthActivity;
import com.ss.android.ugc.aweme.sandbox.dialog.BaseAuthRemindDialog;
import com.ss.android.ugc.aweme.sandbox.dialog.RemindLoginDialog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ACListenerS56S0200000_44 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
        }
    }

    public static final void onClick$10(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ((MicroAppVideoCardView) aCListenerS56S0200000_44.l0).D1((Aweme) aCListenerS56S0200000_44.l1);
    }

    public static final void onClick$9(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ((MicroAppVideoCardView) aCListenerS56S0200000_44.l0).D1((Aweme) aCListenerS56S0200000_44.l1);
    }

    public static final void onClick$0(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$0(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$1(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$1(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$11(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$9(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$2(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$2(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$3(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$3(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$4(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$4(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$5(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$5(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$6(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$6(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$7(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$7(aCListenerS56S0200000_44, view);
        }
    }

    public static final void onClick$8(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS56S0200000_44, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS56S0200000_44.class.getName());
            LIZ$8(aCListenerS56S0200000_44, view);
        }
    }

    public static void LIZ$0(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        String simpleName;
        if (!C564400Ly7.LIZ((View) aCListenerS56S0200000_44.l0)) {
            C21493618xH c21493618xH = new C21493618xH();
            c21493618xH.LIZ(((MannorNativeButtonView) aCListenerS56S0200000_44.l1).LIZ.LJIILL.LIZIZ);
            c21493618xH.LIZLLL("1275", new JSONObject(), new C21494318xO());
            C21503518ys c21503518ys = C21503518ys.LIZ;
            MannorNativeButtonView mannorNativeButtonView = (MannorNativeButtonView) aCListenerS56S0200000_44.l1;
            C21505818zF c21505818zF = mannorNativeButtonView.LIZ;
            View view2 = mannorNativeButtonView.LIZLLL;
            String str = mannorNativeButtonView.LIZJ;
            JSONObject jSONObject = new JSONObject();
            c21503518ys.getClass();
            C21503518ys.LIZJ(c21505818zF, view2, str, "default", "click", jSONObject);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.man1.com3.nativebutton.MannorNativeButtonView$onViewInitializeInner$$inlined$setDebounceClickListener$1", "com_ss_android_mannor_component_nativebutton_MannorNativeButtonView$onViewInitializeInner$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        String simpleName;
        RewardInfoModel rewardInfo;
        Integer rewardType;
        MaskModel maskModel = (MaskModel) aCListenerS56S0200000_44.l0;
        if (maskModel != null && (rewardInfo = maskModel.getRewardInfo()) != null && (rewardType = rewardInfo.getRewardType()) != null) {
            rewardType.intValue();
            PlayableDownloadBarView downloadBar = ((PlayableMaskView) aCListenerS56S0200000_44.l1).getDownloadBar();
            if (downloadBar != null && downloadBar.getDownloadStatus() == 0) {
                Context context = ((PlayableMaskView) aCListenerS56S0200000_44.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C835860Wjt.LJFF("领取成功", context);
                ObjectAnimator objectAnimator = ((PlayableMaskView) aCListenerS56S0200000_44.l1).H0;
                if (objectAnimator != null) {
                    objectAnimator.end();
                }
                View bubbleView = ((PlayableMaskView) aCListenerS56S0200000_44.l1).getBubbleView();
                if (bubbleView != null) {
                    AnimationSet animationSetLIZIZ = C19IJ.LIZIZ();
                    final PlayableMaskView playableMaskView = (PlayableMaskView) aCListenerS56S0200000_44.l1;
                    animationSetLIZIZ.setAnimationListener(new Animation.AnimationListener() { // from class: X.19II
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            View bubbleView2 = playableMaskView.getBubbleView();
                            if (bubbleView2 != null) {
                                bubbleView2.clearAnimation();
                            }
                            View bubbleView3 = playableMaskView.getBubbleView();
                            if (bubbleView3 != null) {
                                bubbleView3.setVisibility(8);
                            }
                        }
                    });
                    bubbleView.startAnimation(animationSetLIZIZ);
                }
                ((PlayableMaskView) aCListenerS56S0200000_44.l1).T1();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableMaskView$setDownloadButton$2", "com_ss_android_ugc_aweme_playable_feed_view_PlayableMaskView$setDownloadButton$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        String simpleName;
        AwemeRawAd awemeRawAd = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AwemeRawAd awemeRawAd2 = (AwemeRawAd) aCListenerS56S0200000_44.l1;
            if (awemeRawAd2.pricingType == 2 && Intrinsics.areEqual("web", awemeRawAd2.getType()) && FeedPlayableTransformBarClickSwitch.LIZ()) {
                ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).D1((AwemeRawAd) aCListenerS56S0200000_44.l1, MiPushMessage.KEY_TITLE);
            } else {
                boolean z2 = C19IA.LIZ;
                C19IA.LJIILIIL = MiPushMessage.KEY_TITLE;
                C19I4.LIZ.LIZIZ("otherclick");
            }
        } else {
            AwemeRawAd awemeRawAd3 = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
            if (awemeRawAd3 != null && awemeRawAd3.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i)) != null) {
                c19i5LIZJ.LJIILIIL = MiPushMessage.KEY_TITLE;
                c19i5LIZJ.LJI("otherclick");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableTransformBarView$setAppDescriptionTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableTransformBarView$setAppDescriptionTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        String simpleName;
        AwemeRawAd awemeRawAd = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AwemeRawAd awemeRawAd2 = (AwemeRawAd) aCListenerS56S0200000_44.l1;
            if (awemeRawAd2.pricingType == 2 && Intrinsics.areEqual("web", awemeRawAd2.getType()) && FeedPlayableTransformBarClickSwitch.LIZ()) {
                ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).D1((AwemeRawAd) aCListenerS56S0200000_44.l1, UGCMonitor.TYPE_PHOTO);
            } else {
                boolean z2 = C19IA.LIZ;
                C19IA.LJIILIIL = UGCMonitor.TYPE_PHOTO;
                C19I4.LIZ.LIZIZ("otherclick");
            }
        } else {
            AwemeRawAd awemeRawAd3 = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
            if (awemeRawAd3 != null && awemeRawAd3.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i)) != null) {
                c19i5LIZJ.LJIILIIL = UGCMonitor.TYPE_PHOTO;
                c19i5LIZJ.LJI("otherclick");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableTransformBarView$setAppIconView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableTransformBarView$setAppIconView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        String simpleName;
        AwemeRawAd awemeRawAd = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AwemeRawAd awemeRawAd2 = (AwemeRawAd) aCListenerS56S0200000_44.l1;
            if (awemeRawAd2.pricingType == 2 && Intrinsics.areEqual("web", awemeRawAd2.getType()) && FeedPlayableTransformBarClickSwitch.LIZ()) {
                ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).D1((AwemeRawAd) aCListenerS56S0200000_44.l1, "name");
            } else {
                boolean z2 = C19IA.LIZ;
                C19IA.LJIILIIL = "name";
                C19I4.LIZ.LIZIZ("otherclick");
            }
        } else {
            AwemeRawAd awemeRawAd3 = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
            if (awemeRawAd3 != null && awemeRawAd3.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i)) != null) {
                c19i5LIZJ.LJIILIIL = "name";
                c19i5LIZJ.LJI("otherclick");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableTransformBarView$setAppNameTextView$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableTransformBarView$setAppNameTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        boolean zBooleanValue;
        OnShowHeightChangeListener onShowHeightChangeListener;
        InterfaceC2209508eQ onCommentTransYStartListener;
        InterfaceC1058140dX7 onPanelTransYStartListener;
        DetailPagePanelFragmentV2 detailPagePanelFragmentV2;
        QArchLiveData<Boolean> qArchLiveData;
        Boolean value;
        IFeedViewHolder currentViewHolderP;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS56S0200000_44.l0)) {
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            Integer numValueOf = null;
            simpleName = null;
            C21588019Tv.LJIIJJI(c21588019Tv, "recommend_page", ((C21587819Tt) aCListenerS56S0200000_44.l1).LJJIZ().getAweme(), null, null, "chapter_key_point", null, 44);
            Aweme aweme = ((C21587819Tt) aCListenerS56S0200000_44.l1).LJJIZ().getAweme();
            List<C19UQ> list = ((C21587819Tt) aCListenerS56S0200000_44.l1).u;
            if (list != null) {
                numValueOf = Integer.valueOf(((ArrayList) list).size());
            }
            int panelCollapseHeight = 0;
            C21588019Tv.LJII(c21588019Tv, "recommend_page", aweme, numValueOf, 0L, false, false, false, null, null, ((C21587819Tt) aCListenerS56S0200000_44.l1).y, "rec_page_panel", null, 14728);
            C21587819Tt c21587819Tt = (C21587819Tt) aCListenerS56S0200000_44.l1;
            Aweme aweme2 = c21587819Tt.LJJIZ().getAweme();
            VideoItemParams videoItemParamsLJJIZ = c21587819Tt.LJJIZ();
            ChapterUtil.LIZJ(aweme2, "");
            videoItemParamsLJJIZ.LJJLIIIJJI(aweme2);
            InterfaceC1659530tB6 interfaceC1659530tB6 = c21587819Tt.LJJIZ().mFeedContext;
            if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
                contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class);
            } else {
                contentConsumptionViewHolderDelegate = null;
            }
            FragmentActivity fragmentActivityActivity = c21587819Tt.getQContext().activity();
            C19U2 c19u2 = ChapterListDialogFragment.Companion;
            FragmentManager supportFragmentManager = fragmentActivityActivity.getSupportFragmentManager();
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = c21587819Tt.LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.o) != null && (value = qArchLiveData.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Fragment fragment = c21587819Tt.getQContext().getFragment();
            if ((fragment instanceof DetailPagePanelFragmentV2) && (detailPagePanelFragmentV2 = (DetailPagePanelFragmentV2) fragment) != null) {
                panelCollapseHeight = detailPagePanelFragmentV2.getPanelCollapseHeight();
            }
            InterfaceC1058130dX6 onPanelHeightChangeListener = null;
            C21588119Tw c21588119Tw = new C21588119Tw(panelCollapseHeight, new ALambdaS928S0100000_44(c21587819Tt, 112), null, 1, zBooleanValue, null, new ALambdaS928S0100000_44(c21587819Tt, 113), 144);
            c21588119Tw.LJIIIZ = false;
            c21588119Tw.LJIIJ = false;
            VideoItemParams videoItemParamsLJJIZ2 = c21587819Tt.LJJIZ();
            if (contentConsumptionViewHolderDelegate != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(136));
            } else {
                onShowHeightChangeListener = null;
            }
            if (contentConsumptionViewHolderDelegate != null) {
                onCommentTransYStartListener = contentConsumptionViewHolderDelegate.getOnCommentTransYStartListener(null);
                onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(137));
                onPanelTransYStartListener = contentConsumptionViewHolderDelegate.getOnPanelTransYStartListener(null);
            } else {
                onCommentTransYStartListener = null;
                onPanelTransYStartListener = null;
            }
            c19u2.getClass();
            C19U2.LIZ(supportFragmentManager, c21588119Tw, videoItemParamsLJJIZ2, onShowHeightChangeListener, onCommentTransYStartListener, onPanelHeightChangeListener, onPanelTransYStartListener);
            c21587819Tt.x = true;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.double_column.rel6.DPPChapterInfoPresenter$onSyncBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_double_column_related_DPPChapterInfoPresenter$onSyncBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        boolean z;
        C19I5 c19i5LIZJ;
        boolean z2;
        String strValueOf;
        JSONObject jSONObjectLIZIZ;
        AwemeRawAd awemeRawAd = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z3 = C19IA.LIZ;
            C19IA.LJIILIIL = "button";
            if (C19I8.LIZ(((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i)) {
                C19I4.LJIIJ("draw_ad", "click", "playable", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ugc_event", "popup_ugc")));
            } else {
                C19I4.LIZ.LIZIZ("click");
            }
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i)) != null) {
                c19i5LIZJ.LJIILIIL = "button";
                c19i5LIZJ.LJI("click");
            }
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", ((AwemeRawAd) aCListenerS56S0200000_44.l1).getClickTrackUrlList(), ((AwemeRawAd) aCListenerS56S0200000_44.l1).getCreativeId(), ((AwemeRawAd) aCListenerS56S0200000_44.l1).getLogExtra());
        AwemeRawAd awemeRawAd3 = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
        if (awemeRawAd3 != null && awemeRawAd3.isFeedPlayable()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String simpleName = null;
        if (z2) {
            strValueOf = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19IA.LIZIZ());
        } else {
            AwemeRawAd awemeRawAd4 = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).i;
            if (awemeRawAd4 != null && awemeRawAd4.isInteractiveVideo()) {
                C19I5 c19i5LIZJ2 = C19IM.LIZJ((AwemeRawAd) aCListenerS56S0200000_44.l1);
                if (c19i5LIZJ2 != null) {
                    jSONObjectLIZIZ = c19i5LIZJ2.LIZIZ();
                } else {
                    jSONObjectLIZIZ = null;
                }
                strValueOf = String.valueOf(jSONObjectLIZIZ);
            } else {
                strValueOf = "";
            }
        }
        Intrinsics.checkNotNull(strValueOf);
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
        Context context = ((PlayableTransformBarView) aCListenerS56S0200000_44.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iAdRouterTaskFactoryServiceLJIILIIL.LJIIJJI(C1553830qQc.LIZ(((PlayableTransformBarView) aCListenerS56S0200000_44.l0).a, (AwemeRawAd) aCListenerS56S0200000_44.l1, "draw_ad", strValueOf), context).execute();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableTransformBarView$setLandPageButton$1", "com_ss_android_ugc_aweme_playable_feed_view_PlayableTransformBarView$setLandPageButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        AbstractC21421318lc abstractC21421318lc;
        AbstractC21421318lc abstractC21421318lc2;
        final C21568619Mj c21568619Mj = (C21568619Mj) aCListenerS56S0200000_44.l1;
        c21568619Mj.getClass();
        String simpleName = null;
        if (!AccountProxyService.userService().isLogin()) {
            ALog.i("ScanAuthFragment", "user not login,show login dialog");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) new RemindLoginDialog(c21568619Mj.uV()).LIZIZ.getValue());
        } else {
            BaseScanAuthActivity baseScanAuthActivityUV = c21568619Mj.uV();
            if (baseScanAuthActivityUV != null) {
                abstractC21421318lc = baseScanAuthActivityUV.e;
            } else {
                abstractC21421318lc = null;
            }
            if (abstractC21421318lc.LIZIZ() == 2) {
                ALog.d("ScanAuthFragment", "already login, bind admin");
                C21569919Mw c21569919MwLJ = C21569919Mw.LJ();
                BaseScanAuthActivity baseScanAuthActivityUV2 = c21568619Mj.uV();
                if (baseScanAuthActivityUV2 != null) {
                    abstractC21421318lc2 = baseScanAuthActivityUV2.e;
                } else {
                    abstractC21421318lc2 = null;
                }
                InterfaceC21569119Mo interfaceC21569119Mo = new InterfaceC21569119Mo() { // from class: X.19Mi
                    @Override // X.InterfaceC21569119Mo
                    public final void onSuccess() {
                        uV().a4();
                    }

                    @Override // X.InterfaceC21569119Mo
                    public final void onFail(int i, String str) {
                        uV().Z3(i);
                    }
                };
                c21569919MwLJ.getClass();
                Task.callInBackground(new ACallableS431S0100000_44(abstractC21421318lc2, 33)).continueWith(new AContinuationS321S0200000_44(interfaceC21569119Mo, abstractC21421318lc2, 6), Task.UI_THREAD_EXECUTOR);
            } else {
                ALog.d("ScanAuthFragment", "already login,show risk remind dialog");
                BaseAuthRemindDialog baseAuthRemindDialog = new BaseAuthRemindDialog(c21568619Mj.uV());
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) baseAuthRemindDialog.LIZIZ.getValue());
                AbstractC21421318lc abstractC21421318lc3 = baseAuthRemindDialog.LIZ.e;
                if (abstractC21421318lc3 != null) {
                    Task.callInBackground(new ACallableS431S0100000_44(abstractC21421318lc3, 15));
                }
            }
        }
        Task.callInBackground(new ACallableS431S0100000_44((AbstractC21421318lc) aCListenerS56S0200000_44.l0, 35));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san.fra.ScanAuthFragment$1", "com_ss_android_ugc_aweme_sandbox_fragment_ScanAuthFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) {
        boolean z;
        Aweme awemeLJJLIIIJJIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        Bundle bundleLJIILL;
        C196H c196h = (C196H) aCListenerS56S0200000_44.l0;
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(c196h.LJJLIIIJJIZ());
        if (!AdDataUtilsServiceImpl.LJJ().LIZ(c196h.LJJLIIIJJIZ()) && zLJJJLIIL) {
            z = true;
            DmtToast.makeNegativeToast(c196h.a.getContext(), R.string.__res_0x7f110287).show();
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z && (awemeLJJLIIIJJIZ = ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
            if (awemeRawAdLIZIZ.getAdStyleType() == 25 && !TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl())) {
                FeedRawAdLogServiceImpl.LJLLI().LJIJJ(((C146D) aCListenerS56S0200000_44.l1).getContext(), ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ(), "button");
                String str2 = ScreenUtils.LIZ;
                double dLIZJ = ScreenUtils.LIZJ(((C146D) aCListenerS56S0200000_44.l1).getContext()) * 0.26836581709145424d;
                C196Y c196y = C196Y.LIZIZ;
                if (c196y.LJIILL(((C146D) aCListenerS56S0200000_44.l1).getContext(), ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ()) == null) {
                    bundleLJIILL = new Bundle();
                } else {
                    bundleLJIILL = c196y.LJIILL(((C146D) aCListenerS56S0200000_44.l1).getContext(), ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ());
                    Intrinsics.checkNotNull(bundleLJIILL);
                }
                IBottomSheetWebPageService iBottomSheetWebPageServiceLIZLLL = BottomSheetWebPageServiceImpl.LIZLLL();
                int i = (int) dLIZJ;
                String webUrl = awemeRawAdLIZIZ.getWebUrl();
                if (webUrl == null) {
                    webUrl = "";
                }
                AbsBottomSheetDialogFragment absBottomSheetDialogFragmentLIZIZ = iBottomSheetWebPageServiceLIZLLL.LIZIZ(i, bundleLJIILL, webUrl);
                if (absBottomSheetDialogFragmentLIZIZ != null) {
                    Context context = ((C146D) aCListenerS56S0200000_44.l1).getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    absBottomSheetDialogFragmentLIZIZ.show(((FragmentActivity) context).getSupportFragmentManager(), "");
                    AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ()), "open_url_h5", null).LJIIIZ();
                }
            } else if (TextUtils.equals(awemeRawAdLIZIZ.getType(), "live_appoint") && ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJL()) {
                if (!AccountProxyService.userService().isLogin()) {
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                    Context context2 = ((C146D) aCListenerS56S0200000_44.l1).getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    loginParamBuilder.setActivity((Activity) context2);
                    loginParamBuilder.setEnterFrom("enter_from");
                    final C196H c196h2 = (C196H) aCListenerS56S0200000_44.l0;
                    loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.1974
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i2, int i3, Object obj) {
                            if (i2 == 1 && i3 == 1) {
                                c196h2.LJJLIIIJLJLI();
                            }
                        }
                    });
                    iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
                } else {
                    ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJLJLI();
                }
            } else if ((!((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJL() || !TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial")) && !TextUtils.equals(awemeRawAdLIZIZ.getType(), "counsel")) {
                C196I c196i = ((C196H) aCListenerS56S0200000_44.l0).C;
                if (c196i != null && c196i.LJ == 0) {
                    C0YUB c0yubLJII = C21400218iD.LJII();
                    C196I c196i2 = ((C196H) aCListenerS56S0200000_44.l0).C;
                    if (c196i2 != null) {
                        str = c196i2.LJIILIIL;
                    } else {
                        str = null;
                    }
                    ((C19592211eH) c0yubLJII).LIZIZ(awemeRawAdLIZIZ, str, "draw_ad");
                }
                AdOpenUtilsService.LIZ().LJIJI(awemeRawAdLIZIZ, awemeRawAdLIZIZ.getOpenUrl());
                AdOpenUtilsService.LIZ().LJIIIIZZ(((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ(), ((C146D) aCListenerS56S0200000_44.l1).getEventType());
                BaseAdFeedComponent baseAdFeedComponentLJI = ((C146D) aCListenerS56S0200000_44.l1).LJI(AdFeedComponentEnum.SummerCharge);
                if (baseAdFeedComponentLJI instanceof C21394218hF) {
                    View rootView = ((C146D) aCListenerS56S0200000_44.l1).getRootView();
                    Aweme awemeLJJLIIIJJIZ2 = ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                    baseAdFeedComponentLJI.getClass();
                    C21394218hF.LJJLIIIJJIZ(rootView, awemeLJJLIIIJJIZ2);
                }
                IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                Context context3 = ((C146D) aCListenerS56S0200000_44.l1).getContext();
                Aweme awemeLJJLIIIJJIZ3 = ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                C21615119bm c21615119bmLIZLLL = ((C146D) aCListenerS56S0200000_44.l1).LIZLLL();
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(((C146D) aCListenerS56S0200000_44.l1).getRootView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                iAdOpenUtilsServiceLIZ.LJJ(context3, awemeLJJLIIIJJIZ3, c21615119bmLIZLLL, 2, btmSDK.createJumpSourceBtmToken("c70244.d06770", pageFinderVia, CommonAdUtilsKt.LJ(((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ())), ((C146D) aCListenerS56S0200000_44.l1).LJ());
            } else {
                Aweme awemeLJJLIIIJJIZ4 = ((C196H) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ4 != null) {
                    C146D c146d = (C146D) aCListenerS56S0200000_44.l1;
                    CommercializeServiceImpl.LJIIL().LJII();
                    CommercializeGlueService.LJJIFFI().LIZLLL(C1554350qRS.LIZ.LIZ(awemeLJJLIIIJJIZ4, "button", "draw_ad"), c146d.getContext()).execute();
                    if (TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial") || TextUtils.equals(awemeRawAdLIZIZ.getType(), "counsel")) {
                        FeedRawAdLogServiceImpl.LJLLI().LJIJJ(c146d.getContext(), awemeLJJLIIIJJIZ4, "button");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.man1.MannorButtonComponent$onClickListener$1", "com_ss_android_ugc_aweme_commercialize_feed_mannor_MannorButtonComponent$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS56S0200000_44 aCListenerS56S0200000_44, View view) throws JSONException {
        boolean z;
        Aweme awemeLJJLIIIJJIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        String type;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        AwemeRawAd awemeRawAdLIZIZ6;
        String openUrl;
        String openUrl2;
        AwemeRawAd awemeRawAdLIZIZ7;
        String searchKeyWord;
        VideoItemParams value;
        QLiveData<VideoItemParams> qLiveData;
        AwemeRawAd awemeRawAdLIZIZ8;
        C1673720tXz c1673720tXz;
        QArchLiveData<Pair<String, JSONObject>> qArchLiveData;
        String buttonText;
        Bundle bundleLJIILL;
        C1673830tYA<Boolean> c1673830tYA;
        NativeButtonComponent nativeButtonComponent = (NativeButtonComponent) aCListenerS56S0200000_44.l0;
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(nativeButtonComponent.LJJLIIIJJIZ());
        if (!AdDataUtilsServiceImpl.LJJ().LIZ(nativeButtonComponent.LJJLIIIJJIZ()) && zLJJJLIIL) {
            z = true;
            DmtToast.makeNegativeToast(nativeButtonComponent.a.getContext(), R.string.__res_0x7f110287).show();
        } else {
            z = false;
        }
        String simpleName = null;
        if (!z && (awemeLJJLIIIJJIZ = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ)) != null) {
            C1673220tXB c1673220tXB = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).A;
            if (c1673220tXB != null && (c1673830tYA = c1673220tXB.c) != null) {
                c1673830tYA.setValue(Boolean.TRUE);
            }
            String str = "";
            if (awemeRawAdLIZIZ.getAdStyleType() == 25 && !TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl())) {
                FeedRawAdLogServiceImpl.LJLLI().LJIJJ(((C146D) aCListenerS56S0200000_44.l1).getContext(), ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ(), "button");
                String str2 = ScreenUtils.LIZ;
                double dLIZJ = ScreenUtils.LIZJ(((C146D) aCListenerS56S0200000_44.l1).getContext()) * 0.26836581709145424d;
                C196Y c196y = C196Y.LIZIZ;
                if (c196y.LJIILL(((C146D) aCListenerS56S0200000_44.l1).getContext(), ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ()) == null) {
                    bundleLJIILL = new Bundle();
                } else {
                    bundleLJIILL = c196y.LJIILL(((C146D) aCListenerS56S0200000_44.l1).getContext(), ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ());
                    Intrinsics.checkNotNull(bundleLJIILL);
                }
                IBottomSheetWebPageService iBottomSheetWebPageServiceLIZLLL = BottomSheetWebPageServiceImpl.LIZLLL();
                int i = (int) dLIZJ;
                String webUrl = awemeRawAdLIZIZ.getWebUrl();
                if (webUrl == null) {
                    webUrl = "";
                }
                AbsBottomSheetDialogFragment absBottomSheetDialogFragmentLIZIZ = iBottomSheetWebPageServiceLIZLLL.LIZIZ(i, bundleLJIILL, webUrl);
                if (absBottomSheetDialogFragmentLIZIZ != null) {
                    Context context = ((C146D) aCListenerS56S0200000_44.l1).getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    absBottomSheetDialogFragmentLIZIZ.show(((FragmentActivity) context).getSupportFragmentManager(), "");
                    AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ()), "open_url_h5", null).LJIIIZ();
                }
            } else if (TextUtils.equals(awemeRawAdLIZIZ.getType(), "live_appoint") && ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJLJLI()) {
                if (!AccountProxyService.userService().isLogin()) {
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                    Context context2 = ((C146D) aCListenerS56S0200000_44.l1).getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    loginParamBuilder.setActivity((Activity) context2);
                    loginParamBuilder.setEnterFrom("enter_from");
                    final NativeButtonComponent nativeButtonComponent2 = (NativeButtonComponent) aCListenerS56S0200000_44.l0;
                    loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.1973
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i2, int i3, Object obj) {
                            if (i2 == 1 && i3 == 1) {
                                nativeButtonComponent2.LJJLIIIJLLLLLLLZ();
                            }
                        }
                    });
                    iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
                } else {
                    ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJLLLLLLLZ();
                }
            } else if ((!((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJLJLI() || !TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial")) && !TextUtils.equals(awemeRawAdLIZIZ.getType(), "counsel")) {
                ButtonAdBottomLabelView buttonAdBottomLabelView = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).C;
                if (buttonAdBottomLabelView != null && buttonAdBottomLabelView.getDisplayMode() == 0) {
                    C0YUB c0yubLJII = C21400218iD.LJII();
                    ButtonAdBottomLabelView buttonAdBottomLabelView2 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).C;
                    if (buttonAdBottomLabelView2 != null) {
                        buttonText = buttonAdBottomLabelView2.getButtonText();
                    } else {
                        buttonText = null;
                    }
                    ((C19592211eH) c0yubLJII).LIZIZ(awemeRawAdLIZIZ, buttonText, "draw_ad");
                }
                IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
                iAdOpenUtilsServiceLIZ.LJIJI(awemeRawAdLIZIZ, awemeRawAdLIZIZ.getOpenUrl());
                iAdOpenUtilsServiceLIZ.LJIIIIZZ(((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ(), ((C146D) aCListenerS56S0200000_44.l1).getEventType());
                BaseAdFeedComponent baseAdFeedComponentLJI = ((C146D) aCListenerS56S0200000_44.l1).LJI(AdFeedComponentEnum.SummerCharge);
                if (baseAdFeedComponentLJI instanceof C21394218hF) {
                    View rootView = ((C146D) aCListenerS56S0200000_44.l1).getRootView();
                    Aweme awemeLJJLIIIJJIZ2 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                    baseAdFeedComponentLJI.getClass();
                    C21394218hF.LJJLIIIJJIZ(rootView, awemeLJJLIIIJJIZ2);
                }
                Aweme awemeLJJLIIIJJIZ3 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ3 != null && (awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ3)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ8.getPrefillCard(), Boolean.TRUE)) {
                    ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(((C146D) aCListenerS56S0200000_44.l1).getFragment(), null, true);
                    if (viewModelProviderLIZ != null && (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) != null && (qArchLiveData = c1673720tXz.c) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Scene.SCENE_SERVICE, "clue_prefilled_card");
                        qArchLiveData.setValue(new Pair<>("show_loki_component", jSONObject));
                    }
                } else {
                    if (((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJLJLI()) {
                        C877950YPm c877950YPm = C877950YPm.LIZ;
                        Aweme awemeLJJLIIIJJIZ4 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                        Aweme awemeLJJLIIIJJIZ5 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                        if (awemeLJJLIIIJJIZ5 != null && (awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJJIZ5)) != null && (searchKeyWord = awemeRawAdLIZIZ7.getSearchKeyWord()) != null) {
                            str = searchKeyWord;
                        }
                        String strLJIIIIZZ = C877410YNk.LJIIIIZZ(((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ());
                        c877950YPm.getClass();
                        C877950YPm.LIZJ(str, 1, awemeLJJLIIIJJIZ4, strLJIIIIZZ);
                    }
                    NativeButtonComponent nativeButtonComponent3 = (NativeButtonComponent) aCListenerS56S0200000_44.l0;
                    AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(nativeButtonComponent3.LJJLIIIJJIZ());
                    if (awemeRawAdLIZIZ9 != null) {
                        type = awemeRawAdLIZIZ9.getType();
                    } else {
                        type = null;
                    }
                    if (Intrinsics.areEqual(type, "web") && nativeButtonComponent3.LJJLIIIJJIZ() != null && ((((awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(nativeButtonComponent3.LJJLIIIJJIZ())) != null && awemeRawAdLIZIZ2.getRit() == 40016) || (((awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(nativeButtonComponent3.LJJLIIIJJIZ())) != null && awemeRawAdLIZIZ3.getRit() == 40110) || ((awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(nativeButtonComponent3.LJJLIIIJJIZ())) != null && awemeRawAdLIZIZ4.getRit() == 28016))) && (((awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(nativeButtonComponent3.LJJLIIIJJIZ())) != null && (openUrl2 = awemeRawAdLIZIZ5.getOpenUrl()) != null && StringsKt__StringsJVMKt.startsWith$default(openUrl2, "aweme://lynxview_popup", false, 2, null)) || ((awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(nativeButtonComponent3.LJJLIIIJJIZ())) != null && (openUrl = awemeRawAdLIZIZ6.getOpenUrl()) != null && StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://webview_popup", false, 2, null))))) {
                        FeedRawAdLogServiceImpl.LJLLI().LJIJJ(((C146D) aCListenerS56S0200000_44.l1).getContext(), ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ(), "button");
                    }
                    Context context3 = ((C146D) aCListenerS56S0200000_44.l1).getContext();
                    Aweme awemeLJJLIIIJJIZ6 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                    C21615119bm c21615119bmLIZLLL = ((C146D) aCListenerS56S0200000_44.l1).LIZLLL();
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via((View) ((NativeButtonComponent) aCListenerS56S0200000_44.l0).C);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    iAdOpenUtilsServiceLIZ.LJJ(context3, awemeLJJLIIIJJIZ6, c21615119bmLIZLLL, 2, btmSDK.createJumpSourceBtmToken("c70244.d06770", pageFinderVia, CommonAdUtilsKt.LJ(((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ())), ((C146D) aCListenerS56S0200000_44.l1).LJ());
                }
                Aweme awemeLJJLIIIJJIZ7 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                String eventType = ((C146D) aCListenerS56S0200000_44.l1).getEventType();
                FeedItemFragmentVM feedItemFragmentVM = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).B;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H0) != null) {
                    value = qLiveData.getValue();
                } else {
                    value = null;
                }
                C1678560tfn.LIZ("mp_click", awemeLJJLIIIJJIZ7, eventType, value);
            } else {
                Aweme awemeLJJLIIIJJIZ8 = ((NativeButtonComponent) aCListenerS56S0200000_44.l0).LJJLIIIJJIZ();
                if (awemeLJJLIIIJJIZ8 != null) {
                    C146D c146d = (C146D) aCListenerS56S0200000_44.l1;
                    CommercializeServiceImpl.LJIIL().LJII();
                    CommercializeGlueService.LJJIFFI().LIZLLL(C1554350qRS.LIZ.LIZ(awemeLJJLIIIJJIZ8, "button", "draw_ad"), c146d.getContext()).execute();
                    if (TextUtils.equals(awemeRawAdLIZIZ.getType(), "dial") || TextUtils.equals(awemeRawAdLIZIZ.getType(), "counsel")) {
                        FeedRawAdLogServiceImpl.LJLLI().LJIJJ(c146d.getContext(), awemeLJJLIIIJJIZ8, "button");
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS56S0200000_44.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.but.NativeButtonComponent$onClickListener$1", "com_ss_android_ugc_aweme_commercialize_button_NativeButtonComponent$onClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS56S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
