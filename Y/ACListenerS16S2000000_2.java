package Y;

import X.C0PLD;
import X.C0XNL;
import X.C942740aWz;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.component.announcement.GameAnnouncementDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACListenerS16S2000000_2 implements View.OnClickListener {
    public final int $t;
    public String s0;
    public String s1;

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

    public ACListenerS16S2000000_2(String str, int i) {
        this.$t = i;
        this.s0 = MiPushMessage.KEY_CONTENT;
        this.s1 = str;
    }

    public static final void onClick$0(ACListenerS16S2000000_2 aCListenerS16S2000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS16S2000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S2000000_2.class.getName());
            LIZ$0(aCListenerS16S2000000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS16S2000000_2 aCListenerS16S2000000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS16S2000000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS16S2000000_2.class.getName());
            LIZ$1(aCListenerS16S2000000_2, view);
        }
    }

    public static void LIZ$1(ACListenerS16S2000000_2 aCListenerS16S2000000_2, View view) {
        String simpleName;
        String str = aCListenerS16S2000000_2.s0;
        if (str != null) {
            C942740aWz.LIZ(str, aCListenerS16S2000000_2.s1, "close");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS16S2000000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.tha.ThanksDiggDialogHelper$showThanksDiggDialogInNotice$3", "com_ss_android_ugc_aweme_socialnotice_view_diyview_thanks_ThanksDiggDialogHelper$showThanksDiggDialogInNotice$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS16S2000000_2 aCListenerS16S2000000_2, View view) {
        FragmentManager supportFragmentManager;
        aCListenerS16S2000000_2.getClass();
        FragmentActivity fragmentActivityLIZIZ = C0PLD.LIZIZ(view.getContext());
        if (fragmentActivityLIZIZ != null) {
            supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        if (supportFragmentManager != null && (!supportFragmentManager.isStateSaved())) {
            String str = aCListenerS16S2000000_2.s1;
            Bundle bundle = new Bundle();
            GameAnnouncementDialog.Companion.getClass();
            GameAnnouncementDialog gameAnnouncementDialog = new GameAnnouncementDialog();
            gameAnnouncementDialog.setArguments(bundle);
            gameAnnouncementDialog.bindData(str);
            gameAnnouncementDialog.show(supportFragmentManager, "GameAnnouncementDialog");
        }
        String type = aCListenerS16S2000000_2.s0;
        Intrinsics.checkNotNullParameter(type, "type");
        GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_detail_announce_banner_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("media_type", type)), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS16S2000000_2.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.ann3.GameAnnouncementWidget$handleJumpWayByDialog$1", "com_bytedance_android_gamecp_business_gamedetail_component_announcement_GameAnnouncementWidget$handleJumpWayByDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS16S2000000_2(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
