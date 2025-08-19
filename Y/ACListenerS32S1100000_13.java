package Y;

import X.C0XNL;
import X.C1893040zFj;
import X.C566820M4v;
import X.C683630Qkw;
import X.InterfaceC2263171DbM;
import android.content.Intent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.ecommerce.edit.ShootingPhotoPreviewActivity;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes6.dex */
public class ACListenerS32S1100000_13 implements View.OnClickListener {
    public final int $t;
    public Object l1;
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

    public static final void onClick$0(ACListenerS32S1100000_13 aCListenerS32S1100000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS32S1100000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S1100000_13.class.getName());
            LIZ$0(aCListenerS32S1100000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS32S1100000_13 aCListenerS32S1100000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS32S1100000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S1100000_13.class.getName());
            LIZ$1(aCListenerS32S1100000_13, view);
        }
    }

    public static final void onClick$2(ACListenerS32S1100000_13 aCListenerS32S1100000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS32S1100000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS32S1100000_13.class.getName());
            LIZ$2(aCListenerS32S1100000_13, view);
        }
    }

    public static void LIZ$0(ACListenerS32S1100000_13 aCListenerS32S1100000_13, View view) {
        String simpleName;
        if (!((RedPacketDetailPanel) aCListenerS32S1100000_13.l1).LIZIZ().e && !NoDoubleClickUtils.LIZ(view, 1000L)) {
            ((RedPacketDetailPanel) aCListenerS32S1100000_13.l1).LIZIZ().Yk1(aCListenerS32S1100000_13.s0);
        } else {
            ALog.i("RedPacketDetailPanel", "detail is requesting or multiple click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S1100000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.red.pa.RedPacketDetailPanel$initRetryPageListener$2", "com_ss_android_ugc_aweme_base_redpacket_panel_RedPacketDetailPanel$initRetryPageListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS32S1100000_13 aCListenerS32S1100000_13, View view) {
        String simpleName;
        ShootingPhotoPreviewActivity shootingPhotoPreviewActivity = (ShootingPhotoPreviewActivity) aCListenerS32S1100000_13.l1;
        if (shootingPhotoPreviewActivity.f9655m) {
            ECommerceTrackData eCommerceTrackData = shootingPhotoPreviewActivity.n;
            if (eCommerceTrackData == null) {
                eCommerceTrackData = new ECommerceTrackData(0);
            }
            ECommerceMobHelper.LJIILLIIL(eCommerceTrackData);
        }
        ShootingPhotoPreviewActivity shootingPhotoPreviewActivity2 = (ShootingPhotoPreviewActivity) aCListenerS32S1100000_13.l1;
        String str = aCListenerS32S1100000_13.s0;
        if (C683630Qkw.LIZJ(shootingPhotoPreviewActivity2) && !shootingPhotoPreviewActivity2.o) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECommerce");
            sb.append(System.currentTimeMillis());
            sb.append(".jpeg");
            C1893040zFj.LJFF(8, str, StringBuilderCache.release(sb), false, false, null);
        }
        Intent intent = new Intent();
        String[] strArr = new String[1];
        if (str == null) {
            str = "";
        }
        strArr[0] = str;
        intent.putStringArrayListExtra("key.shooting.image.result", CollectionsKt__CollectionsKt.arrayListOf(strArr));
        shootingPhotoPreviewActivity2.setResult(-1, intent);
        shootingPhotoPreviewActivity2.finish();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS32S1100000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.edi.ShootingPhotoPreviewActivity$onCreate$5", "com_ss_android_ugc_aweme_ecommerce_edit_ShootingPhotoPreviewActivity$onCreate$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS32S1100000_13 aCListenerS32S1100000_13, View view) {
        String str;
        String simpleName;
        aCListenerS32S1100000_13.getClass();
        if (((PostTabListRVComponent) aCListenerS32S1100000_13.l1).LJIJJLI()) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        C566820M4v.LIZIZ("homepage_net_error_click", str, "retry", aCListenerS32S1100000_13.s0, null);
        InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = ((PostTabListRVComponent) aCListenerS32S1100000_13.l1).LJIIIZ();
        if (interfaceC2263171DbMLJIIIZ != null) {
            interfaceC2263171DbMLJIIIZ.tryRefreshList();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS32S1100000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.bas1.PostTabListRVComponent$onCreateStatusView$1", "com_ss_android_ugc_aweme_profile_tab2_post_tab_component_basic_PostTabListRVComponent$onCreateStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS32S1100000_13(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
