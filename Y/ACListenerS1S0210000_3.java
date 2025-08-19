package Y;

import X.C06RF;
import X.C0XNL;
import X.C1526605rZ;
import X.C1614230s02;
import X.C1621630sBy;
import X.InterfaceC1460480o03;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.eventbus.DoFollowEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ACListenerS1S0210000_3 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final void onClick$0(ACListenerS1S0210000_3 aCListenerS1S0210000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S0210000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0210000_3.class.getName());
            LIZ$0(aCListenerS1S0210000_3, view);
        }
    }

    public static final void onClick$1(ACListenerS1S0210000_3 aCListenerS1S0210000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S0210000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0210000_3.class.getName());
            LIZ$1(aCListenerS1S0210000_3, view);
        }
    }

    public static final void onClick$2(ACListenerS1S0210000_3 aCListenerS1S0210000_3, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS1S0210000_3, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S0210000_3.class.getName());
            LIZ$2(aCListenerS1S0210000_3, view);
        }
    }

    public static void LIZ$2(ACListenerS1S0210000_3 aCListenerS1S0210000_3, View view) {
        String simpleName;
        C06RF c06rf = ((LunaMusicDetailHeadMainMusicView) aCListenerS1S0210000_3.l0).c;
        if (c06rf != null) {
            Intrinsics.checkNotNull(view);
            c06rf.LJIIIZ(view, (Music) aCListenerS1S0210000_3.l1, aCListenerS1S0210000_3.z2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0210000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.LunaMusicDetailHeadMainMusicView$bindMusicTitle$1$4", "com_ss_android_ugc_aweme_music_v2_header_LunaMusicDetailHeadMainMusicView$bindMusicTitle$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS1S0210000_3 aCListenerS1S0210000_3, View view) {
        String simpleName;
        if (aCListenerS1S0210000_3.z2) {
            IBaseUser iBaseUser = (IBaseUser) aCListenerS1S0210000_3.l0;
            if (iBaseUser != null) {
                ((C1614230s02) aCListenerS1S0210000_3.l1).getClass();
                InterfaceC1460480o03 interfaceC1460480o03 = C1526605rZ.LIZ;
                if (interfaceC1460480o03 != null && interfaceC1460480o03.LIZ()) {
                    Resources resourcesLJIJI = C1621630sBy.LJIJI();
                    Intrinsics.checkNotNull(resourcesLJIJI);
                    ToastUtil.centerToast(resourcesLJIJI.getString(R.string.__res_0x7f118e93));
                } else {
                    RxBus.LIZJ().LIZ(new DoFollowEvent(iBaseUser.getIdString(), true));
                }
            }
        } else {
            IBaseUser iBaseUser2 = (IBaseUser) aCListenerS1S0210000_3.l0;
            if (iBaseUser2 != null) {
                RxBus rxBusLIZJ = RxBus.LIZJ();
                UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser2.getIdString());
                userProfileEvent.setReportType("data_type_card_linker_rank");
                rxBusLIZJ.LIZ(userProfileEvent);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S0210000_3.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.w.SelectPairRankAdapter$SelectPairRankItemViewHolder$bind$3$1", "com_bytedance_android_live_liveinteract_widget_widget_SelectPairRankAdapter$SelectPairRankItemViewHolder$bind$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS1S0210000_3 r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S0210000_3.LIZ$1(Y.ACListenerS1S0210000_3, android.view.View):void");
    }

    public ACListenerS1S0210000_3(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
