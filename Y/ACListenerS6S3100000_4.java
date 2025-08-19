package Y;

import X.C0XNL;
import X.C15YW;
import X.C2249061Cth;
import X.C2375209Ch;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes45.dex */
public class ACListenerS6S3100000_4 implements View.OnClickListener {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static final void onClick$0(ACListenerS6S3100000_4 aCListenerS6S3100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S3100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S3100000_4.class.getName());
            LIZ$0(aCListenerS6S3100000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS6S3100000_4 aCListenerS6S3100000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S3100000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S3100000_4.class.getName());
            LIZ$1(aCListenerS6S3100000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS6S3100000_4 aCListenerS6S3100000_4, View view) {
        String simpleName;
        LiveFlashViewModel liveFlashViewModel = ((C15YW) aCListenerS6S3100000_4.l3).a;
        if (liveFlashViewModel != null) {
            ((LiveData) liveFlashViewModel.I.getValue()).postValue(new String[]{aCListenerS6S3100000_4.s0, aCListenerS6S3100000_4.s1, aCListenerS6S3100000_4.s2});
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S3100000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.ViewHolderPrivilege$bindView$1$2", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_flash_ViewHolderPrivilege$bindView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS6S3100000_4 aCListenerS6S3100000_4, View view) {
        String simpleName;
        aCListenerS6S3100000_4.getClass();
        C2375209Ch c2375209Ch = C2375209Ch.LIZ;
        String str = aCListenerS6S3100000_4.s0;
        String str2 = aCListenerS6S3100000_4.s1;
        String str3 = aCListenerS6S3100000_4.s2;
        c2375209Ch.getClass();
        C2375209Ch.LIZ(str, str2, str3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((BubblePopupWindow) aCListenerS6S3100000_4.l3);
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://favorite?enter_from=");
        sb.append(aCListenerS6S3100000_4.s0);
        sb.append("&enter_method=click_favourite_hint&tab_name=");
        sb.append(aCListenerS6S3100000_4.s1);
        c2249061Cth.LJIIIZ(StringBuilderCache.release(sb));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS6S3100000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.CollectUtil$showCollectSuccessInChallengeDetail$1$1", "com_ss_android_ugc_aweme_detail_CollectUtil$showCollectSuccessInChallengeDetail$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS6S3100000_4(Object obj, String str, String str2, String str3, int i) {
        this.$t = i;
        this.l3 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
