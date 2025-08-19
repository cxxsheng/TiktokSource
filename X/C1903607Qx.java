package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* renamed from: X.07Qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1903607Qx extends AbstractC1799506uU {
    public View b;
    public final /* synthetic */ C1439560nSJ c;

    @Override // X.AbstractC1799506uU
    public final int LJ() {
        return R.id.red_dot;
    }

    public C1903607Qx(C1439560nSJ c1439560nSJ) {
        this.c = c1439560nSJ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, C1903607Qx.class.getName());
            LJFF(this, view);
        }
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        super.LLLLLLIL(view, dataCenter);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        if (Boolean.TRUE.equals(((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZIZ("room_toolbar_decoration", "sticker_head", new WeakReference<>(this)))) {
            ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZLLL("room_toolbar_decoration", "sticker_head");
            this.b.setVisibility(0);
        }
    }

    public static void LJFF(C1903607Qx c1903607Qx, View view) {
        String simpleName = null;
        if (!C1903407Qv.LIZ(c1903607Qx.c.dataCenter, null)) {
            C1439560nSJ c1439560nSJ = c1903607Qx.c;
            c1439560nSJ.vh(c1439560nSJ.M);
            c1903607Qx.c.M = null;
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("sticker");
            ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZJ("room_toolbar_decoration", "sticker_head");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1903607Qx.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.VideoWidget2$ToolbarStickerBehavior", "com_bytedance_android_live_broadcast_widget_VideoWidget2$ToolbarStickerBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
