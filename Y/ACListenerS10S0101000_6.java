package Y;

import X.C0B6A;
import X.C0B88;
import X.C0BAW;
import X.C0BAX;
import X.C0BHO;
import X.C0BIG;
import X.C0BVP;
import X.C0C07;
import X.C0XNL;
import X.C1018630cVO;
import X.C274780Aj3;
import X.C287730B9k;
import X.C289450BGa;
import X.C289460BGb;
import X.InterfaceC287720B9j;
import android.view.View;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapter;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategySecondaryLabelAdapter;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.create.publish.video.coverpick.other.CategoryTabStrip;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$NAVIGATE;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS10S0101000_6 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$0(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$1(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$10(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$10(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$11(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$11(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$12(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$12(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$13(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$13(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$14(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$14(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$2(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$3(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$3(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$4(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$4(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$5(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$5(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$6(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$6(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$7(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$7(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$8(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$8(aCListenerS10S0101000_6, view);
        }
    }

    public static final void onClick$9(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS10S0101000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0101000_6.class.getName());
            LIZ$9(aCListenerS10S0101000_6, view);
        }
    }

    public static void LIZ$0(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        C0B88 c0b88;
        List<IAssetsModel> list = ((C0BHO) aCListenerS10S0101000_6.l0).b;
        if (list != null) {
            IAssetsModel iAssetsModel = (IAssetsModel) ((ArrayList) list).get(aCListenerS10S0101000_6.i1);
            if (iAssetsModel != null && (c0b88 = ((C0BHO) aCListenerS10S0101000_6.l0).c) != null) {
                c0b88.LIZ(iAssetsModel);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.deb.DebugAssetsListAdapter$onBindViewHolder$1", "com_bytedance_android_debug_DebugAssetsListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        CategoryTabStrip categoryTabStrip = (CategoryTabStrip) aCListenerS10S0101000_6.l0;
        if (categoryTabStrip.o != null && categoryTabStrip.d.getCurrentItem() == aCListenerS10S0101000_6.i1) {
            ((CategoryTabStrip) aCListenerS10S0101000_6.l0).o.LIZ();
        } else {
            CategoryTabStrip categoryTabStrip2 = (CategoryTabStrip) aCListenerS10S0101000_6.l0;
            categoryTabStrip2.n = true;
            C0BIG c0big = categoryTabStrip2.o;
            if (c0big != null) {
                c0big.LIZIZ(aCListenerS10S0101000_6.i1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$11(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        ((EcAssetListSceneAdapter) aCListenerS10S0101000_6.l0).p.Yk1(EcAssetListApi$NAVIGATE.TO_CHOOSE_MEDIA, aCListenerS10S0101000_6.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.ada.EcAddItemViewHolder$onBind$1", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_adapter_EcAddItemViewHolder$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        Object item = ((C289460BGb) aCListenerS10S0101000_6.l0).getItem(aCListenerS10S0101000_6.i1);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.bytedance.android.ad.reward.feedback.bean.AdReportItem");
        C289450BGa c289450BGa = (C289450BGa) item;
        ((C289460BGb) aCListenerS10S0101000_6.l0).a.LJIILL(c289450BGa.LIZIZ(), c289450BGa.LIZJ());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.ad.reward.fee2.FeedbackGridAdapter$getView$1", "com_bytedance_android_ad_reward_feedback_FeedbackGridAdapter$getView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        C1018630cVO c1018630cVO = (C1018630cVO) aCListenerS10S0101000_6.l0;
        C0B6A c0b6a = c1018630cVO.c;
        if (c0b6a != null) {
            c0b6a.LIZ(c1018630cVO.a.get(aCListenerS10S0101000_6.i1), aCListenerS10S0101000_6.i1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.v.HeadImageItemAdapter$onBindViewHolder$1", "com_bytedance_locallife_pdp_headimage_view_HeadImageItemAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        if (!Intrinsics.areEqual(((GamePromoteStrategyTabAdapter) aCListenerS10S0101000_6.l0).b.get(aCListenerS10S0101000_6.i1).c, Boolean.TRUE)) {
            GamePromoteStrategyTabAdapter gamePromoteStrategyTabAdapter = (GamePromoteStrategyTabAdapter) aCListenerS10S0101000_6.l0;
            int i = aCListenerS10S0101000_6.i1;
            List<GameFeedTabInfo> list = gamePromoteStrategyTabAdapter.b;
            ArrayList arrayList = new ArrayList();
            for (GameFeedTabInfo gameFeedTabInfo : list) {
                GameFeedTabInfo gameFeedTabInfo2 = new GameFeedTabInfo();
                gameFeedTabInfo2.a = gameFeedTabInfo.a;
                gameFeedTabInfo2.b = gameFeedTabInfo.b;
                gameFeedTabInfo2.c = gameFeedTabInfo.c;
                gameFeedTabInfo2.d = gameFeedTabInfo.d;
                gameFeedTabInfo2.e = gameFeedTabInfo.e;
                gameFeedTabInfo2.f = gameFeedTabInfo.f;
                arrayList.add(gameFeedTabInfo2);
            }
            GameFeedTabInfo gameFeedTabInfo3 = (GameFeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, gamePromoteStrategyTabAdapter.c);
            if (gameFeedTabInfo3 != null) {
                gameFeedTabInfo3.c = Boolean.FALSE;
            }
            GameFeedTabInfo gameFeedTabInfo4 = (GameFeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
            if (gameFeedTabInfo4 != null) {
                gameFeedTabInfo4.c = Boolean.TRUE;
            }
            gamePromoteStrategyTabAdapter.c = i;
            gamePromoteStrategyTabAdapter.LLLLIL(arrayList);
            GamePromoteStrategyTabAdapter gamePromoteStrategyTabAdapter2 = (GamePromoteStrategyTabAdapter) aCListenerS10S0101000_6.l0;
            Function2<? super String, ? super Integer, Unit> function2 = gamePromoteStrategyTabAdapter2.d;
            String str = gamePromoteStrategyTabAdapter2.b.get(aCListenerS10S0101000_6.i1).a;
            if (str == null) {
                str = "";
            }
            function2.invoke(str, Integer.valueOf(aCListenerS10S0101000_6.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.ada.GamePromoteStrategyTabAdapter$onBindViewHolder$1", "com_bytedance_android_gamecp_gamecpstrategy_impl_strategy_adapter_GamePromoteStrategyTabAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        C0BAX c0bax;
        C0BAW c0baw;
        String simpleName;
        Integer numLIZLLL = ((C0BVP) ((ArrayList) ((C0BAX) aCListenerS10S0101000_6.l0).b).get(aCListenerS10S0101000_6.i1)).LIZLLL();
        if ((numLIZLLL == null || numLIZLLL.intValue() != 1) && (c0baw = (c0bax = (C0BAX) aCListenerS10S0101000_6.l0).a) != null) {
            c0baw.LIZ((C0BVP) ((ArrayList) c0bax.b).get(aCListenerS10S0101000_6.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ada.DeviceListItemAdapter$onBindViewHolder$2", "com_bytedance_android_live_broadcast_adapter_DeviceListItemAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        if (!Intrinsics.areEqual(((GamePromoteStrategyTabAdapterV2) aCListenerS10S0101000_6.l0).b.get(aCListenerS10S0101000_6.i1).c, Boolean.TRUE)) {
            ((GamePromoteStrategyTabAdapterV2) aCListenerS10S0101000_6.l0).LLLLJI(aCListenerS10S0101000_6.i1);
            GamePromoteStrategyTabAdapterV2 gamePromoteStrategyTabAdapterV2 = (GamePromoteStrategyTabAdapterV2) aCListenerS10S0101000_6.l0;
            Function2<? super String, ? super Integer, Unit> function2 = gamePromoteStrategyTabAdapterV2.c;
            String str = gamePromoteStrategyTabAdapterV2.b.get(aCListenerS10S0101000_6.i1).a;
            if (str == null) {
                str = "";
            }
            function2.invoke(str, Integer.valueOf(aCListenerS10S0101000_6.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.ada.GamePromoteStrategyTabAdapterV2$onBindViewHolder$1", "com_bytedance_android_gamecp_gamecpstrategy_impl_strategy_adapter_GamePromoteStrategyTabAdapterV2$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        if (!Intrinsics.areEqual(((GameStrategySecondaryLabelAdapter) aCListenerS10S0101000_6.l0).b.get(aCListenerS10S0101000_6.i1).c, Boolean.TRUE)) {
            ((GameStrategySecondaryLabelAdapter) aCListenerS10S0101000_6.l0).LLLLJI(aCListenerS10S0101000_6.i1);
            Function2<? super Integer, ? super String, Unit> function2 = ((GameStrategySecondaryLabelAdapter) aCListenerS10S0101000_6.l0).f;
            Integer numValueOf = Integer.valueOf(aCListenerS10S0101000_6.i1);
            String str = ((GameStrategySecondaryLabelAdapter) aCListenerS10S0101000_6.l0).b.get(aCListenerS10S0101000_6.i1).a;
            if (str == null) {
                str = "";
            }
            function2.invoke(numValueOf, str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.ada.GameStrategySecondaryLabelAdapter$onBindViewHolder$1", "com_bytedance_android_gamecp_gamecpstrategy_impl_strategy_adapter_GameStrategySecondaryLabelAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String str;
        int i;
        String simpleName;
        aCListenerS10S0101000_6.getClass();
        HashMap map = new HashMap();
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS10S0101000_6.l0;
        if (!LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str = "radio";
        } else {
            str = "party";
        }
        audioTalkSettingFragment.CV(str, "radio", map);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.hitEnlargeStageAb(((AudioTalkSettingFragment) aCListenerS10S0101000_6.l0).getRoom()) && C0C07.LJLLJ.LIZ().booleanValue()) {
            map.put("layout_type", "stage_enlarge");
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, C274780Aj3.class, IRoom.class);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).hitStageAB()) {
            i = 27;
        } else {
            i = 21;
        }
        if (aCListenerS10S0101000_6.i1 != i) {
            ((AudioTalkSettingFragment) aCListenerS10S0101000_6.l0).RV(i);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.AudioTalkSettingFragment$initSettingView$12", "com_bytedance_android_live_liveinteract_linkpanel_fragment_AudioTalkSettingFragment$initSettingView$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String str;
        String simpleName;
        aCListenerS10S0101000_6.getClass();
        HashMap map = new HashMap();
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS10S0101000_6.l0;
        if (LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str = "party";
        } else {
            str = "radio";
        }
        audioTalkSettingFragment.CV(str, "party", map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, C274780Aj3.class, IRoom.class);
        if (aCListenerS10S0101000_6.i1 != 22) {
            ((AudioTalkSettingFragment) aCListenerS10S0101000_6.l0).RV(22);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.AudioTalkSettingFragment$initSettingView$13", "com_bytedance_android_live_liveinteract_linkpanel_fragment_AudioTalkSettingFragment$initSettingView$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String str;
        String simpleName;
        aCListenerS10S0101000_6.getClass();
        HashMap map = new HashMap();
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS10S0101000_6.l0;
        if (!LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str = "radio";
        } else {
            str = "party";
        }
        audioTalkSettingFragment.CV(str, "radio", map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, C274780Aj3.class, IRoom.class);
        if (aCListenerS10S0101000_6.i1 != 26) {
            ((AudioTalkSettingFragment) aCListenerS10S0101000_6.l0).RV(26);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.AudioTalkSettingFragment$initSettingView$14", "com_bytedance_android_live_liveinteract_linkpanel_fragment_AudioTalkSettingFragment$initSettingView$14_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String str;
        int i;
        String simpleName;
        aCListenerS10S0101000_6.getClass();
        HashMap map = new HashMap();
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS10S0101000_6.l0;
        if (!LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str = "radio";
        } else {
            str = "party";
        }
        audioTalkSettingFragment.CV(str, "radio", map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, C274780Aj3.class, IRoom.class);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).hitStageAB()) {
            i = 27;
        } else {
            i = 21;
        }
        if (aCListenerS10S0101000_6.i1 != i) {
            ((AudioTalkSettingFragment) aCListenerS10S0101000_6.l0).RV(i);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.AudioTalkSettingFragment$initSettingView$15", "com_bytedance_android_live_liveinteract_linkpanel_fragment_AudioTalkSettingFragment$initSettingView$15_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String str;
        String simpleName;
        aCListenerS10S0101000_6.getClass();
        HashMap map = new HashMap();
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS10S0101000_6.l0;
        if (LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str = "party";
        } else {
            str = "radio";
        }
        audioTalkSettingFragment.CV(str, "party", map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, C274780Aj3.class, IRoom.class);
        if (aCListenerS10S0101000_6.i1 != 22) {
            ((AudioTalkSettingFragment) aCListenerS10S0101000_6.l0).RV(22);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.fra.AudioTalkSettingFragment$initSettingView$16", "com_bytedance_android_live_liveinteract_linkpanel_fragment_AudioTalkSettingFragment$initSettingView$16_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS10S0101000_6 aCListenerS10S0101000_6, View view) {
        String simpleName;
        if (((C287730B9k) aCListenerS10S0101000_6.l0).e.get(aCListenerS10S0101000_6.i1).getEnable()) {
            InterfaceC287720B9j interfaceC287720B9j = ((C287730B9k) aCListenerS10S0101000_6.l0).g;
            if (interfaceC287720B9j != null) {
                interfaceC287720B9j.onItemClick(aCListenerS10S0101000_6.i1);
            }
            C287730B9k c287730B9k = (C287730B9k) aCListenerS10S0101000_6.l0;
            int i = aCListenerS10S0101000_6.i1;
            c287730B9k.f = i;
            c287730B9k.h = c287730B9k.e.get(i);
            ((C287730B9k) aCListenerS10S0101000_6.l0).notifyDataSetChanged();
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119f85);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0101000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.ada.AdjustGuestPositionListAdapter$onBindViewHolder$3", "com_bytedance_android_live_liveinteract_videotalk_adapter_AdjustGuestPositionListAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS10S0101000_6(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
