package Y;

import X.C0XNL;
import X.C1441220nUz;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.UserViewBinder;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.UserViewHolder;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailHeadPresenter;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardViewHolder;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS3S1300000_6 implements View.OnClickListener {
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
            case 3:
                onClick$3(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S1300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1300000_6.class.getName());
            LIZ$0(aCListenerS3S1300000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S1300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1300000_6.class.getName());
            LIZ$1(aCListenerS3S1300000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS3S1300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1300000_6.class.getName());
            LIZ$2(aCListenerS3S1300000_6, view);
        }
    }

    public static final void onClick$3(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS3S1300000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S1300000_6.class.getName());
            LIZ$3(aCListenerS3S1300000_6, view);
        }
    }

    public static void LIZ$1(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        String simpleName;
        TrendsDetailHeadPresenter trendsDetailHeadPresenter = ((TrendsDetailMusicCardViewHolder) aCListenerS3S1300000_6.l1).i;
        if (trendsDetailHeadPresenter != null) {
            trendsDetailHeadPresenter.LJ(1, (ViewGroup) aCListenerS3S1300000_6.l2, (Music) aCListenerS3S1300000_6.l3, aCListenerS3S1300000_6.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMusicCardViewHolder$adjustLeftButton$2$1", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMusicCardViewHolder$adjustLeftButton$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        String simpleName;
        TrendsDetailHeadPresenter trendsDetailHeadPresenter = ((TrendsDetailMusicCardViewHolder) aCListenerS3S1300000_6.l1).i;
        if (trendsDetailHeadPresenter != null) {
            trendsDetailHeadPresenter.LJ(2, (ViewGroup) aCListenerS3S1300000_6.l2, (Music) aCListenerS3S1300000_6.l3, aCListenerS3S1300000_6.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMusicCardViewHolder$adjustLeftButton$3$1", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMusicCardViewHolder$adjustLeftButton$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        String simpleName;
        TrendsDetailHeadPresenter trendsDetailHeadPresenter = ((TrendsDetailMusicCardViewHolder) aCListenerS3S1300000_6.l1).i;
        if (trendsDetailHeadPresenter != null) {
            trendsDetailHeadPresenter.LJ(4, (LinearLayout) aCListenerS3S1300000_6.l2, (Music) aCListenerS3S1300000_6.l3, aCListenerS3S1300000_6.s0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S1300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tre.vie.TrendsDetailMusicCardViewHolder$initGuideButtonWithPlaylistStyle$1$1", "com_ss_android_ugc_aweme_trends_viewholder_TrendsDetailMusicCardViewHolder$initGuideButtonWithPlaylistStyle$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS3S1300000_6 aCListenerS3S1300000_6, View view) {
        String simpleName;
        String str;
        if (!((C1441220nUz) aCListenerS3S1300000_6.l1).LIZJ) {
            boolean zIsSelected = ((UserViewHolder) aCListenerS3S1300000_6.l2).h2().isSelected();
            ((UserViewHolder) aCListenerS3S1300000_6.l2).h2().setSelected(!r0.h2().isSelected());
            if (!((UserViewBinder) aCListenerS3S1300000_6.l3).b.invoke((C1441220nUz) aCListenerS3S1300000_6.l1, Boolean.valueOf(((UserViewHolder) aCListenerS3S1300000_6.l2).h2().isSelected())).booleanValue()) {
                ((UserViewHolder) aCListenerS3S1300000_6.l2).h2().setSelected(zIsSelected);
            }
            ((UserViewHolder) aCListenerS3S1300000_6.l2).itemView.requestFocus();
            Intrinsics.checkNotNull(view);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aCListenerS3S1300000_6.s0);
            if (((UserViewHolder) aCListenerS3S1300000_6.l2).h2().isSelected()) {
                str = "已选中";
            } else {
                str = "未选中";
            }
            sb.append(str);
            LiveAccessibilityHelper.LJFF(view, StringBuilderCache.release(sb));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS3S1300000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.ui.chooseuser.vie20.UserViewBinder$onBindViewHolder$1", "com_bytedance_android_live_broadcast_preview_ui_chooseuser_viewbinder_UserViewBinder$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS3S1300000_6(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
    }
}
