package Y;

import X.AbstractC21590819Ux;
import X.AnonymousClass0509;
import X.AnonymousClass0541;
import X.C058U;
import X.C058V;
import X.C058X;
import X.C05FK;
import X.C05GK;
import X.C0SU7;
import X.C0XNL;
import X.C1062920dep;
import X.C1220130hkO;
import X.C1511005p3;
import X.C19259310Ge;
import X.C19UQ;
import X.C21379518es;
import X.C21379918ew;
import X.C21590619Uv;
import X.C21590719Uw;
import X.C2194371Ang;
import X.C828180WUb;
import X.C828190WUc;
import X.C828200WUd;
import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.favorites.folder.ui.adapter.ChooseFavoritesFolderHorizontalAdapter;
import com.ss.android.ugc.aweme.favorites.folder.ui.adapter.ChooseFavoritesFolderVerticalAdapter;
import com.ss.android.ugc.aweme.feed.chapter.ChapterKnowledgeDislikeFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.t2;
import defpackage.v2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes23.dex */
public class ACListenerS1S0301000_2 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$0(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$1(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$10(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$10(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$11(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$11(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$12(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$12(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$13(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$13(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$14(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$14(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$15(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$15(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$16(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$16(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$17(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$17(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$2(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$3(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$4(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$5(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$5(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$6(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$6(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$7(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$7(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$8(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$8(aCListenerS1S0301000_2, view);
        }
    }

    public static final void onClick$9(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS1S0301000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0301000_2.class.getName());
            LIZ$9(aCListenerS1S0301000_2, view);
        }
    }

    public static void LIZ$10(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) throws JSONException {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((PoiUgcFlowFeedView) aCListenerS1S0301000_2.l1).LJJLIIJ(true, (PoiUgcFeedItem) aCListenerS1S0301000_2.l2, aCListenerS1S0301000_2.i3, "rate");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.PoiUgcFlowFeedView$bindDigg$lambda$64$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcFlowFeedView$bindDigg$lambda$64$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) throws JSONException {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((PoiUgcFlowFeedView) aCListenerS1S0301000_2.l1).LJJLIIJ(false, (PoiUgcFeedItem) aCListenerS1S0301000_2.l2, aCListenerS1S0301000_2.i3, "rate");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.PoiUgcFlowFeedView$bindDigg$lambda$67$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcFlowFeedView$bindDigg$lambda$67$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        Function2 function2 = (Function2) aCListenerS1S0301000_2.l0;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aCListenerS1S0301000_2.i3), (t2) aCListenerS1S0301000_2.l1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1511005p3) aCListenerS1S0301000_2.l2);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.creationassistant.CreationRequirementPopupWindow$1$1$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_bottomagent_creationassistant_CreationRequirementPopupWindow$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((BasePublishButtonSettingItem) aCListenerS1S0301000_2.l1).LJJIIZI((DisplayPosition) aCListenerS1S0301000_2.l2, aCListenerS1S0301000_2.i3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.ba.BasePublishButtonSettingItem$onCreateView$1$invoke$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_base_BasePublishButtonSettingItem$onCreateView$1$invoke$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        ((AppCompatCheckBox) aCListenerS1S0301000_2.l0).setChecked(false);
        C05FK c05fk = (C05FK) aCListenerS1S0301000_2.l1;
        if (c05fk != null) {
            c05fk.LIZ(aCListenerS1S0301000_2.i3, (C1062920dep) aCListenerS1S0301000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.at.ui.CommentAtSearchCheckedViewHolder$bindView$1$1", "com_ss_android_ugc_aweme_social_at_ui_CommentAtSearchCheckedViewHolder$bindView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        int adapterPosition = ((AnonymousClass0541) aCListenerS1S0301000_2.l0).getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < aCListenerS1S0301000_2.i3) {
            ((Function2) aCListenerS1S0301000_2.l1).invoke(Integer.valueOf(adapterPosition), (SlipEffect) aCListenerS1S0301000_2.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.rv.SlipLoadMoreViewHolder$bindData$1", "com_ss_android_ugc_aweme_sticker_slideslip_rv_SlipLoadMoreViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((C2194371Ang) aCListenerS1S0301000_2.l1).a.onMusicClick(((MDLunaDataSource) aCListenerS1S0301000_2.l2).getId(), Integer.valueOf(aCListenerS1S0301000_2.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.dai2.vie.MusicCardDailyPlaylistSongHolder$bindSongWithCopyRight$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_musiccard_dailyplaylist_viewholder_MusicCardDailyPlaylistSongHolder$bindSongWithCopyRight$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((ChooseFavoritesFolderHorizontalAdapter) aCListenerS1S0301000_2.l1).g.invoke((FavoritesFolderInfo) aCListenerS1S0301000_2.l2, Integer.valueOf(aCListenerS1S0301000_2.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ada.ChooseFavoritesFolderHorizontalAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_folder_ui_adapter_ChooseFavoritesFolderHorizontalAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((ChooseFavoritesFolderVerticalAdapter) aCListenerS1S0301000_2.l1).g.invoke((FavoritesFolderInfo) aCListenerS1S0301000_2.l2, Integer.valueOf(aCListenerS1S0301000_2.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ada.ChooseFavoritesFolderVerticalAdapter$bindViewHolderV1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_folder_ui_adapter_ChooseFavoritesFolderVerticalAdapter$bindViewHolderV1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((Function2) aCListenerS1S0301000_2.l1).invoke((FavoritesFolderInfo) aCListenerS1S0301000_2.l2, Integer.valueOf(aCListenerS1S0301000_2.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.fol29.ui.ada.ChooseFavoritesViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_folder_ui_adapter_ChooseFavoritesViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S0301000_2.l0)) {
            ((C19259310Ge) aCListenerS1S0301000_2.l1).b.invoke((FavoritesFolderInfo) aCListenerS1S0301000_2.l2, (View) aCListenerS1S0301000_2.l0, Integer.valueOf(aCListenerS1S0301000_2.i3));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.FavoritesFolderInfoViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_favorites_viewholder_FavoritesFolderInfoViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        C21590719Uw c21590719Uw = (C21590719Uw) aCListenerS1S0301000_2.l0;
        c21590719Uw.k2((C19UQ) aCListenerS1S0301000_2.l1, aCListenerS1S0301000_2.i3, (C21590619Uv) aCListenerS1S0301000_2.l2, c21590719Uw.o2());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterKnowledgeViewHolder$updateRightIconWhenSelected$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterKnowledgeViewHolder$updateRightIconWhenSelected$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        C828200WUd c828200WUd = (C828200WUd) aCListenerS1S0301000_2.l0;
        if (c828200WUd.c) {
            C828180WUb.LLLLLIL((C828180WUb) aCListenerS1S0301000_2.l1, c828200WUd);
        } else {
            ((C828180WUb) aCListenerS1S0301000_2.l1).LLLLL(c828200WUd, (C828190WUc) aCListenerS1S0301000_2.l2, aCListenerS1S0301000_2.i3);
        }
        ((C828180WUb) aCListenerS1S0301000_2.l1).LLLLJI().invoke(((C828180WUb) aCListenerS1S0301000_2.l1).j);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.ima12.ImageChooseAdapter$onBindViewHolder$2", "com_bytedance_android_gamecp_business_imagechoose_ImageChooseAdapter$onBindViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        aCListenerS1S0301000_2.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 1000L)) {
            C21379918ew.LIZJ(aCListenerS1S0301000_2.i3, ((C21379518es) aCListenerS1S0301000_2.l0).LJIILJJIL(), "go");
            Integer num = (Integer) aCListenerS1S0301000_2.l1;
            if (num != null && num.intValue() == 3) {
                ((RedPacketDetailPanel) aCListenerS1S0301000_2.l2).LIZJ.closePanel();
            } else {
                RedPacketDetailPanel redPacketDetailPanel = (RedPacketDetailPanel) aCListenerS1S0301000_2.l2;
                redPacketDetailPanel.LJJIII = true;
                SmartRouter.buildRoute(redPacketDetailPanel.LIZ, ((C21379518es) aCListenerS1S0301000_2.l0).LJIIIIZZ()).open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.red.pa.RedPacketDetailPanel$initListener$3", "com_ss_android_ugc_aweme_base_redpacket_panel_RedPacketDetailPanel$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        C058X c058x = (C058X) aCListenerS1S0301000_2.l0;
        Intrinsics.checkNotNullParameter(c058x, "<this>");
        int i = c058x.LJ;
        if (i != 1 && i != 2) {
            if (StringExtKt.isNotNullOrEmpty(((C058X) aCListenerS1S0301000_2.l0).LJIIIZ)) {
                C0SU7.LIZJ(((C058X) aCListenerS1S0301000_2.l0).LJIIIZ);
            }
        } else {
            C058X c058x2 = (C058X) aCListenerS1S0301000_2.l0;
            if (c058x2.LJI) {
                c058x2.LJI = false;
                ((C058V) aCListenerS1S0301000_2.l1).notifyItemChanged(aCListenerS1S0301000_2.i3);
                ((C058U) aCListenerS1S0301000_2.l2).c.setVisibility(4);
            }
            View.OnClickListener onClickListener = ((C058X) aCListenerS1S0301000_2.l0).LJII;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.scenes.FunctionListAdapter$onBindViewHolder$1$1", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_scenes_FunctionListAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        Float fValueOf;
        C05GK c05gk = (C05GK) aCListenerS1S0301000_2.l0;
        if (c05gk != null) {
            c05gk.LIZ(aCListenerS1S0301000_2.i3, (C19UQ) aCListenerS1S0301000_2.l1);
        }
        ImageView imageView = ((C21590719Uw) aCListenerS1S0301000_2.l2).j;
        String simpleName = null;
        if (imageView != null) {
            fValueOf = Float.valueOf(imageView.getRotation());
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            ((C21590719Uw) aCListenerS1S0301000_2.l2).q2();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterKnowledgeViewHolder$bind$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterKnowledgeViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        String simpleName;
        ((C21590719Uw) aCListenerS1S0301000_2.l0).p2(aCListenerS1S0301000_2.i3 + 1, "knowledge_like");
        ((DuxImageView) aCListenerS1S0301000_2.l1).setSelected(!r1.isSelected());
        if (((DuxImageView) aCListenerS1S0301000_2.l1).isSelected()) {
            DuxImageView duxImageView = (DuxImageView) aCListenerS1S0301000_2.l2;
            if (duxImageView != null) {
                duxImageView.setSelected(false);
            }
            ((C21590719Uw) aCListenerS1S0301000_2.l0).r2((DuxImageView) aCListenerS1S0301000_2.l2);
        }
        ((C21590719Uw) aCListenerS1S0301000_2.l0).r2((DuxImageView) aCListenerS1S0301000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterKnowledgeViewHolder$initKnowledgeView$1$1", "com_ss_android_ugc_aweme_feed_chapter_ChapterKnowledgeViewHolder$initKnowledgeView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS1S0301000_2 aCListenerS1S0301000_2, View view) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Aweme aweme;
        String str;
        ((C21590719Uw) aCListenerS1S0301000_2.l0).p2(aCListenerS1S0301000_2.i3 + 1, "knowledge_dislike");
        ((DuxImageView) aCListenerS1S0301000_2.l1).setSelected(!r1.isSelected());
        String simpleName = null;
        if (((DuxImageView) aCListenerS1S0301000_2.l1).isSelected()) {
            C21590719Uw c21590719Uw = (C21590719Uw) aCListenerS1S0301000_2.l0;
            int i = aCListenerS1S0301000_2.i3 + 1;
            c21590719Uw.getClass();
            try {
                Activity activityLIZ = C1220130hkO.LIZ(c21590719Uw.itemView.getContext());
                if ((activityLIZ != null || (activityLIZ = ActivityStack.getValidTopActivity()) != null) && (activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    C19UQ c19uq = (C19UQ) c21590719Uw.b;
                    if (c19uq != null) {
                        aweme = c19uq.LIZ;
                    } else {
                        aweme = null;
                    }
                    int iIntValue = ((Number) AbstractC21590819Ux.i2(c21590719Uw.q, aweme, c21590719Uw.o2()).getThird()).intValue() + 1;
                    AnonymousClass0509 anonymousClass0509 = ChapterKnowledgeDislikeFragment.Companion;
                    boolean zJ2 = c21590719Uw.j2();
                    C21590619Uv c21590619Uv = c21590719Uw.a;
                    if (c21590619Uv != null) {
                        str = c21590619Uv.LIZIZ;
                    } else {
                        str = null;
                    }
                    anonymousClass0509.getClass();
                    ChapterKnowledgeDislikeFragment chapterKnowledgeDislikeFragment = new ChapterKnowledgeDislikeFragment();
                    chapterKnowledgeDislikeFragment.isLandMode = zJ2;
                    chapterKnowledgeDislikeFragment.aweme = aweme;
                    chapterKnowledgeDislikeFragment.chapterIndex = iIntValue;
                    chapterKnowledgeDislikeFragment.knowledgeIndex = i;
                    chapterKnowledgeDislikeFragment.enterFrom = str;
                    chapterKnowledgeDislikeFragment.setOnFeedbackSubmitted(new ALambdaS545S0200000_20(activityLIZ, c21590719Uw, 41));
                    chapterKnowledgeDislikeFragment.show(supportFragmentManager, ChapterKnowledgeDislikeFragment.TAG);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.ChapterKnowledgeViewHolder", "showDislikePanel", "java/lang/Exception", ProfileManager.VERSION);
            }
            DuxImageView duxImageView = (DuxImageView) aCListenerS1S0301000_2.l2;
            if (duxImageView != null) {
                duxImageView.setSelected(false);
            }
            ((C21590719Uw) aCListenerS1S0301000_2.l0).r2((DuxImageView) aCListenerS1S0301000_2.l2);
        }
        ((C21590719Uw) aCListenerS1S0301000_2.l0).r2((DuxImageView) aCListenerS1S0301000_2.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0301000_2.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.cha3.ChapterKnowledgeViewHolder$initKnowledgeView$1$2", "com_ss_android_ugc_aweme_feed_chapter_ChapterKnowledgeViewHolder$initKnowledgeView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S0301000_2(int i, Object obj, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj2;
        this.l1 = obj;
        this.i3 = i;
        this.l2 = obj3;
    }
}
