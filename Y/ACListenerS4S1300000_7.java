package Y;

import X.C0D0O;
import X.C0DA5;
import X.C0DE8;
import X.C0DHV;
import X.C0DHZ;
import X.C0DIC;
import X.C0XNL;
import X.C323880Cg3;
import X.C326810Ckm;
import X.C332270Cta;
import X.C337620D5h;
import X.C340390DFy;
import X.C342810DPg;
import X.C342820DPh;
import X.C396401Zf;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper;
import com.bytedance.android.shopping.anchorv3.matchpurchase.viewmodel.MatchPurchaseGroupViewModel;
import com.bytedance.android.shopping.anchorv4.bottom.BottomTipMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.resourcecard.frequency.MallDivertShowJudge;
import com.bytedance.android.shopping.feed.resourcecard.frequency.ResourceCardFreqController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACListenerS4S1300000_7 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static final void onClick$0(ACListenerS4S1300000_7 aCListenerS4S1300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S1300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1300000_7.class.getName());
            LIZ$0(aCListenerS4S1300000_7, view);
        }
    }

    public static final void onClick$1(ACListenerS4S1300000_7 aCListenerS4S1300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S1300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1300000_7.class.getName());
            LIZ$1(aCListenerS4S1300000_7, view);
        }
    }

    public static final void onClick$2(ACListenerS4S1300000_7 aCListenerS4S1300000_7, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S1300000_7, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S1300000_7.class.getName());
            LIZ$2(aCListenerS4S1300000_7, view);
        }
    }

    public static void LIZ$0(ACListenerS4S1300000_7 aCListenerS4S1300000_7, View view) {
        aCListenerS4S1300000_7.getClass();
        ECAnchorV3Helper eCAnchorV3Helper = ECAnchorV3Helper.LIZ;
        Context context = ((C342810DPg) aCListenerS4S1300000_7.l1).getQContext().context();
        String str = aCListenerS4S1300000_7.s0;
        View view2 = ((C342810DPg) aCListenerS4S1300000_7.l1).getView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c63321.d0824_i");
        sb.append(((C342820DPh) aCListenerS4S1300000_7.l2).o + 1);
        String strLIZJ = C0D0O.LIZJ(str, view2, StringBuilderCache.release(sb), new Pair[0]);
        eCAnchorV3Helper.getClass();
        ECAnchorV3Helper.LJI(context, strLIZJ, false);
        BstSDK bstSDK = BstSDK.INSTANCE;
        C342810DPg c342810DPg = (C342810DPg) aCListenerS4S1300000_7.l1;
        C342820DPh c342820DPh = (C342820DPh) aCListenerS4S1300000_7.l3;
        MatchPurchaseGroupViewModel matchPurchaseGroupViewModel = c342810DPg.a;
        String simpleName = null;
        if (matchPurchaseGroupViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            matchPurchaseGroupViewModel = null;
        }
        bstSDK.clickTrack(c342810DPg.LLJJL(c342820DPh, "click_product", matchPurchaseGroupViewModel.Zk1()));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS4S1300000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.mat4.pre.CombinationCardPresenter$initViews$1$4$1", "com_bytedance_android_shopping_anchorv3_matchpurchase_presenter_CombinationCardPresenter$initViews$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S1300000_7 aCListenerS4S1300000_7, View view) {
        Map<String, ? extends Object> mapLIZIZ;
        aCListenerS4S1300000_7.getClass();
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = ((C323880Cg3) aCListenerS4S1300000_7.l1).c.getContext();
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ != null) {
            ECRouterService.INSTANCE.openAllSchema(aCListenerS4S1300000_7.s0, activityLIZ);
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = (AnchorV4VM) aCListenerS4S1300000_7.l2;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        String simpleName = null;
        if (anchorV4TrackerImplLIZIZ != null) {
            JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(((BottomTipMeta) aCListenerS4S1300000_7.l3).getTrackParamsJStr());
            if (jSONObjectLJIJI != null) {
                mapLIZIZ = C396401Zf.LIZIZ(jSONObjectLJIJI);
            } else {
                mapLIZIZ = null;
            }
            anchorV4TrackerImplLIZIZ.LIZLLL = mapLIZIZ;
            anchorV4TrackerImplLIZIZ.LIZ("click_logistics_tab", true, "", false, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S1300000_7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.BottomTipComponent$initComponent$5$1", "com_bytedance_android_shopping_anchorv4_bottom_BottomTipComponent$initComponent$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS4S1300000_7 aCListenerS4S1300000_7, View view) {
        Integer numLIZIZ;
        Integer numValueOf;
        String str;
        String strCreateJumpSourceBtmToken = null;
        if (((C0DHV) aCListenerS4S1300000_7.l1).LJIIZILJ() == 7) {
            Lazy<MallDivertShowJudge> lazy = MallDivertShowJudge.LJI;
            C340390DFy.LIZ().LIZIZ();
        } else {
            Lazy lazy2 = ResourceCardFreqController.LIZ;
            C0DIC c0dicLIZJ = ((C0DHV) aCListenerS4S1300000_7.l1).LIZJ();
            if (c0dicLIZJ != null) {
                numLIZIZ = c0dicLIZJ.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            ResourceCardFreqController.LIZLLL(numLIZIZ);
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        C0DE8 c0de8 = (C0DE8) aCListenerS4S1300000_7.l2;
        Boolean bool = Boolean.FALSE;
        Context context = ((C0DHZ) aCListenerS4S1300000_7.l3).getContext();
        String strLIZJ = ((C0DHZ) aCListenerS4S1300000_7.l3).LIZJ((C0DE8) aCListenerS4S1300000_7.l2, null);
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJIIJJI(c0de8, "others", null, null, bool, context, strLIZJ);
        C0DHZ c0dhz = (C0DHZ) aCListenerS4S1300000_7.l3;
        C0DE8 c0de82 = (C0DE8) aCListenerS4S1300000_7.l2;
        c0dhz.getClass();
        C0DHV c0dhvLJIIIIZZ = c0de82.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null && (numValueOf = Integer.valueOf(c0dhvLJIIIIZZ.LJIIZILJ())) != null) {
            if (numValueOf.intValue() != 7 && numValueOf.intValue() != 9) {
                if (numValueOf.intValue() == 12) {
                    str = "c870003.d993139";
                }
            } else {
                str = "c2695.d3104";
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via((View) c0dhz);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str, pageFinderVia, null);
        }
        ECRouterService.INSTANCE.openSchema(view.getContext(), C0DA5.LIZ(aCListenerS4S1300000_7.s0, strCreateJumpSourceBtmToken));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS4S1300000_7.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.ResourceCardView$bindNativeCard$8", "com_bytedance_android_shopping_feed_resourcecard_view_ResourceCardView$bindNativeCard$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S1300000_7(Object obj, String str, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
        this.l3 = obj3;
    }
}
