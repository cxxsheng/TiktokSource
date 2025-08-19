package Y;

import X.AnonymousClass1596;
import X.AnonymousClass1597;
import X.C0XNL;
import X.C110Z;
import X.C194973119s;
import X.C205139158s;
import X.C205168159v;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardUI;
import com.bytedance.android.format.model.CommodityData;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.praise.PraiseDialogSpi;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.socialnotice.fans.FansDetailPadFragment;
import com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragmentPad;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ACListenerS53S0200000_41 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS53S0200000_41 aCListenerS53S0200000_41, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS53S0200000_41, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS53S0200000_41.class.getName());
            LIZ$0(aCListenerS53S0200000_41, view);
        }
    }

    public static final void onClick$1(ACListenerS53S0200000_41 aCListenerS53S0200000_41, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS53S0200000_41, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS53S0200000_41.class.getName());
            LIZ$1(aCListenerS53S0200000_41, view);
        }
    }

    public static void LIZ$0(ACListenerS53S0200000_41 aCListenerS53S0200000_41, View view) {
        aCListenerS53S0200000_41.getClass();
        if (!DoubleClickUtil.isDoubleClick(view.getId())) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(((FormatLivePromotionCardUI) aCListenerS53S0200000_41.l0).getMyView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            ((FormatLivePromotionCardUI) aCListenerS53S0200000_41.l0).getLogic().openGoodDetail((CommodityData) aCListenerS53S0200000_41.l1, btmSDK.createJumpSourceBtmToken("a1128.b973172.c459559", pageFinderVia, null));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS53S0200000_41.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.promotioncard.FormatLivePromotionCardUI$setData$7", "com_bytedance_android_format_live_rips_interaction_cleanscreen_promotioncard_FormatLivePromotionCardUI$setData$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS53S0200000_41 aCListenerS53S0200000_41, View view) {
        AmeBaseFragment interactiveNoticePageFragmentPad;
        List<Integer> list;
        C205168159v c205168159v = (C205168159v) aCListenerS53S0200000_41.l1;
        AnonymousClass1596 anonymousClass1596 = (AnonymousClass1596) aCListenerS53S0200000_41.l0;
        c205168159v.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C205139158s c205139158s = C205139158s.LIZIZ;
            c205139158s.LJJIFFI().start();
            if (anonymousClass1596 != null && (list = anonymousClass1596.LJ) != null && list.size() == 1) {
                c205139158s.LJIJJLI().LIZ(anonymousClass1596.LIZIZ, anonymousClass1596.LJ.get(0).intValue());
            }
            C110Z.LIZ(anonymousClass1596.LIZIZ, 1, true);
            Intent intent = new Intent();
            if (anonymousClass1596.LIZIZ == 3) {
                intent.putExtra("from_comment_with_danamku", true);
            }
            intent.putExtra("enter_method", "click_message_notification");
            if (IMProxy.get().getMessageService().LIZ()) {
                Context context = c205168159v.b;
                int i = anonymousClass1596.LIZIZ;
                Intent intentY3 = NotificationDetailActivity.Y3(context, i, anonymousClass1596.LIZ(), null, intent);
                if (i == 0) {
                    Bundle extras = intentY3.getExtras();
                    interactiveNoticePageFragmentPad = new FansDetailPadFragment();
                    interactiveNoticePageFragmentPad.setArguments(extras);
                } else if (C194973119s.LIZ(intentY3)) {
                    interactiveNoticePageFragmentPad = new InteractiveNoticePageFragmentPad();
                    interactiveNoticePageFragmentPad.setArguments(intentY3.getExtras());
                } else {
                    CrashlyticsWrapper.log(4, "aggregated_unread", "error padFragment is null");
                }
                IMProxy.get().getMessageService().LJIIIIZZ(c205168159v.b, interactiveNoticePageFragmentPad);
            } else {
                Context context2 = c205168159v.b;
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, NotificationDetailActivity.Y3(context2, anonymousClass1596.LIZIZ, anonymousClass1596.LIZ(), null, intent));
            }
            AnonymousClass1597.LIZ(anonymousClass1596.LIZIZ, anonymousClass1596.LIZ(), "click");
            if (anonymousClass1596.LIZIZ == 1) {
                PraiseDialogSpi.LIZIZ().enterLikeList(anonymousClass1596.LIZ());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS53S0200000_41.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.pre.AggregatedPresenter$AggregatedAdapter$1", "com_ss_android_ugc_aweme_socialnotice_presenter_AggregatedPresenter$AggregatedAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS53S0200000_41(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
