package Y;

import X.C0XNL;
import X.C1230970i1s;
import X.C1498805n5;
import X.C1849320y7D;
import X.C1BTL;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.detail_feed.PadDetailPageAutoPlayComponent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterDialogFragment;
import com.ss.android.ugc.aweme.watchlater.model.WatchLaterDetailFeedParams;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ACListenerS7S1200000_13 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$0(ACListenerS7S1200000_13 aCListenerS7S1200000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S1200000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S1200000_13.class.getName());
            LIZ$0(aCListenerS7S1200000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS7S1200000_13 aCListenerS7S1200000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S1200000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S1200000_13.class.getName());
            LIZ$1(aCListenerS7S1200000_13, view);
        }
    }

    public static final void onClick$2(ACListenerS7S1200000_13 aCListenerS7S1200000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS7S1200000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S1200000_13.class.getName());
            LIZ$2(aCListenerS7S1200000_13, view);
        }
    }

    public static void LIZ$0(ACListenerS7S1200000_13 aCListenerS7S1200000_13, View view) {
        String simpleName;
        EmojiSimilarHeadVh emojiSimilarHeadVh = (EmojiSimilarHeadVh) aCListenerS7S1200000_13.l1;
        EmojiDetailParams emojiDetailParams = (EmojiDetailParams) aCListenerS7S1200000_13.l2;
        emojiSimilarHeadVh.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("action_type", "click");
        c1849320y7DLJI.LJIJJLI(emojiDetailParams.LIZIZ.getId(), "emoji_id");
        platformAbility.getMobEvent().onEventV3("emoji_from_video_btn_click", c1849320y7DLJI.builder());
        SmartRouter.buildRoute(((EmojiSimilarHeadVh) aCListenerS7S1200000_13.l1).i2().getContext(), aCListenerS7S1200000_13.s0).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S1200000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.EmojiSimilarHeadVh$setLokiEmojiDes$1", "com_ss_android_ugc_aweme_emoji_similaremoji_EmojiSimilarHeadVh$setLokiEmojiDes$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS7S1200000_13 aCListenerS7S1200000_13, View view) {
        String simpleName;
        InterfaceC1659530tB6 feedContextNullable;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        aCListenerS7S1200000_13.getClass();
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && (feedContextNullable = ((PadDetailPageAutoPlayComponent) aCListenerS7S1200000_13.l1).getDetailFeedContext().getFeedContextNullable()) != null && (iFeedDataContextFeedDataContext = feedContextNullable.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
            C1BTL.LIZIZ.LJIIL((Context) aCListenerS7S1200000_13.l2, currentItem, aCListenerS7S1200000_13.s0, "detail_page");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S1200000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.detail_feed.PadDetailPageAutoPlayComponent$afterOnViewCreated$2", "com_ss_android_ugc_aweme_pad_impl_detail_feed_PadDetailPageAutoPlayComponent$afterOnViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS7S1200000_13 aCListenerS7S1200000_13, View view) {
        FragmentActivity activity;
        FeedParam feedParamLJJIL;
        String ancestorEnterMethod;
        String groupIdForMob;
        String aid;
        InterfaceC1659530tB6 feedContextNullable;
        IFeedViewHolder currentViewHolderP;
        Aweme aweme;
        InterfaceC1659530tB6 feedContextNullable2;
        IFeedViewHolder currentViewHolderP2;
        Aweme aweme2;
        WatchLaterDetailFeedParams watchLaterDetailFeedParams;
        FragmentActivity activity2;
        String simpleName = null;
        if (!Intrinsics.areEqual(aCListenerS7S1200000_13.s0, "watch_later_list") && !Intrinsics.areEqual(aCListenerS7S1200000_13.s0, "watch_later_finished_list")) {
            IDetailFeedContext<FeedParam> detailFeedContext = ((WatchLaterDialogFragment) aCListenerS7S1200000_13.l1).getDetailFeedContext();
            if (detailFeedContext != null && (activity2 = detailFeedContext.getActivity()) != null) {
                Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
                C1230970i1s.LIZ(activity2, WatchLaterListActivity.class);
            }
            Context context = (Context) aCListenerS7S1200000_13.l2;
            Bundle bundle = new Bundle();
            WatchLaterDialogFragment watchLaterDialogFragment = (WatchLaterDialogFragment) aCListenerS7S1200000_13.l1;
            IDetailFeedContext<FeedParam> detailFeedContext2 = watchLaterDialogFragment.getDetailFeedContext();
            if (detailFeedContext2 != null) {
                feedParamLJJIL = detailFeedContext2.LJJIL();
            } else {
                feedParamLJJIL = null;
            }
            if (!(feedParamLJJIL instanceof WatchLaterDetailFeedParams) || (watchLaterDetailFeedParams = (WatchLaterDetailFeedParams) feedParamLJJIL) == null || (ancestorEnterMethod = watchLaterDetailFeedParams.getAncestorEnterMethod()) == null) {
                ancestorEnterMethod = "";
            }
            bundle.putString("enter_method", ancestorEnterMethod);
            bundle.putString("previous_page", "watch_later_play");
            bundle.putString("origin_page", "watch_later_play");
            IDetailFeedContext<FeedParam> detailFeedContext3 = watchLaterDialogFragment.getDetailFeedContext();
            if (detailFeedContext3 != null && (feedContextNullable2 = detailFeedContext3.getFeedContextNullable()) != null && (currentViewHolderP2 = feedContextNullable2.getCurrentViewHolderP()) != null && (aweme2 = currentViewHolderP2.getAweme()) != null) {
                groupIdForMob = aweme2.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            bundle.putString("from_group_id", groupIdForMob);
            IDetailFeedContext<FeedParam> detailFeedContext4 = watchLaterDialogFragment.getDetailFeedContext();
            if (detailFeedContext4 != null && (feedContextNullable = detailFeedContext4.getFeedContextNullable()) != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null && (aweme = currentViewHolderP.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            bundle.putString("aid", aid);
            C1498805n5.LIZ(context, bundle, null, false);
        } else {
            IDetailFeedContext<FeedParam> detailFeedContext5 = ((WatchLaterDialogFragment) aCListenerS7S1200000_13.l1).getDetailFeedContext();
            if (detailFeedContext5 != null && (activity = detailFeedContext5.getActivity()) != null) {
                activity.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS7S1200000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.fra.WatchLaterDialogFragment$initPanel$1$1", "com_ss_android_ugc_aweme_watchlater_fragment_WatchLaterDialogFragment$initPanel$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS7S1200000_13(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
