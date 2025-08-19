package Y;

import X.C05I6;
import X.C0XNL;
import X.C439840H6l;
import X.C439850H6m;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes3.dex */
public class ACListenerS7S0400000_10 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onClick$0(ACListenerS7S0400000_10 aCListenerS7S0400000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS7S0400000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0400000_10.class.getName());
            LIZ$0(aCListenerS7S0400000_10, view);
        }
    }

    public static final void onClick$1(ACListenerS7S0400000_10 aCListenerS7S0400000_10, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS7S0400000_10, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS7S0400000_10.class.getName());
            LIZ$1(aCListenerS7S0400000_10, view);
        }
    }

    public static void LIZ$0(ACListenerS7S0400000_10 aCListenerS7S0400000_10, View view) {
        String simpleName;
        ((Dialog) aCListenerS7S0400000_10.l0).dismiss();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C439840H6l.LIZ.LIZ());
        sb.append("?phoneBrand=");
        sb.append(C439850H6m.LIZLLL());
        sb.append("&aid=");
        sb.append(((BdpHostInfo) aCListenerS7S0400000_10.l1).getAppId());
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView((Activity) aCListenerS7S0400000_10.l2, StringBuilderCache.release(sb), ResUtils.getString(R.string.bdpapp_m_shortcut_tutorial), false);
        C05I6 c05i6 = (C05I6) aCListenerS7S0400000_10.l3;
        if (c05i6 != null) {
            c05i6.onClickEvent(0);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS7S0400000_10.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.ShortcutGuideDialogUtil$3", "com_bytedance_bdp_appbase_service_shortcut_ShortcutGuideDialogUtil$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS7S0400000_10 r23, android.view.View r24) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS7S0400000_10.LIZ$1(Y.ACListenerS7S0400000_10, android.view.View):void");
    }

    public ACListenerS7S0400000_10(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
