package Y;

import X.C0UUU;
import X.C0WDT;
import X.C0WPQ;
import X.C0XNL;
import X.C1229440hzP;
import X.C19460310y6;
import X.C2546809rj;
import X.C824490WFw;
import X.C826900WPd;
import X.C831150WcI;
import X.C857410XdY;
import X.C857510Xdi;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.activity.TimonPermissionManagerActivity;
import com.bytedance.timon.permission_keeper.dialog.PermissionKeeperSceneManageDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS164S0101000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ACListenerS12S0201000_20 implements View.OnClickListener {
    public final int $t;
    public int i2;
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
        }
    }

    public static final void onClick$0(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS12S0201000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0201000_20.class.getName());
            LIZ$0(aCListenerS12S0201000_20, view);
        }
    }

    public static final void onClick$1(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS12S0201000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0201000_20.class.getName());
            LIZ$1(aCListenerS12S0201000_20, view);
        }
    }

    public static final void onClick$2(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS12S0201000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0201000_20.class.getName());
            LIZ$2(aCListenerS12S0201000_20, view);
        }
    }

    public static final void onClick$3(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS12S0201000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0201000_20.class.getName());
            LIZ$3(aCListenerS12S0201000_20, view);
        }
    }

    public static final void onClick$4(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS12S0201000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0201000_20.class.getName());
            LIZ$4(aCListenerS12S0201000_20, view);
        }
    }

    public static final void onClick$5(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS12S0201000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0201000_20.class.getName());
            LIZ$5(aCListenerS12S0201000_20, view);
        }
    }

    public static void LIZ$1(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        String simpleName;
        if (((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).LJFF()) {
            ((DuxSelectionPanelItemView) aCListenerS12S0201000_20.l1).setItemSelected(!r1.D1());
            ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).LIZLLL();
            if (((DuxSelectionPanelItemView) aCListenerS12S0201000_20.l1).D1()) {
                ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).callConcreteItemSelected(aCListenerS12S0201000_20.i2);
            }
        } else {
            if (!((DuxSelectionPanelItemView) aCListenerS12S0201000_20.l1).D1()) {
                for (DuxSelectionPanelItemView duxSelectionPanelItemView : ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).getItemViews()) {
                    duxSelectionPanelItemView.setItemSelected(Intrinsics.areEqual(view, duxSelectionPanelItemView));
                }
            }
            ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0201000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.du.sel5.DuxSelectionPanelView$setItemView$1$2$1", "com_bytedance_dux_selection_DuxSelectionPanelView$setItemView$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        String simpleName;
        if (((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).LJFF()) {
            ((DuxSelectionPanelItemView) aCListenerS12S0201000_20.l1).setItemSelected(!r1.D1());
            ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).LIZLLL();
            if (((DuxSelectionPanelItemView) aCListenerS12S0201000_20.l1).D1()) {
                ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).callConcreteItemSelected(aCListenerS12S0201000_20.i2);
            }
        } else {
            if (!((DuxSelectionPanelItemView) aCListenerS12S0201000_20.l1).D1()) {
                for (DuxSelectionPanelItemView duxSelectionPanelItemView : ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).getItemViews()) {
                    duxSelectionPanelItemView.setItemSelected(Intrinsics.areEqual(view, duxSelectionPanelItemView));
                }
            }
            ((DuxSelectionPanelView) aCListenerS12S0201000_20.l0).LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0201000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.du.sel5.DuxSelectionPanelView$setItems$1$1$1", "com_bytedance_dux_selection_DuxSelectionPanelView$setItems$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        String simpleName;
        aCListenerS12S0201000_20.getClass();
        C0WDT c0wdt = (C0WDT) aCListenerS12S0201000_20.l0;
        TimonPermissionManagerActivity timonPermissionManagerActivity = c0wdt.a;
        C824490WFw c824490WFw = (C824490WFw) aCListenerS12S0201000_20.l1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PermissionKeeperSceneManageDialog(timonPermissionManagerActivity, c824490WFw.LIZLLL, c824490WFw.LIZIZ, c824490WFw.LIZ, new String[]{c824490WFw.LIZJ}, c0wdt, aCListenerS12S0201000_20.i2, c0wdt.d));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0201000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.tim.permission_keeper.fra.ScenePermissionListAdapter$getView$1", "com_bytedance_timon_permission_keeper_fragment_ScenePermissionListAdapter$getView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        FragmentActivity fragmentActivity;
        String eventType;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS12S0201000_20.l0) && ((C857410XdY) aCListenerS12S0201000_20.l1).e != null) {
            Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
            if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null) {
                C857510Xdi c857510Xdi = new C857510Xdi();
                c857510Xdi.LIZ = Boolean.TRUE;
                C2VariableStore.INSTANCE.getClass();
                c857510Xdi.LIZIZ = C2VariableStore.LJII();
                c857510Xdi.LJ = ((C857410XdY) aCListenerS12S0201000_20.l1).d.get(aCListenerS12S0201000_20.i2).LIZIZ;
                C857410XdY c857410XdY = (C857410XdY) aCListenerS12S0201000_20.l1;
                c857510Xdi.LJFF = c857410XdY.c;
                VideoItemParams videoItemParams = c857410XdY.e;
                Intrinsics.checkNotNull(videoItemParams);
                DetailPagePanelProxy.LJIIL(fragmentActivity, videoItemParams, "related_content_click", c857510Xdi);
                ((C857410XdY) aCListenerS12S0201000_20.l1).getClass();
                VideoItemParams videoItemParams2 = ((C857410XdY) aCListenerS12S0201000_20.l1).e;
                Intrinsics.checkNotNull(videoItemParams2);
                String eventType2 = videoItemParams2.getEventType();
                VideoItemParams videoItemParams3 = ((C857410XdY) aCListenerS12S0201000_20.l1).e;
                Intrinsics.checkNotNull(videoItemParams3);
                Aweme aweme = videoItemParams3.getAweme();
                C857410XdY c857410XdY2 = (C857410XdY) aCListenerS12S0201000_20.l1;
                FeedPauseModeMobHelper.LIZIZ(eventType2, aweme, c857410XdY2.c, new ALambdaS164S0101000_20(c857410XdY2, aCListenerS12S0201000_20.i2, 1));
                C857410XdY c857410XdY3 = (C857410XdY) aCListenerS12S0201000_20.l1;
                String str = c857410XdY3.c;
                VideoItemParams videoItemParams4 = c857410XdY3.e;
                if (videoItemParams4 != null) {
                    eventType = videoItemParams4.getEventType();
                } else {
                    eventType = null;
                }
                C1229440hzP.LIZIZ(str, eventType);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0201000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.pau1.v.DPPPauseModeWordsLayout$DynamicWidthAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_pause_view_DPPPauseModeWordsLayout$DynamicWidthAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        String simpleName;
        C831150WcI c831150WcI = (C831150WcI) aCListenerS12S0201000_20.l0;
        c831150WcI.c = aCListenerS12S0201000_20.i2;
        int i = ((C0UUU) aCListenerS12S0201000_20.l1).LIZ;
        Integer value = c831150WcI.LLLLIL().f10247t.getValue();
        if (value == null || i != value.intValue()) {
            ((C831150WcI) aCListenerS12S0201000_20.l0).LLLLIL().f10247t.setValue(Integer.valueOf(((C0UUU) aCListenerS12S0201000_20.l1).LIZ));
            Map<Integer, String> map = C19460310y6.LIZ;
            int i2 = ((C0UUU) aCListenerS12S0201000_20.l1).LIZ;
            String previousPage = ((C831150WcI) aCListenerS12S0201000_20.l0).LLLLIL().a.LJFF;
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            eventMapBuilderNewBuilder.appendParam("tab_name", C19460310y6.LIZ.get(Integer.valueOf(i2)));
            eventMapBuilderNewBuilder.appendParam("enter_from", "fans");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_fans_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowersChangeFansTab", "(ILjava/lang/String;)V", "0");
            ((C831150WcI) aCListenerS12S0201000_20.l0).notifyDataSetChanged();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0201000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.ada.FollowerListGroupAdapter$GroupSelectViewHolder$bind$1", "com_ss_android_ugc_aweme_following_ui_adapter_FollowerListGroupAdapter$GroupSelectViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS12S0201000_20 aCListenerS12S0201000_20, View view) {
        String str;
        long jLongValue;
        int iLIZJ;
        Drawable drawableLJFF;
        int i;
        aCListenerS12S0201000_20.getClass();
        if (!C0WPQ.LIZIZ(view.getId())) {
            GamePromoteCommentDetailAdapterV2.GamePromoteCommentLabelViewHolderV2 gamePromoteCommentLabelViewHolderV2 = (GamePromoteCommentDetailAdapterV2.GamePromoteCommentLabelViewHolderV2) aCListenerS12S0201000_20.l0;
            FlowLayout flowLayout = (FlowLayout) aCListenerS12S0201000_20.l1;
            int i2 = aCListenerS12S0201000_20.i2;
            int i3 = gamePromoteCommentLabelViewHolderV2.c;
            if (i3 >= 0) {
                Object tag = flowLayout.getChildAt(i3).getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.comment.data.CommentPrimaryTag");
                if (((C2546809rj) tag).d && (i = gamePromoteCommentLabelViewHolderV2.c) != i2) {
                    View childAt = flowLayout.getChildAt(i);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) childAt;
                    Object tag2 = textView.getTag();
                    if (tag2 != null && (tag2 instanceof C2546809rj)) {
                        ((C2546809rj) tag2).d = false;
                    }
                    textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cc8));
                    textView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821bb));
                }
            }
            View childAt2 = flowLayout.getChildAt(i2);
            Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView2 = (TextView) childAt2;
            Object tag3 = textView2.getTag();
            if (tag3 != null && (tag3 instanceof C2546809rj)) {
                C2546809rj c2546809rj = (C2546809rj) tag3;
                boolean z = !c2546809rj.d;
                c2546809rj.d = z;
                Function3<? super String, ? super String, ? super Long, Unit> function3 = gamePromoteCommentLabelViewHolderV2.d;
                String str2 = "";
                if (!z || (str = c2546809rj.a) == null) {
                    str = "";
                }
                String str3 = c2546809rj.b;
                if (str3 != null) {
                    str2 = str3;
                }
                Long l = c2546809rj.c;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                function3.invoke(str, str2, Long.valueOf(jLongValue));
                if (c2546809rj.d) {
                    iLIZJ = C826900WPd.LIZJ(R.color.__res_0x7f060ce7);
                } else {
                    iLIZJ = C826900WPd.LIZJ(R.color.__res_0x7f060cc8);
                }
                textView2.setTextColor(iLIZJ);
                if (c2546809rj.d) {
                    drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f0821ba);
                } else {
                    drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f0821bb);
                }
                textView2.setBackground(drawableLJFF);
            }
            gamePromoteCommentLabelViewHolderV2.c = i2;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS12S0201000_20.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.com4.GamePromoteCommentDetailAdapterV2$GamePromoteCommentLabelViewHolderV2$bindData$1$1", "com_bytedance_android_gamecp_business_gamedetail_view_comment_GamePromoteCommentDetailAdapterV2$GamePromoteCommentLabelViewHolderV2$bindData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS12S0201000_20(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
