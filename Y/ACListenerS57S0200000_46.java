package Y;

import X.AbstractC2194381Anh;
import X.C0MRZ;
import X.C0XNL;
import X.C1440650nU4;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1AKL;
import X.C1AKN;
import X.C1AXP;
import X.C1BB9;
import X.C1BBI;
import X.C1BBR;
import X.C1BCM;
import X.C20433414qf;
import X.C2181851AKm;
import X.C2181861AKn;
import X.C2181911AKs;
import X.C2184441AUl;
import X.C2184461AUn;
import X.C2184471AUo;
import X.C2184541AUv;
import X.C2184571AUy;
import X.C2188291Ads;
import X.C2189121AfD;
import X.C2189241AfP;
import X.C2189381Afd;
import X.C2189431Afi;
import X.C2190161Agt;
import X.C2191591AjC;
import X.C2192911AlK;
import X.C2193231Alq;
import X.C2194581Ao1;
import X.C2199171AvQ;
import X.C418600GMt;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.search.SearchSugWordsPresenter;
import com.ss.android.ugc.aweme.c2page.impl.search.vm.C2CardSuggestWordsVM;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MusicDspActivity;
import com.ss.android.ugc.aweme.dsp.MusicLunaActivity;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.minibar.MiniBarUtil;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarView;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity;
import com.ss.android.ugc.aweme.dsp.playpage.event.StayDspPlayerEvent;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageRequest;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.SpringRedPacketCommandOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.preview.RedPacketCoverPreviewActivity;
import com.ss.android.ugc.aweme.fund.redpacket.preview.RedPacketPreviewDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.preview.RedPacketPreviewOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.preview.SpecialCoverPreviewOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.fund.transfer.TransferSendActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistActivity;
import com.ss.android.ugc.aweme.miniluna.collection.shareguide.MDLunaShareCollectionGuideDialog;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.miniluna.minibar.MinibarSceneTag;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterPageFragment;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ACListenerS57S0200000_46 implements View.OnClickListener {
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
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$0(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$1(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$1(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$10(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$10(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$11(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$11(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$12(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$12(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$13(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$13(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$14(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$14(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$15(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$15(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$2(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$2(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$3(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$3(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$4(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$4(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$5(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$5(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$6(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$6(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$7(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$7(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$8(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$8(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$9(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS57S0200000_46, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS57S0200000_46.class.getName());
            LIZ$9(aCListenerS57S0200000_46, view);
        }
    }

    public static final void onClick$16(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        int adapterPosition;
        C2181861AKn c2181861AKn;
        C1AKL c1akl;
        C2181911AKs c2181911AKs = (C2181911AKs) aCListenerS57S0200000_46.l0;
        C2181911AKs c2181911AKs2 = (C2181911AKs) aCListenerS57S0200000_46.l1;
        if (c2181911AKs.e.d && (adapterPosition = c2181911AKs2.getAdapterPosition()) <= ((ArrayList) c2181911AKs.e.a).size() && adapterPosition >= 0 && (c1akl = (c2181861AKn = c2181911AKs.e).c) != null) {
            c1akl.LIZ(adapterPosition, ((C1AKN) ((ArrayList) c2181861AKn.a).get(adapterPosition)).LIZIZ.LJI(true));
        }
    }

    public static void LIZ$0(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String simpleName;
        int realPosition;
        C2181851AKm c2181851AKm;
        C1AKL c1akl;
        C2181851AKm c2181851AKm2 = (C2181851AKm) aCListenerS57S0200000_46.l0;
        if (c2181851AKm2.d && (realPosition = c2181851AKm2.getRealPosition(((C2181911AKs) aCListenerS57S0200000_46.l1).getAdapterPosition())) >= 0 && realPosition < ((ArrayList) ((C2181851AKm) aCListenerS57S0200000_46.l0).a).size() && (c1akl = (c2181851AKm = (C2181851AKm) aCListenerS57S0200000_46.l0).c) != null) {
            c1akl.LIZ(realPosition, ((C1AKN) ((ArrayList) c2181851AKm.a).get(realPosition)).LIZIZ.LJI(true));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.ada.StickPointVideoSegmentAdapter$StickPointVideoSegViewHolder$bindAction$1", "com_ss_android_ugc_aweme_shortvideo_cut_stickingpoint_adapter_StickPointVideoSegmentAdapter$StickPointVideoSegViewHolder$bindAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String str;
        String conversationId;
        String str2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS57S0200000_46.l0)) {
            BaseTransferReceivePanel baseTransferReceivePanel = (BaseTransferReceivePanel) aCListenerS57S0200000_46.l1;
            baseTransferReceivePanel.getClass();
            String detailPageMoreSchema = IMRedPacketCoverConfig.LIZ().getDetailPageMoreSchema();
            if (detailPageMoreSchema == null) {
                detailPageMoreSchema = "aweme://lynxview_popup/?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fmore-page%2Ftemplate.js&height_percent=100&width_percent=100&gravity=bottom&block_back_press=1&should_full_screen=1&mask_bg_color=00000033&use_screen_height=1&bdx_tag=spring_rp_send_lynx&bdx_launch_mode=remove_same_page";
            }
            C1440650nU4 c1440650nU4 = new C1440650nU4(detailPageMoreSchema);
            if (BoeUtils.inst().isEnableBoe()) {
                str = "800010000020019";
            } else {
                str = "8020230613826820";
            }
            c1440650nU4.LIZLLL("merchant_id", str);
            c1440650nU4.LIZIZ(Constants.APP_ID, AppContextManager.INSTANCE.getAppId());
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            TransferReceiveParams transferReceiveParams = baseTransferReceivePanel.LJIIL().a;
            if (transferReceiveParams != null) {
                conversationId = transferReceiveParams.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            c1440650nU4.LIZLLL("chat_type", str2);
            c1440650nU4.LIZLLL("page_name", "transfer_detail");
            C1726060uuP.LIZIZ(c1440650nU4.LJ(), "transfer_h5");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.BaseTransferReceivePanel$initPanel$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_fund_transfer_panel_BaseTransferReceivePanel$initPanel$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS57S0200000_46.l0)) {
            TransferSendParams transferSendParams = ((TransferSendPanel) aCListenerS57S0200000_46.l1).LJIIL().c;
            Intrinsics.checkNotNull(transferSendParams);
            C1AXP.LJIIL("back", transferSendParams);
            ((TransferSendPanel) aCListenerS57S0200000_46.l1).LIZIZ.requestFocus();
            TransferSendActivity.X3(((TransferSendPanel) aCListenerS57S0200000_46.l1).LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.TransferSendPanel$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_fund_transfer_panel_TransferSendPanel$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS57S0200000_46.l0)) {
            MiniLunaGuideUseLunaUtil.LIZIZ(MiniLunaGuideUseLunaUtil.LIZ, C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_UPGRADE_POPUP), new C2193231Alq(DiversionFromAction.TO_LUNA.getFrom()), false, 12);
            MDLunaShareCollectionGuideDialog mDLunaShareCollectionGuideDialog = (MDLunaShareCollectionGuideDialog) aCListenerS57S0200000_46.l1;
            mDLunaShareCollectionGuideDialog.clickArea = DirectToLunaClickArea.CONFIRM;
            mDLunaShareCollectionGuideDialog.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.col1.shareguide.MDLunaShareCollectionGuideDialog$initView$lambda$13$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_miniluna_collection_shareguide_MDLunaShareCollectionGuideDialog$initView$lambda$13$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String simpleName;
        PlayletCenterPageFragment playletCenterPageFragment = (PlayletCenterPageFragment) aCListenerS57S0200000_46.l0;
        ObjectAnimator duration = ObjectAnimator.ofFloat(playletCenterPageFragment.H0, "translationY", 0.0f, playletCenterPageFragment.b1 + playletCenterPageFragment.g1).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        final PlayletCenterPageFragment playletCenterPageFragment2 = (PlayletCenterPageFragment) aCListenerS57S0200000_46.l0;
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1B25
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                playletCenterPageFragment2.lW(true);
                PlayletCenterPageFragment playletCenterPageFragment3 = playletCenterPageFragment2;
                playletCenterPageFragment3.v1 = true;
                View view2 = playletCenterPageFragment3.L0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                PlayletCenterPageFragment playletCenterPageFragment4 = playletCenterPageFragment2;
                View view3 = playletCenterPageFragment4.L0;
                if (view3 != null) {
                    view3.setTranslationY(playletCenterPageFragment4.b1 + playletCenterPageFragment4.g1);
                }
                View view4 = playletCenterPageFragment2.Z;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                playletCenterPageFragment2.hW(true);
            }
        });
        duration.start();
        PlayletXTabSkyLightView playletXTabSkyLightView = ((PlayletCenterPageFragment) aCListenerS57S0200000_46.l0).V0;
        if (playletXTabSkyLightView != null) {
            HashMap map = (HashMap) aCListenerS57S0200000_46.l1;
            Boolean bool = Boolean.TRUE;
            playletXTabSkyLightView.LJ(map, bool, bool, null);
        }
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LJ;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        String enterFrom = ((PlayletCenterPageFragment) aCListenerS57S0200000_46.l0).q.getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        String previousPage = ((PlayletCenterPageFragment) aCListenerS57S0200000_46.l0).q.getPreviousPage();
        Intrinsics.checkNotNullExpressionValue(previousPage, "getPreviousPage(...)");
        Lazy lazy = PlayletCenterLogger.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_capsule_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger", "logSkyLightEntryClick", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cen.act.PlayletCenterPageFragment$initSkylightView$4", "com_ss_android_ugc_aweme_playlet_center_activity_PlayletCenterPageFragment$initSkylightView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        MinibarLogicCenter minibarLogicCenter;
        AbstractC2194381Anh abstractC2194381Anh;
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = ((MusicPlaylistDetailFragment) aCListenerS57S0200000_46.l0).JV();
        String simpleName = null;
        if (musicPlaylistDetailViewModelJV != null && (minibarLogicCenter = musicPlaylistDetailViewModelJV.H) != null && (abstractC2194381Anh = minibarLogicCenter.k) != null) {
            current = abstractC2194381Anh.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        C2189121AfD c2189121AfD = new C2189121AfD(MinibarSceneTag.NORMAL, view);
        MiniBarUtil miniBarUtil = new MiniBarUtil();
        Context context = ((MinibarView) aCListenerS57S0200000_46.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        miniBarUtil.LIZ(context, lunaOriginData, ((MusicPlaylistDetailFragment) aCListenerS57S0200000_46.l0).e, c2189121AfD);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.de.MusicPlaylistDetailFragment$setupMiniBar$1$3", "com_ss_android_ugc_aweme_dsp_playlist_detail_MusicPlaylistDetailFragment$setupMiniBar$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS57S0200000_46.l0)) {
            SpecialCoverPreviewOpenPanel specialCoverPreviewOpenPanel = (SpecialCoverPreviewOpenPanel) aCListenerS57S0200000_46.l1;
            RedPacketCoverPreviewActivity redPacketCoverPreviewActivity = specialCoverPreviewOpenPanel.q;
            C2184441AUl c2184441AUl = new C2184441AUl(specialCoverPreviewOpenPanel, specialCoverPreviewOpenPanel.c);
            redPacketCoverPreviewActivity.getClass();
            RedPacketPreviewDetailPanel redPacketPreviewDetailPanel = new RedPacketPreviewDetailPanel(redPacketCoverPreviewActivity, (ViewGroup) redPacketCoverPreviewActivity._$_findCachedViewById(R.id.ezg));
            C2184461AUn c2184461AUn = new C2184461AUn(redPacketCoverPreviewActivity.e, redPacketCoverPreviewActivity.g, redPacketCoverPreviewActivity.f, redPacketCoverPreviewActivity.i, redPacketCoverPreviewActivity.j);
            redPacketCoverPreviewActivity.v = redPacketPreviewDetailPanel;
            C2184571AUy.LJFF(c2184441AUl, redPacketPreviewDetailPanel.b, new ALambdaS571S0200000_46(redPacketPreviewDetailPanel, c2184461AUn, 60));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pre2.SpecialCoverPreviewOpenPanel$initAction$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_fund_redpacket_preview_SpecialCoverPreviewOpenPanel$initAction$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS57S0200000_46.l0)) {
            RedPacketPreviewOpenPanel redPacketPreviewOpenPanel = (RedPacketPreviewOpenPanel) aCListenerS57S0200000_46.l1;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{redPacketPreviewOpenPanel.i, redPacketPreviewOpenPanel.j, redPacketPreviewOpenPanel.k});
            RedPacketPreviewOpenPanel redPacketPreviewOpenPanel2 = (RedPacketPreviewOpenPanel) aCListenerS57S0200000_46.l1;
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{redPacketPreviewOpenPanel2.i, redPacketPreviewOpenPanel2.k});
            RedPacketPreviewOpenPanel redPacketPreviewOpenPanel3 = (RedPacketPreviewOpenPanel) aCListenerS57S0200000_46.l1;
            C2184541AUv c2184541AUv = new C2184541AUv(redPacketPreviewOpenPanel3, redPacketPreviewOpenPanel3.b, redPacketPreviewOpenPanel3.e, redPacketPreviewOpenPanel3.f10293m, redPacketPreviewOpenPanel3.f, redPacketPreviewOpenPanel3.o, listListOf, listListOf2, 512);
            RedPacketCoverPreviewActivity redPacketCoverPreviewActivity = ((RedPacketPreviewOpenPanel) aCListenerS57S0200000_46.l1).c;
            redPacketCoverPreviewActivity.getClass();
            RedPacketPreviewDetailPanel redPacketPreviewDetailPanel = new RedPacketPreviewDetailPanel(redPacketCoverPreviewActivity, (ViewGroup) redPacketCoverPreviewActivity._$_findCachedViewById(R.id.ezg));
            redPacketPreviewDetailPanel.LJIIL(new C2184461AUn(redPacketCoverPreviewActivity.e, redPacketCoverPreviewActivity.g, redPacketCoverPreviewActivity.f, redPacketCoverPreviewActivity.i, redPacketCoverPreviewActivity.j));
            redPacketCoverPreviewActivity.v = redPacketPreviewDetailPanel;
            C2184571AUy.LJ(new C2184471AUo(null, redPacketPreviewDetailPanel.b, redPacketPreviewDetailPanel.h), c2184541AUv);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pre2.RedPacketPreviewOpenPanel$initAction$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_fund_redpacket_preview_RedPacketPreviewOpenPanel$initAction$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String aid;
        String str;
        String str2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS57S0200000_46.l0)) {
            Set<String> set = ((SearchSugWordsPresenter) aCListenerS57S0200000_46.l1).LIZLLL().b;
            Aweme aweme = ((SearchSugWordsPresenter) aCListenerS57S0200000_46.l1).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            set.add(aid);
            C1BBI ctx = C1BBR.LJ((SearchSugWordsPresenter) aCListenerS57S0200000_46.l1);
            StringBuilder showQueryList = ((SearchSugWordsPresenter) aCListenerS57S0200000_46.l1).c;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(showQueryList, "showQueryList");
            Aweme aweme2 = ctx.LIZ;
            if (aweme2 != null) {
                String str3 = "0";
                if (!C1BCM.LJIJ(aweme2)) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                if (!C1BCM.LJIILL(aweme2)) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                if (C1BCM.LJI(aweme2)) {
                    str3 = ProfileManager.VERSION;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                C1BBR.LIZ(eventMapBuilderNewBuilder, ctx);
                C1BBR.LIZJ(eventMapBuilderNewBuilder, ctx);
                eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
                eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
                eventMapBuilderNewBuilder.appendParam("client_rank", C1BB9.LIZ(ctx, C1BCM.LJIILLIIL(aweme2)));
                eventMapBuilderNewBuilder.appendParam("card_type", C1BB9.LIZIZ(ctx.LIZJ));
                eventMapBuilderNewBuilder.appendParam("show_query_list", showQueryList);
                eventMapBuilderNewBuilder.appendParam("show_type", "detail_page_return");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_querys_after_feed_click_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobSugWordsClose", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/CardMobInfo;Ljava/lang/CharSequence;)V", ProfileManager.VERSION);
            }
            ((SearchSugWordsPresenter) aCListenerS57S0200000_46.l1).LIZ();
            ((SearchSugWordsPresenter) aCListenerS57S0200000_46.l1).LIZLLL().c.setValue(null);
            C2CardSuggestWordsVM c2CardSuggestWordsVMLIZLLL = ((SearchSugWordsPresenter) aCListenerS57S0200000_46.l1).LIZLLL();
            c2CardSuggestWordsVMLIZLLL.f++;
            c2CardSuggestWordsVMLIZLLL.g = System.currentTimeMillis();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.car.ba.sea.SearchSugWordsPresenter$showCardSugWords$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_c2page_impl_newarchitecture_card_base_search_SearchSugWordsPresenter$showCardSugWords$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$10(Y.ACListenerS57S0200000_46 r5, android.view.View r6) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS57S0200000_46.LIZ$10(Y.ACListenerS57S0200000_46, android.view.View):void");
    }

    public static void LIZ$13(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        C2189241AfP c2189241AfPLJIIJJI;
        String stringExtra;
        PageContext pageContextLIZ;
        AbstractC2194381Anh abstractC2194381Anh;
        String str;
        MinibarLogicCenter minibarLogicCenter;
        MobParam mobParam;
        String str2;
        MobParam mobParam2;
        MinibarLogicCenter minibarLogicCenter2;
        AbstractC2194381Anh abstractC2194381Anh2;
        DspPlaylist dspPlaylistLJIILIIL;
        MinibarLogicCenter minibarLogicCenter3;
        LunaUserPlaylistActivity lunaUserPlaylistActivity = (LunaUserPlaylistActivity) aCListenerS57S0200000_46.l0;
        C2189381Afd c2189381Afd = lunaUserPlaylistActivity.k;
        if (c2189381Afd != null && (minibarLogicCenter3 = c2189381Afd.f) != null) {
            minibarLogicCenter3.LJFF(lunaUserPlaylistActivity);
        }
        Bundle bundle = new Bundle();
        Context context = ((MinibarView) aCListenerS57S0200000_46.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2189381Afd c2189381Afd2 = ((LunaUserPlaylistActivity) aCListenerS57S0200000_46.l0).k;
        String simpleName = null;
        if (c2189381Afd2 != null && (minibarLogicCenter2 = c2189381Afd2.f) != null && (abstractC2194381Anh2 = minibarLogicCenter2.k) != null && (dspPlaylistLJIILIIL = abstractC2194381Anh2.LJIILIIL()) != null) {
            c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI();
        } else {
            c2189241AfPLJIIJJI = null;
        }
        Intent intent = ((LunaUserPlaylistActivity) aCListenerS57S0200000_46.l0).getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("KEY_SINGLE_PLAYER_PAGE_TITLE");
        } else {
            stringExtra = null;
        }
        C2189431Afi.LJIIIIZZ(bundle, "KEY_SINGLE_PLAYER_PAGE_TITLE", C2188291Ads.LIZ(context, c2189241AfPLJIIJJI, stringExtra));
        PageContext pageContext = ((LunaUserPlaylistActivity) aCListenerS57S0200000_46.l0).c;
        if (pageContext != null) {
            PageContext.CREATOR.getClass();
            pageContextLIZ = C2191591AjC.LIZ(pageContext);
            LunaUserPlaylistActivity lunaUserPlaylistActivity2 = (LunaUserPlaylistActivity) aCListenerS57S0200000_46.l0;
            PageContext pageContext2 = lunaUserPlaylistActivity2.c;
            if (pageContext2 != null && (mobParam2 = pageContext2.c) != null) {
                mobParam = (MobParam) C418600GMt.LIZ(mobParam2);
            } else {
                mobParam = null;
            }
            pageContextLIZ.c = mobParam;
            if (mobParam != null) {
                if (lunaUserPlaylistActivity2.x2()) {
                    str2 = "my_playlist";
                } else {
                    str2 = "others_playlist";
                }
                mobParam.setEnterFrom(str2);
            }
        } else {
            pageContextLIZ = null;
        }
        C2189431Afi.LJII(bundle, "EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
        C2189381Afd c2189381Afd3 = ((LunaUserPlaylistActivity) aCListenerS57S0200000_46.l0).k;
        if (c2189381Afd3 != null && (minibarLogicCenter = c2189381Afd3.f) != null) {
            abstractC2194381Anh = minibarLogicCenter.k;
        } else {
            abstractC2194381Anh = null;
        }
        if (abstractC2194381Anh instanceof C2192911AlK) {
            str = "TYPE_CONTROLLER_MAIN";
        } else {
            str = "TYPE_CONTROLLER_SUB";
        }
        C2189431Afi.LJIIIIZZ(bundle, "KEY_PLAY_CONTROLLER_TYPE", str);
        C2188291Ads.LIZIZ((LunaUserPlaylistActivity) aCListenerS57S0200000_46.l0, bundle, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.col1.LunaUserPlaylistActivity$initView$2$1", "com_ss_android_ugc_aweme_miniluna_collection_LunaUserPlaylistActivity$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        Bundle extras;
        MinibarLogicCenter minibarLogicCenter;
        AbstractC2194381Anh abstractC2194381Anh;
        DspPlaylist dspPlaylistLJIILIIL;
        PageContext pageContextLIZ;
        AbstractC2194381Anh abstractC2194381Anh2;
        String str;
        MinibarLogicCenter minibarLogicCenter2;
        MobParam mobParam;
        String str2;
        MobParam mobParam2;
        MinibarLogicCenter minibarLogicCenter3;
        MusicLunaActivity musicLunaActivity = (MusicLunaActivity) aCListenerS57S0200000_46.l0;
        C2190161Agt c2190161Agt = musicLunaActivity.h;
        if (c2190161Agt != null && (minibarLogicCenter3 = c2190161Agt.g) != null) {
            minibarLogicCenter3.LJFF(musicLunaActivity);
        }
        Intent intent = ((MusicLunaActivity) aCListenerS57S0200000_46.l0).getIntent();
        String simpleName = null;
        try {
            if (intent != null && (extras = intent.getExtras()) != null) {
                MusicLunaActivity musicLunaActivity2 = (MusicLunaActivity) aCListenerS57S0200000_46.l0;
                C2190161Agt c2190161Agt2 = musicLunaActivity2.h;
                if (c2190161Agt2 != null && (minibarLogicCenter = c2190161Agt2.g) != null && (abstractC2194381Anh = minibarLogicCenter.k) != null && (dspPlaylistLJIILIIL = abstractC2194381Anh.LJIILIIL()) != null) {
                    C2189431Afi.LJIIIIZZ(extras, "KEY_SINGLE_PLAYER_PAGE_TITLE", musicLunaActivity2.d4(dspPlaylistLJIILIIL));
                    PageContext pageContext = musicLunaActivity2.c;
                    if (pageContext != null) {
                        PageContext.CREATOR.getClass();
                        pageContextLIZ = C2191591AjC.LIZ(pageContext);
                        PageContext pageContext2 = musicLunaActivity2.c;
                        if (pageContext2 != null && (mobParam2 = pageContext2.c) != null) {
                            mobParam = (MobParam) C418600GMt.LIZ(mobParam2);
                        } else {
                            mobParam = null;
                        }
                        pageContextLIZ.c = mobParam;
                        if (mobParam != null) {
                            PageContext pageContext3 = musicLunaActivity2.c;
                            if (pageContext3 == null || (str2 = pageContext3.a) == null) {
                                str2 = "";
                            }
                            mobParam.setEnterFrom(str2);
                        }
                    } else {
                        pageContextLIZ = null;
                    }
                    C2189431Afi.LJII(extras, "EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
                    C2190161Agt c2190161Agt3 = musicLunaActivity2.h;
                    if (c2190161Agt3 != null && (minibarLogicCenter2 = c2190161Agt3.g) != null) {
                        abstractC2194381Anh2 = minibarLogicCenter2.k;
                    } else {
                        abstractC2194381Anh2 = null;
                    }
                    if (abstractC2194381Anh2 instanceof C2192911AlK) {
                        str = "TYPE_CONTROLLER_MAIN";
                    } else {
                        str = "TYPE_CONTROLLER_SUB";
                    }
                    C2189431Afi.LJIIIIZZ(extras, "KEY_PLAY_CONTROLLER_TYPE", str);
                    StayDspPlayerEvent stayDspPlayerEvent = new StayDspPlayerEvent();
                    stayDspPlayerEvent.setEnterFrom("my_music");
                    stayDspPlayerEvent.setOpenMethod("click_button_bar");
                    C2189431Afi.LJI(extras, stayDspPlayerEvent);
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS57S0200000_46.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            }
            extras = null;
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.MusicLunaActivity$setupMinibar$1$1", "com_ss_android_ugc_aweme_dsp_MusicLunaActivity$setupMinibar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        Context context = ((MinibarView) aCListenerS57S0200000_46.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2188291Ads.LIZIZ(context, extras, true);
    }

    public static void LIZ$4(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        C2189241AfP c2189241AfPLJIIJJI;
        String stringExtra;
        PageContext pageContextLIZ;
        AbstractC2194381Anh abstractC2194381Anh;
        String str;
        MinibarLogicCenter minibarLogicCenter;
        MobParam mobParam;
        String str2;
        MobParam mobParam2;
        MinibarLogicCenter minibarLogicCenter2;
        AbstractC2194381Anh abstractC2194381Anh2;
        DspPlaylist dspPlaylistLJIILIIL;
        MinibarLogicCenter minibarLogicCenter3;
        UserPlaylistActivity userPlaylistActivity = (UserPlaylistActivity) aCListenerS57S0200000_46.l0;
        BaseUserPlaylistViewModel baseUserPlaylistViewModel = userPlaylistActivity.w;
        if (baseUserPlaylistViewModel != null && (minibarLogicCenter3 = baseUserPlaylistViewModel.f) != null) {
            minibarLogicCenter3.LJFF(userPlaylistActivity);
        }
        Bundle bundle = new Bundle();
        Context context = ((MinibarView) aCListenerS57S0200000_46.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BaseUserPlaylistViewModel baseUserPlaylistViewModel2 = ((UserPlaylistActivity) aCListenerS57S0200000_46.l0).w;
        String simpleName = null;
        if (baseUserPlaylistViewModel2 != null && (minibarLogicCenter2 = baseUserPlaylistViewModel2.f) != null && (abstractC2194381Anh2 = minibarLogicCenter2.k) != null && (dspPlaylistLJIILIIL = abstractC2194381Anh2.LJIILIIL()) != null) {
            c2189241AfPLJIIJJI = dspPlaylistLJIILIIL.LJIIJJI();
        } else {
            c2189241AfPLJIIJJI = null;
        }
        Intent intent = ((UserPlaylistActivity) aCListenerS57S0200000_46.l0).getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("KEY_SINGLE_PLAYER_PAGE_TITLE");
        } else {
            stringExtra = null;
        }
        C2189431Afi.LJIIIIZZ(bundle, "KEY_SINGLE_PLAYER_PAGE_TITLE", C2188291Ads.LIZ(context, c2189241AfPLJIIJJI, stringExtra));
        PageContext pageContext = ((UserPlaylistActivity) aCListenerS57S0200000_46.l0).c;
        if (pageContext != null) {
            PageContext.CREATOR.getClass();
            pageContextLIZ = C2191591AjC.LIZ(pageContext);
            UserPlaylistActivity userPlaylistActivity2 = (UserPlaylistActivity) aCListenerS57S0200000_46.l0;
            PageContext pageContext2 = userPlaylistActivity2.c;
            if (pageContext2 != null && (mobParam2 = pageContext2.c) != null) {
                mobParam = (MobParam) C418600GMt.LIZ(mobParam2);
            } else {
                mobParam = null;
            }
            pageContextLIZ.c = mobParam;
            if (mobParam != null) {
                if (userPlaylistActivity2.x2()) {
                    str2 = "my_playlist";
                } else {
                    str2 = "others_playlist";
                }
                mobParam.setEnterFrom(str2);
            }
        } else {
            pageContextLIZ = null;
        }
        C2189431Afi.LJII(bundle, "EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
        BaseUserPlaylistViewModel baseUserPlaylistViewModel3 = ((UserPlaylistActivity) aCListenerS57S0200000_46.l0).w;
        if (baseUserPlaylistViewModel3 != null && (minibarLogicCenter = baseUserPlaylistViewModel3.f) != null) {
            abstractC2194381Anh = minibarLogicCenter.k;
        } else {
            abstractC2194381Anh = null;
        }
        if (abstractC2194381Anh instanceof C2192911AlK) {
            str = "TYPE_CONTROLLER_MAIN";
        } else {
            str = "TYPE_CONTROLLER_SUB";
        }
        C2189431Afi.LJIIIIZZ(bundle, "KEY_PLAY_CONTROLLER_TYPE", str);
        C2188291Ads.LIZIZ((UserPlaylistActivity) aCListenerS57S0200000_46.l0, bundle, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.userplaylist.UserPlaylistActivity$initView$2$1", "com_ss_android_ugc_aweme_dsp_playlist_userplaylist_UserPlaylistActivity$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        Bundle extras;
        MinibarLogicCenter minibarLogicCenter;
        AbstractC2194381Anh abstractC2194381Anh;
        DspPlaylist dspPlaylistLJIILIIL;
        PageContext pageContextLIZ;
        AbstractC2194381Anh abstractC2194381Anh2;
        String str;
        MinibarLogicCenter minibarLogicCenter2;
        MobParam mobParam;
        String str2;
        MobParam mobParam2;
        MinibarLogicCenter minibarLogicCenter3;
        MusicDspActivity musicDspActivity = (MusicDspActivity) aCListenerS57S0200000_46.l0;
        C2190161Agt c2190161Agt = musicDspActivity.h;
        if (c2190161Agt != null && (minibarLogicCenter3 = c2190161Agt.g) != null) {
            minibarLogicCenter3.LJFF(musicDspActivity);
        }
        Intent intent = ((MusicDspActivity) aCListenerS57S0200000_46.l0).getIntent();
        String simpleName = null;
        try {
            if (intent != null && (extras = intent.getExtras()) != null) {
                MusicDspActivity musicDspActivity2 = (MusicDspActivity) aCListenerS57S0200000_46.l0;
                C2190161Agt c2190161Agt2 = musicDspActivity2.h;
                if (c2190161Agt2 != null && (minibarLogicCenter = c2190161Agt2.g) != null && (abstractC2194381Anh = minibarLogicCenter.k) != null && (dspPlaylistLJIILIIL = abstractC2194381Anh.LJIILIIL()) != null) {
                    String str3 = "";
                    String strLIZ = C2188291Ads.LIZ(musicDspActivity2, dspPlaylistLJIILIIL.LJIIJJI(), "");
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    C2189431Afi.LJIIIIZZ(extras, "KEY_SINGLE_PLAYER_PAGE_TITLE", strLIZ);
                    PageContext pageContext = musicDspActivity2.c;
                    if (pageContext != null) {
                        PageContext.CREATOR.getClass();
                        pageContextLIZ = C2191591AjC.LIZ(pageContext);
                        PageContext pageContext2 = musicDspActivity2.c;
                        if (pageContext2 != null && (mobParam2 = pageContext2.c) != null) {
                            mobParam = (MobParam) C418600GMt.LIZ(mobParam2);
                        } else {
                            mobParam = null;
                        }
                        pageContextLIZ.c = mobParam;
                        if (mobParam != null) {
                            PageContext pageContext3 = musicDspActivity2.c;
                            if (pageContext3 != null && (str2 = pageContext3.a) != null) {
                                str3 = str2;
                            }
                            mobParam.setEnterFrom(str3);
                        }
                    } else {
                        pageContextLIZ = null;
                    }
                    C2189431Afi.LJII(extras, "EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
                    C2190161Agt c2190161Agt3 = musicDspActivity2.h;
                    if (c2190161Agt3 != null && (minibarLogicCenter2 = c2190161Agt3.g) != null) {
                        abstractC2194381Anh2 = minibarLogicCenter2.k;
                    } else {
                        abstractC2194381Anh2 = null;
                    }
                    if (abstractC2194381Anh2 instanceof C2192911AlK) {
                        str = "TYPE_CONTROLLER_MAIN";
                    } else {
                        str = "TYPE_CONTROLLER_SUB";
                    }
                    C2189431Afi.LJIIIIZZ(extras, "KEY_PLAY_CONTROLLER_TYPE", str);
                    StayDspPlayerEvent stayDspPlayerEvent = new StayDspPlayerEvent();
                    stayDspPlayerEvent.setEnterFrom("my_music");
                    stayDspPlayerEvent.setOpenMethod("click_button_bar");
                    C2189431Afi.LJI(extras, stayDspPlayerEvent);
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ2 = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS57S0200000_46.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ2);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            }
            extras = null;
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.MusicDspActivity$setupMinibar$1$1", "com_ss_android_ugc_aweme_dsp_MusicDspActivity$setupMinibar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        Context context = ((MinibarView) aCListenerS57S0200000_46.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2188291Ads.LIZIZ(context, extras, false);
    }

    public static void LIZ$6(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        Integer numLJJLIIJ;
        String coverId;
        RedPacketInfo redPacketInfoLJJZZI;
        RedPacketDetailPanel redPacketDetailPanel = (RedPacketDetailPanel) aCListenerS57S0200000_46.l0;
        redPacketDetailPanel.LJJIL("chat_redpacket_recv_page_fullcover_button_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_name", redPacketDetailPanel.LJJIIJZLJL().getText().toString())));
        RedPacketCoverManageResponse redPacketCoverManageResponse = (RedPacketCoverManageResponse) aCListenerS57S0200000_46.l1;
        String simpleName = null;
        if (redPacketCoverManageResponse != null && (numLJJLIIJ = redPacketCoverManageResponse.LJJLIIJ()) != null) {
            if (numLJJLIIJ.intValue() != 2 && numLJJLIIJ.intValue() != 4) {
                if (numLJJLIIJ.intValue() == 3) {
                    ((RedPacketDetailPanel) aCListenerS57S0200000_46.l0).LJJJJI();
                    ((RedPacketDetailPanel) aCListenerS57S0200000_46.l0).LJJIIJZLJL().setText(((RedPacketDetailPanel) aCListenerS57S0200000_46.l0).a.getString(R.string.__res_0x7f11476e));
                    ((RedPacketDetailPanel) aCListenerS57S0200000_46.l0).LJJIIJ().setBackgroundColor(0);
                } else if (numLJJLIIJ.intValue() == 1) {
                    RedPacketDetailPanel redPacketDetailPanel2 = (RedPacketDetailPanel) aCListenerS57S0200000_46.l0;
                    if (redPacketDetailPanel2.T) {
                        RedPacketCoverManageViewModel redPacketCoverManageViewModelLJIL = redPacketDetailPanel2.LJIL();
                        RedPacketDetailResponse value = ((RedPacketDetailPanel) aCListenerS57S0200000_46.l0).LJJIJ().ql1().getValue();
                        if (value != null && (redPacketInfoLJJZZI = value.LJJZZI()) != null) {
                            coverId = redPacketInfoLJJZZI.getCoverId();
                        } else {
                            coverId = null;
                        }
                        int status = RedPacketCoverManageRequest.OptType.RECEIVE.getStatus();
                        Lazy<LruCache<String, RedPacketCoverManageResponse>> lazy = RedPacketCoverManageViewModel.d;
                        redPacketCoverManageViewModelLJIL.Zk1(status, coverId, true);
                    } else {
                        redPacketDetailPanel2.LJJJJI();
                    }
                }
            } else {
                ((RedPacketDetailPanel) aCListenerS57S0200000_46.l0).LJJJJI();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS57S0200000_46.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pa.RedPacketDetailPanel$reFreshDiyView$3", "com_ss_android_ugc_aweme_fund_redpacket_panel_RedPacketDetailPanel$reFreshDiyView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS57S0200000_46 aCListenerS57S0200000_46, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS57S0200000_46.l0)) {
            Boolean value = ((SpringRedPacketCommandOpenPanel) aCListenerS57S0200000_46.l1).LJJIIZI().vl1().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openRedPacket: isOpening=");
            sb.append(value);
            C0MRZ.LIZJ("SpringRedPacketCommandOpenPanel", StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(value, Boolean.TRUE)) {
                ((SpringRedPacketCommandOpenPanel) aCListenerS57S0200000_46.l1).LJJJJLI();
                RedPacketInfoResponse value2 = ((SpringRedPacketCommandOpenPanel) aCListenerS57S0200000_46.l1).LJJIIZI().sl1().getValue();
                if (value2 != null) {
                    SpringRedPacketCommandOpenPanel springRedPacketCommandOpenPanel = (SpringRedPacketCommandOpenPanel) aCListenerS57S0200000_46.l1;
                    springRedPacketCommandOpenPanel.getClass();
                    springRedPacketCommandOpenPanel.c.a0(value2, new C2184541AUv(springRedPacketCommandOpenPanel, springRedPacketCommandOpenPanel.b, springRedPacketCommandOpenPanel.LJIIJ(), springRedPacketCommandOpenPanel.LJIIIZ(), (View) springRedPacketCommandOpenPanel.j.getValue(), (View) springRedPacketCommandOpenPanel.l.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{springRedPacketCommandOpenPanel.LJJIIJZLJL(), springRedPacketCommandOpenPanel.LJJI(), springRedPacketCommandOpenPanel.LJJIFFI()}), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{springRedPacketCommandOpenPanel.LJJIIJZLJL(), springRedPacketCommandOpenPanel.LJJIFFI()}), 512));
                }
                ((SpringRedPacketCommandOpenPanel) aCListenerS57S0200000_46.l1).LJJIJL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS57S0200000_46.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.pa.SpringRedPacketCommandOpenPanel$initWordCommandView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_fund_redpacket_panel_SpringRedPacketCommandOpenPanel$initWordCommandView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS57S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
