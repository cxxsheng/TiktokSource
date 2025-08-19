package Y;

import X.C0XNL;
import X.C1690980tzp;
import X.C2244008jz;
import X.C2244208k1;
import X.C2299308su;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.ControlVisiblePresenter;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes45.dex */
public class ACListenerS2S1300000_4 implements View.OnClickListener {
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

    public static final void onClick$0(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S1300000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1300000_4.class.getName());
            LIZ$0(aCListenerS2S1300000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S1300000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1300000_4.class.getName());
            LIZ$1(aCListenerS2S1300000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S1300000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1300000_4.class.getName());
            LIZ$2(aCListenerS2S1300000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS2S1300000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S1300000_4.class.getName());
            LIZ$3(aCListenerS2S1300000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        FragmentActivity fragmentActivityActivity;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S1300000_4.l1)) {
            Aweme aweme = (Aweme) aCListenerS2S1300000_4.l2;
            String eventType = ((ControlVisiblePresenter) aCListenerS2S1300000_4.l3).videoItemParams.getEventType();
            String str = aCListenerS2S1300000_4.s0;
            QContext qContext = ((ControlVisiblePresenter) aCListenerS2S1300000_4.l3).getQContext();
            if (qContext != null) {
                fragmentActivityActivity = qContext.activity();
            } else {
                fragmentActivityActivity = null;
            }
            C1690980tzp.LIZIZ(aweme, eventType, str, true, false, fragmentActivityActivity);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1300000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.mod1.pre.ControlVisiblePresenter$mob$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideoplus_feed_modules_presenter_ControlVisiblePresenter$mob$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        String eventType;
        FragmentActivity fragmentActivityActivity;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S1300000_4.l1)) {
            Aweme aweme = (Aweme) aCListenerS2S1300000_4.l2;
            VideoItemParams videoItemParams = ((C2299308su) aCListenerS2S1300000_4.l3).b;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            String str = aCListenerS2S1300000_4.s0;
            QContext qContext = ((C2299308su) aCListenerS2S1300000_4.l3).getQContext();
            if (qContext != null) {
                fragmentActivityActivity = qContext.activity();
            } else {
                fragmentActivityActivity = null;
            }
            C1690980tzp.LIZIZ(aweme, eventType, str, false, true, fragmentActivityActivity);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1300000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.pre.FeedAmazingCutTitlePresenter$mob$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_longvideoplus_feed_presenter_FeedAmazingCutTitlePresenter$mob$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        String simpleName;
        String aid;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C2244208k1) aCListenerS2S1300000_4.l1).itemView.getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", ((User) aCListenerS2S1300000_4.l2).getUid());
        smartRouteBuildRoute.withParam("sec_user_id", ((User) aCListenerS2S1300000_4.l2).getSecUid());
        smartRouteBuildRoute.open();
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        String str = aCListenerS2S1300000_4.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        enterPersonalDetailEvent.LIZJ = str;
        enterPersonalDetailEvent.LLIIJI = str;
        enterPersonalDetailEvent.LJJJJIZL("poll_detail");
        enterPersonalDetailEvent.LJJLI = ((User) aCListenerS2S1300000_4.l2).getUid();
        Aweme aweme = (Aweme) aCListenerS2S1300000_4.l3;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str2 = aid;
        }
        enterPersonalDetailEvent.LJJJZ = str2;
        enterPersonalDetailEvent.LJLJJLL = ((User) aCListenerS2S1300000_4.l2).getFollowStatus();
        enterPersonalDetailEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1300000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.vot2.VoteUserViewHolder$bind$listener$1", "com_ss_android_ugc_aweme_sticker_vote_VoteUserViewHolder$bind$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS2S1300000_4 aCListenerS2S1300000_4, View view) {
        String simpleName;
        String aid;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C2244008jz) aCListenerS2S1300000_4.l1).itemView.getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", ((User) aCListenerS2S1300000_4.l2).getUid());
        smartRouteBuildRoute.withParam("sec_user_id", ((User) aCListenerS2S1300000_4.l2).getSecUid());
        smartRouteBuildRoute.open();
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        String str = aCListenerS2S1300000_4.s0;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        enterPersonalDetailEvent.LIZJ = str;
        enterPersonalDetailEvent.LLIIJI = str;
        enterPersonalDetailEvent.LJJJJIZL("poll_detail");
        enterPersonalDetailEvent.LJJLI = ((User) aCListenerS2S1300000_4.l2).getUid();
        Aweme aweme = (Aweme) aCListenerS2S1300000_4.l3;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str2 = aid;
        }
        enterPersonalDetailEvent.LJJJZ = str2;
        enterPersonalDetailEvent.LJLJJLL = ((User) aCListenerS2S1300000_4.l2).getFollowStatus();
        enterPersonalDetailEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S1300000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.inf2.int3.con9.vh.VoteUserViewHolder$bind$listener$1", "com_ss_android_ugc_aweme_sticker_infoSticker_interact_consume_vh_VoteUserViewHolder$bind$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S1300000_4(Object obj, Object obj2, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
    }
}
